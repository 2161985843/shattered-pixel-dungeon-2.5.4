/*
 * Pixel Dungeon
 * Copyright (C) 2012-2015 Oleg Dolya
 *
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2024 Evan Debenham
 *
 * Equipment visual layers, ported from NoNameYet Pixel Dungeon (RavenWolf, GPLv3).
 * Draws an equipment image as a separate layer on top of a character sprite.
 */

package com.shatteredpixel.shatteredpixeldungeon.sprites.layers;

import com.shatteredpixel.shatteredpixeldungeon.items.EquipableItem;
import com.shatteredpixel.shatteredpixeldungeon.sprites.CharSprite;
import com.watabou.gltextures.SmartTexture;
import com.watabou.gltextures.TextureCache;
import com.watabou.noosa.Image;
import com.watabou.noosa.TextureFilm;

public abstract class EquipmentSprite {

	//animation ids used by equipment layers, mapped from the hero's current animation
	public static final int ANIM_IDLE   = 0;
	public static final int ANIM_RUN    = 1;
	public static final int ANIM_ATTACK = 2;
	public static final int ANIM_FLY    = 3;

	protected Image image;
	protected TextureFilm film;
	protected TextureFilm equipments;
	int[][] drawData = null;
	CharSprite parentSprite = null;

	public void init( CharSprite parentSprite, String imageFile, int height ){
		SmartTexture texture = TextureCache.get( imageFile );
		equipments = new TextureFilm( texture, texture.width, height );
		image = new Image( texture );
		this.parentSprite = parentSprite;
	}

	public void update( EquipableItem item, int id, int animationId, int curFrame ) {

		if (id >= 0) {
			film = new TextureFilm( equipments, id, getWidth(), getHeight() );
			updateFrame( curFrame, animationId, item );
		} else {
			//no valid equipment visual for this id: clear any previously drawn layer
			drawData = null;
		}
	}

	public void updateFrame( int curFrame, int animationId, EquipableItem item ){

		drawData = getDrawData( animationId, item );
		if (drawData == null || film == null)
			return;

		int f = boundFrame( curFrame );
		image.flipHorizontal = parentSprite.flipHorizontal;
		image.frame( film.get( drawData[0][f] ) );
	}

	public void draw( int curFrame ){
		if (drawData != null) {
			int f = boundFrame( curFrame );
			image.center( parentSprite.center() );//centers the image at the hero center
			image.x += drawData[1][f] * (image.flipHorizontal ? -1 : 1);
			image.y += drawData[2][f];
			image.alpha( parentSprite.alpha() );
			image.ra = parentSprite.ra;
			image.ba = parentSprite.ba;
			image.ga = parentSprite.ga;
			image.draw();
		}
	}

	//protects against curFrame exceeding the data for a given animation
	private int boundFrame( int curFrame ){
		if (drawData[0].length <= 1) return 0;
		return Math.max( 0, Math.min( curFrame, drawData[0].length - 1 ) );
	}

	protected abstract int getWidth();
	protected abstract int getHeight();
	protected abstract int[][] getDrawData( int animationId, EquipableItem item );

}