/*
 * Pixel Dungeon
 * Copyright (C) 2012-2015 Oleg Dolya
 *
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2024 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>
 */

package com.shatteredpixel.shatteredpixeldungeon.ui;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.CharSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.watabou.noosa.BitmapText;
import com.watabou.noosa.Image;

public class CharHealthIndicator extends HealthBar {
	
	private static final int HEIGHT = 1;
	
	private Char target;
	private BitmapText hpText;
	private Image hpIcon;
	private boolean showHpText = false;
	
	public CharHealthIndicator( Char c ){
		target = c;
		GameScene.add(this);
	}
	
	@Override
	protected void createChildren() {
		super.createChildren();
		height = HEIGHT;
		hpText = new BitmapText(PixelScene.pixelFont);
		hpText.alpha(1f);
		hpText.scale.set(PixelScene.align(0.4f));

		hpIcon = new Image(Assets.Sprites.ITEM_ICONS);
		hpIcon.frame(ItemSpriteSheet.Icons.film.get(ItemSpriteSheet.Icons.SCROLL_SIREN));
		hpIcon.scale.set(PixelScene.align(0.65f));
		hpIcon.alpha(0.7f);
		add(hpIcon);
		// 数字放在爱心之后添加，保证显示在最上层
		add(hpText);
	}
	
	@Override
	public void update() {
		super.update();
		
		if (target != null && target.isAlive() && target.isActive() && target.sprite.visible) {
			CharSprite sprite = target.sprite;
			width = sprite.width()*(4/6f);
			x = sprite.x + sprite.width()/6f;
			y = sprite.y - 2;
			level( target );

			// 如果该怪物正在被 TargetHealthIndicator 显示（即当前攻击目标），隐藏此血条，避免双重显示
			boolean isTarget = TargetHealthIndicator.instance != null && TargetHealthIndicator.instance.target() == target;

			if (isTarget) {
				// 该怪物已由 TargetHealthIndicator 显示，隐藏此血条避免重叠
				visible = false;
				hpText.visible = false;
				hpIcon.visible = false;
				return;
			}

			boolean shouldShow = target.isAlive() && target.isActive() && target.sprite.visible;
			showHpText = shouldShow && target.HP > 0;

			if (showHpText) {
				hpText.text(Integer.toString(target.HP));
				// 右对齐：数字整体贴在血条左侧，位数变多时只向左延伸，不侵入血条
				hpText.x = x - hpText.width() - 1;
				hpText.y = y - 1;
				hpText.visible = true;

				// 图标以数字为中心居中贴合，位数变多时图标仍居中于数字
				hpIcon.x = hpText.x + (hpText.width() - hpIcon.width()) / 2f;
				hpIcon.y = y + 1 - hpIcon.height() / 2f;
				hpIcon.visible = true;
			} else {
				hpText.visible = false;
				hpIcon.visible = false;
			}

			visible = shouldShow;
		} else {
			visible = false;
			if (hpText != null) hpText.visible = false;
			if (hpIcon != null) hpIcon.visible = false;
		}
	}
	
	public void target( Char ch ) {
		if (ch != null && ch.isAlive() && ch.isActive()) {
			target = ch;
		} else {
			target = null;
		}
	}
	
	public Char target() {
		return target;
	}
}
