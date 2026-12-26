package com.mraof.minestuck.event;

import com.mraof.minestuck.api.alchemy.GristSet;
import com.mraof.minestuck.blockentity.machine.AlchemiterBlockEntity;
import com.mraof.minestuck.blockentity.machine.MiniAlchemiterBlockEntity;
import com.mraof.minestuck.player.PlayerIdentifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.ICancellableEvent;

public class AlchemyEvent extends Event
{
	protected final PlayerIdentifier player;
	protected final BlockEntity alchemiter;
	protected final ItemStack dowel;
	protected final ItemStack result;
	protected final GristSet.Immutable cost;
	
	/**
	 * @deprecated To be made abstract and protected. Use {@link AlchemyEvent.Pre} or {@link AlchemyEvent.Post}.
	 */
	@Deprecated
	public AlchemyEvent(PlayerIdentifier player, BlockEntity alchemiter, ItemStack dowel, ItemStack result, GristSet cost)
	{
		this.player = player;
		this.alchemiter = alchemiter;
		this.dowel = dowel;
		this.result = result;
		this.cost = cost.asImmutable();
	}
	
	public PlayerIdentifier getPlayer()
	{
		return player;
	}
	
	/**
	 * Returns the alchemiter tile entity that this is happening on. Either an instance of {@link AlchemiterBlockEntity} or {@link MiniAlchemiterBlockEntity}.
	 */
	public BlockEntity getAlchemiter()
	{
		return alchemiter;
	}
	
	public Level getLevel()
	{
		return alchemiter.getLevel();
	}
	
	public ItemStack getDowel()
	{
		return dowel.copy();
	}
	
	public ItemStack getItemResult()
	{
		return result.copy();
	}
	
	/**
	 * @deprecated Does nothing. Use {@link AlchemyEvent.Pre} if you want to modify the output.
	 */
	@Deprecated
	public void setItemResult(ItemStack result)
	{
	}
	
	public GristSet getCost()
	{
		return cost;
	}
	
	/**
	 * Modifiable version of {@link AlchemyEvent}. Allows altering costs and results.
	 * <p>
	 * Fired before an item is alchemized on the game bus.
	 * <p>
	 * @see Post
	 */
	public static final class Pre extends AlchemyEvent implements ICancellableEvent
	{
		protected ItemStack newResult;
		protected GristSet.Immutable newCost;
		
		public Pre(PlayerIdentifier player, BlockEntity alchemiter, ItemStack dowel, ItemStack result, GristSet cost)
		{
			super(player, alchemiter, dowel, result, cost);
			
			this.newResult = result;
			this.newCost = cost.asImmutable();
		}
		
		@Override
		public ItemStack getItemResult()
		{
			return this.newResult.copy();
		}
		
		public ItemStack getOriginalItemResult()
		{
			return this.result.copy();
		}
		
		@Override
		public void setItemResult(ItemStack result)
		{
			this.newResult = result.copy();
		}
		
		@Override
		public GristSet getCost()
		{
			return this.newCost;
		}
		
		public GristSet getOriginalCost()
		{
			return this.cost;
		}
		
		public void setCost(GristSet cost)
		{
			this.newCost = cost.asImmutable();
		}
	}
	
	/**
	 * Fired after an item is alchemized on the game bus.
	 * <p>
	 * @see Pre
	 */
	public static final class Post extends AlchemyEvent
	{
		public Post(PlayerIdentifier player, BlockEntity alchemiter, ItemStack dowel, ItemStack result, GristSet cost)
		{
			super(player, alchemiter, dowel, result, cost);
		}
	}
}
