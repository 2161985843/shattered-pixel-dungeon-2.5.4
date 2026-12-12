/*
 * Pixel Dungeon
 * Copyright (C) 2012-2015 Oleg Dolya
 *
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2024 Evan Debenham
 *
 * Melee weapon visual layer, ported from NoNameYet Pixel Dungeon (RavenWolf, GPLv3).
 * Weapon ids here index into rows of the weapons.png asset; row order must match.
 */

package com.shatteredpixel.shatteredpixeldungeon.sprites.layers;

import com.shatteredpixel.shatteredpixeldungeon.items.EquipableItem;
import com.shatteredpixel.shatteredpixeldungeon.items.KindOfWeapon;
import com.shatteredpixel.shatteredpixeldungeon.sprites.CharSprite;

public class WeaponSprite extends EquipmentSprite {

	//indices into weapons.png, one row per weapon (must match the asset row order)
	public static final int DAGGER			    = 0;
	public static final int ASSASSIN_BLADE    	= 1;
	public static final int OBSIDIAN_BLADE   	= 2;
	public static final int DEERHORN_BLADE    	= 3;
	public static final int KATAR           	= 4;
	public static final int GLADIUS             = 5;
	public static final int SWORD			    = 6;
	public static final int KATANA			    = 7;
	public static final int SCIMITAR    	    = 8;
	public static final int KOPESH    	        = 9;
	public static final int MAGE_STAFF          = 10;

	public static final int MACE			    = 11;
	public static final int HAND_AXE    	    = 12;
	public static final int BATTLE_AXE		    = 13;
	public static final int LONG_STAFF    	    = 14;
	public static final int SPEAR			    = 15;
	public static final int GLAIVE			    = 16;
	public static final int HALBERD             = 17;

	public static final int GREAT_AXE		    = 18;
	public static final int WARHAMMER           = 19;
	public static final int GREATSWORD          = 20;
	public static final int FLAIL   	        = 21;

	public static final int DOUBLE_BLADE   	    = 23;


	private static final int WEAP_FRAME_HEIGHT	= 19;
	private static final int WEAP_FRAME_WIDTH	= 20;


	public WeaponSprite( CharSprite parentSprite ){
		super.init( parentSprite, "sprites/weapons.png", WEAP_FRAME_HEIGHT );
	}

	@Override
	protected int getWidth(){
		return WEAP_FRAME_WIDTH;
	}

	@Override
	protected int getHeight(){
		return WEAP_FRAME_HEIGHT;
	}

	@Override
	protected int[][] getDrawData( int animationId, EquipableItem item ){

		if (item instanceof KindOfWeapon)
			return ((KindOfWeapon)item).getDrawData( animationId );
		return null;
	}

}