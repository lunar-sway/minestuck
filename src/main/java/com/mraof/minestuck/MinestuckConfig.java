package com.mraof.minestuck;

import com.mraof.minestuck.computer.editmode.DeployList;
import net.minecraft.server.MinecraftServer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.common.ModConfigSpec;
import net.neoforged.neoforge.common.ModConfigSpec.*;
import net.neoforged.neoforge.server.ServerLifecycleHooks;
import org.apache.commons.lang3.tuple.Pair;

import java.util.ArrayList;
import java.util.List;

@EventBusSubscriber(modid = Minestuck.MOD_ID, bus = EventBusSubscriber.Bus.MOD)
public class MinestuckConfig
{
	//Uses the singleton design pattern, much like the forge config
	//Common is for configuration that doesn't need to sync to client, and doesn't make a difference in gameplay
	public static class Common
	{
		public final BooleanValue logIngredientItemsWithoutCosts;
		public final BooleanValue logItemsWithRecipeAndCost;
		
		public final IntValue entryDelay;
		
		private Common(ModConfigSpec.Builder builder)
		{
			builder.comment("If you're looking for a config option that isn't here, try looking in the world-specific config").push("logging");
			logIngredientItemsWithoutCosts = builder.comment("Makes the recipe-generated grist cost process log any items that are used as recipe ingredients, but is neither the output of a different recipe, or has a grist cost. Useful for finding items that probably need manual grist costs.")
					.define("logIngredientItemsWithoutCosts", false);
			logItemsWithRecipeAndCost = builder.comment("Makes the recipe-generated grist cost process log any items that has a grist cost, but which could also be provided as a recipe generated cost. Useful for finding items that probably do not need manual grist costs.")
					.define("logItemsWithRecipeAndCost", false);
			builder.pop();
			
			builder.push("performance");
			entryDelay = builder.comment("Time reserved for worldgen between generating the land and the actual entry. Measured in ticks. Try increasing this if entry halts the game too much.")
					.defineInRange("entryDelay", 200, 0, Integer.MAX_VALUE);
			builder.pop();
		}
	}
	
	public static class Client
	{
		public final EnumValue<AnimationSpeed> echeladderAnimation;
		public final BooleanValue loginColorSelector;
		public final BooleanValue alchemyIcons;
		public final BooleanValue npcDialogueTextColors;
		public final BooleanValue impactScreenShake;
		public final BooleanValue meteorSkyFog;
		public final BooleanValue meteorImpactFlash;
		public final BooleanValue echeladderPlayerFrameBorders;
		
		private Client(Builder builder)
		{
			builder.push("client");
			alchemyIcons = builder.comment("Set this to true to replace grist names in alchemiter/grist widget with the grist icon.")
					.define("alchemyIcons", true);
			loginColorSelector = builder.comment("Determines if the color selector should be displayed when entering a save file for the first time.")
					.define("loginColorSelector", true);
			echeladderAnimation = builder.comment("Allows control of standard speed for the echeladder rung \"animation\", or if it should have one in the first place.")
					.defineEnum("echeladderAnimation", AnimationSpeed.NORMAL);
			echeladderPlayerFrameBorders = builder.comment("Determines whether a player model on the echeladder screen would render beyond or within the borders.")
					.define("echeladderPlayerFrameBorders", false);
			npcDialogueTextColors = builder.comment("Determines whether an NPC will use their custom formatted color value when talking in a dialogue screen.")
					.define("npcDialogueTextColors", true);
			builder.pop();
			
			builder.push("entry");
			impactScreenShake = builder.comment("Determines whether player would see the screen shake or not from the nearby mini meteor impacts.")
					.define("impactScreenShake", true);
			meteorSkyFog = builder.comment("Determines whether player would see the fog and clouds colour changes from an approaching asteroid.")
					.define("meteorSkyFog", true);
			meteorImpactFlash = builder.comment("Determines whether the screen flashes white in the last few seconds before your meteor impacts (if you haven't entered the Medium yet).")
					.define("meteorImpactFlash", true);
			builder.pop();
		}
	}
	
	public static class Server
	{
		//Machines
		public final BooleanValue cruxtruderIntake;
		public final ConfigValue<List<String>> forbiddenWorldsTpz;
		public final ConfigValue<List<String>> forbiddenDimensionTypesTpz;
		public final DoubleValue gristWidgetPercentage;
		public final IntValue alchemiterMaxStacks;
		public final IntValue puzzleBlockTickRate;
		public final IntValue statStorerRadius;
		
		//Medium
		public final BooleanValue canBreakGates;
		public final BooleanValue disableGiclops;
		public final BooleanValue naturalImpSpawn;
		public final BooleanValue naturalOgreSpawn;
		public final BooleanValue naturalBasiliskSpawn;
		public final BooleanValue naturalLichSpawn;
		public final BooleanValue allowSecondaryConnections;
		
		//Sylladex
		public final BooleanValue dropItemsInCards;
		public final IntValue initialModusSize;
		public final ConfigValue<List<? extends String>> captchaComponentBlacklist;
		public final EnumValue<DropMode> sylladexDropMode;
		public final EnumValue<AvailableOptions> treeModusSetting;
		public final EnumValue<AvailableOptions> hashmapChatModusSetting;
		public final EnumValue<AvailableOptions> arrayChatModusSetting;
		
		//Mechanics
		public final BooleanValue hardMode;
		public final BooleanValue echeladderProgress;
		public final BooleanValue playerSelectedTitle;
		public final BooleanValue rungHealthOnRespawn;
		public final IntValue dialogueRenewalSpeed;
		public final IntValue lotusRestorationTime;
		public final BooleanValue kernelspriteSpawn;
		
		//Entry
		public final BooleanValue entryCrater;
		public final BooleanValue adaptEntryBlockHeight;
		public final BooleanValue stopSecondEntry;
		public final BooleanValue needComputer;
		public final IntValue artifactRange;
		public final BooleanValue meteorShower;
		public final IntValue miniMeteorsCount;
		public final BooleanValue miniMeteorsRing;
		public final BooleanValue miniMeteorsDestroyMachines;
//		public final IntValue impactCountdown;
		
		//Computer
		public final BooleanValue privateComputers;
		public final BooleanValue globalSession;
		public final EnumValue<PermissionType> dataCheckerPermission;
		public final EnumValue<TorrentVisibility> gristTorrentVisibility;
		public final BooleanValue gristTorrentInitialSeedAll;
		public final BooleanValue gristTorrentNonSeededTrickle;
		
		//Edit Mode
		public final BooleanValue showGristChanges;
		public final BooleanValue gristRefund;
		public final BooleanValue deployCard;
		public final BooleanValue portableMachines;
		public final IntValue overworldEditRange;
		public final IntValue landEditRange;
		public final BooleanValue giveItems;
		
		private Server(Builder builder)
		{
			builder.push("mechanics");
			echeladderProgress = builder.comment("If this is true, players will be able to see their progress towards the next rung. This is server side and will only be active in multiplayer if the server/Lan host has it activated.")
					.define("echeladderProgress", true);
			rungHealthOnRespawn = builder.comment("If true, players will respawn with full health, rung bonuses included. If false, health will be left alone (typically meaning that you respawn with 10 hearts)")
					.define("rungHealthOnRespawn", true);
			playerSelectedTitle = builder.comment("Enable this to let players select their own title. They will however not be able to select the Lord or Muse as class.")
					.define("playerSelectedTitle", true);
			dialogueRenewalSpeed = builder.comment("Determines how quickly consort dialogue and store stocks are renewed.")
					.defineInRange("dialogueRenewalSpeed", 2, 0, 1000);
			lotusRestorationTime = builder.comment("Determines how many seconds it takes for the lotus blossom to regrow after the opening process has started.")
					.defineInRange("lotusRestorationTime", 300, 30, Integer.MAX_VALUE);
			kernelspriteSpawn = builder.comment("Kernelsprite will spawn from breaking the lid of the Cruxtruder if set to true.")
					.define("kernelspriteSpawn", true);
			hardMode = builder.comment("Makes Minestuck overall harder:",
					"- Only the first Cruxtruder, Totem Lathe, and Alchemiter will be free",
					"- Medium dungeons spawners contain Liches instead of Imps",
					"- Underlings have a 50% chance to have the artifact grist").define("hardMode", false);
			builder.pop();
			
			builder.push("sylladex");
			dropItemsInCards = builder.comment("When sylladices may drop items and cards at the same time, this option determines if items should be dropped inside of cards or items and cards as different stacks.")
					.define("dropItemsInCards", true);
			initialModusSize = builder.comment("The initial amount of captchalogue cards in your sylladex. The value is capped by the captchalogue_capacity Attribute")
					.defineInRange("initialModusSize", 5, 0, Integer.MAX_VALUE);
			captchaComponentBlacklist = builder.comment("Items will fail to be captchalogued if they contain any of these item components. Captchaloguing items with lots of data can cause crashes.")
					.define("captchaComponentBlacklist", new ArrayList<>(List.of("minecraft:container", "minecraft:block_entity_data", "create:minecart_contraption_data")));
			sylladexDropMode = builder.comment("Determines which items from the modus that are dropped on death. \"items\": Only the items are dropped. \"cards_and_items\": Both items and cards are dropped. (So that you have at most initial_modus_size amount of cards) \"all\": Everything is dropped, even the modus.")
					.defineEnum("dropMode", DropMode.CARDS_AND_ITEMS);
			treeModusSetting = builder.comment("This determines if auto-balance should be forced. 'both' if the player should choose, 'on' if forced at on, and 'off' if forced at off.")
					.defineEnum("treeModusSetting", AvailableOptions.BOTH);
			hashmapChatModusSetting = builder.comment("This determines if hashmap chat ejection should be forced. 'both' if the player should choose, 'on' if forced at on, and 'off' if forced at off.")
					.defineEnum("hashmapModusSetting", AvailableOptions.BOTH);
			arrayChatModusSetting = builder.comment("This determines if array chat ejection should be forced. 'both' if the player should choose, 'on' if forced at on, and 'off' if forced at off.")
					.defineEnum("arrayModusSetting", AvailableOptions.BOTH);
			builder.pop();
			
			builder.push("computer");
			privateComputers = builder.comment("True if computers should only be able to be used by the owner.")
					.define("privateComputers", true);
			globalSession = builder.comment("Whenever all sburb connections should be put into a single session or not.")
					.define("globalSession",false);
			dataCheckerPermission = builder.comment("Determines who's allowed to access the data checker. \"none\": No one is allowed. \"ops\": only those with a command permission of level 2 or more may access the data ckecker. (for single player, that would be if cheats are turned on) \"gamemode\": Only players with the creative or spectator gamemode may view the data checker. \"ops_or_gamemode\": Both ops and players in creative or spectator mode may view the data checker. \"anyone\": No access restrictions are used.")
					.defineEnum("dataCheckerPermission", PermissionType.ANYONE);
			gristTorrentVisibility = builder.comment("Determines the scope of players that are able to connect via GristTorrent. \"none\": GristTorrent is completely disabled. \"land\": GristTorrent only works for accounts from the same Land. \"session\": Only players within the same Session can connect. \"global\": Any players can connect.")
					.defineEnum("gristTorrentVisibility", TorrentVisibility.SESSION);
			gristTorrentInitialSeedAll = builder.comment("Whether players will seed all grist types initially. Will seed nothing initially if false.")
					.define("gristTorrentInitialSeedAll", true);
			gristTorrentNonSeededTrickle = builder.comment(
							"If true, a leech requesting a grist type the seeder isn't actively seeding will still get a slow ",
							"trickle of 1 grist/sec (if the seeder has any of that type), instead of nothing.")
					.define("gristTorrentNonSeededTrickle", false);
			builder.pop();
			
			builder.push("editMode");
			showGristChanges = builder.comment("If this is true, grist change messages will appear.")
					.define("showGristChanges",true);
			gristRefund = builder.comment("Enable this and players will get a (full) grist refund from breaking blocks in editmode.")
					.define("gristRefund", false);
			deployCard = builder.comment("Determines if a card with a captcha card punched on it should be added to the deploy list.")
					.define("deployCard",false);
			portableMachines = builder.comment("Determines if the small portable machines should be included in the deploy list.")
					.define("portableMachines", false);
			giveItems = builder.comment("Setting this to true replaces editmode with the old Give Items button.")
					.define("giveItems", false);
			overworldEditRange = builder.comment("A number that determines how far away from the computer an editmode player may be before entry.")
					.defineInRange("overworldEditRange", 15, 1, Integer.MAX_VALUE);
			landEditRange = builder.comment("A number that determines how far away from the center of the brought land that an editmode player may be after entry.")
					.defineInRange("landEditRange", 30, 1, Integer.MAX_VALUE);
			builder.pop();
			
			builder.push("machines");
			gristWidgetPercentage = builder.comment("The percentage of grist loss the widget incurs. 1.0 will have no loss.")
					.defineInRange("gristWidgetPercentage", 0.75D, 0.0D, 1.0D);
			alchemiterMaxStacks = builder.comment("The number of stacks that can be alchemized at the same time with the alchemiter.")
					.defineInRange("alchemiterMaxStacks",16,0,999);
			puzzleBlockTickRate = builder.comment("How often puzzle/redstone related blocks such as the remote observer tick.")
					.defineInRange("puzzleBlockTickRate",6,2,10);
			statStorerRadius = builder.comment("The radius in blocks that the stat storer should capture data for")
					.defineInRange("statStorerRadius", 10, 1, 32);
			cruxtruderIntake = builder.comment("If enabled, the regular cruxtruder will require raw cruxite to function, which is inserted through the pipe.")
					.define("cruxtruderIntake", false);
			forbiddenWorldsTpz = builder.comment("A list of worlds that you cannot travel to or from using transportalizers.")
					.define("forbiddenWorldsTpz", new ArrayList<>());
			forbiddenDimensionTypesTpz = builder.comment("A list of dimension types that you cannot travel to or from using transportalizers.")
					.define("forbiddenDimensionTypesTpz", new ArrayList<>());
			builder.pop();
			
			builder.push("entry");
			entryCrater = builder.comment("Disable this to prevent craters from people entering the medium.")
					.define("entryCrater",true);
			adaptEntryBlockHeight = builder.comment("Adapt the transferred height to make the top non-air block to be placed at y:120. Makes entry take slightly longer.")
					.define("adaptEntryBlockHeight",true);
			stopSecondEntry = builder.comment("If this is true, players may only use an artifact once, even if they end up in the overworld again.")
					.define("stopSecondEntry",false);
			needComputer = builder.comment("If this is true, players need to have a computer nearby to Enter")
					.define("needComputer", false);
			artifactRange = builder.comment("Radius of the land brought into the medium.")
					.defineInRange("artifactRange",30,0,Integer.MAX_VALUE);
			meteorShower = builder.comment("If this is true, players will need to survive countless mini meteors that would destroy the area around the activated cruxtruder.")
					.define("meteorShower",true);
			miniMeteorsCount = builder.comment("Determines the count of maximum spawn rate of mini meteors at once.")
					.defineInRange("miniMeteorsCount", 4,1, 8);
			miniMeteorsRing = builder.comment("If true, mini meteors start out falling from a ring along the edge of the area, and each stage of the meteor shower opens up the ring further towards the cruxtruder.")
					.define("miniMeteorsRing", true);
			miniMeteorsDestroyMachines = builder.comment("If true, mini meteor explosions can destroy machine blocks. If false, these blocks are immune to mini meteor blasts, but still destroyed by the main meteor impact.")
					.define("miniMeteorsDestroyMachines", false);
			// I'll think about it
/*			impactCountdown = builder.comment("Defines the time between Cruxtruder activation and the meteor impact. In ticks. 5060 = 4 min 13 secs.")
					.defineInRange("impactCountdown",5060,1200, 72000);*/
			builder.pop();
			
			builder.push("medium");
			canBreakGates = builder.comment("Lets gates be destroyed by explosions. Turning this off will make gates use the same explosion resistance as bedrock.")
					.define("canBreakGates",true);
			disableGiclops = builder.comment("Right now, the giclops pathfinding is currently causing huge amounts of lag due to their size. This option is a short-term solution that if true will disable giclops spawning and remove all existing giclopes.")
					.define("disableGiclops",true);
			naturalImpSpawn = builder.comment("Determines if imps will spawn naturally. Note that this does not affect other spawning methods or any imps that has already spawned.")
					.define("naturalImpSpawn",true);
			naturalOgreSpawn = builder.comment("Determines if ogres will spawn naturally. Note that this does not affect other spawning methods or any ogres that has already spawned.")
					.define("naturalOgreSpawn",true);
			naturalBasiliskSpawn = builder.comment("Determines if basilisks will spawn naturally. Note that this does not affect other spawning methods or any basilisks that has already spawned.")
					.define("naturalBasiliskSpawn",true);
			naturalLichSpawn = builder.comment("Determines if liches will spawn naturally. Note that this does not affect other spawning methods or any liches that has already spawned.")
					.define("naturalLichSpawn",true);
			allowSecondaryConnections = builder.comment("Set this to true to allow so-called 'secondary connections' to be created.")
					.define("secondaryConnections", true);
			builder.pop();
		}
	}
	
	static final ModConfigSpec commonSpec;
	public static final Common COMMON;
	static
	{
		Pair<Common, ModConfigSpec> pair = new ModConfigSpec.Builder().configure(Common::new);
		COMMON = pair.getLeft();
		commonSpec = pair.getRight();
	}
	
	static final ModConfigSpec clientSpec;
	public static final Client CLIENT;
	static
	{
		Pair<Client, ModConfigSpec> pair = new ModConfigSpec.Builder().configure(Client::new);
		CLIENT = pair.getLeft();
		clientSpec = pair.getRight();
	}
	
	
	static final ModConfigSpec serverSpec;
	public static final Server SERVER;
	static
	{
		Pair<Server, ModConfigSpec> pair = new ModConfigSpec.Builder().configure(Server::new);
		SERVER = pair.getLeft();
		serverSpec = pair.getRight();
	}
	
	@SubscribeEvent
	public static void onReload(final ModConfigEvent.Reloading event)
	{
		MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
		if(server != null && server.isSameThread())	//TODO Check if this will be true after server start. If not, use a static boolean together with a tick event instead
			DeployList.onConditionsUpdated(server);
	}
	
	/**
	 * To determine how much of the sylladex that is dropped on player death (when keepInventory is turned off)
	 */
	public enum DropMode
	{
		/**
		 * Only captchalogued items are dropped.
		 */
		ITEMS,
		/**
		 * Both captchalogued items and cards are dropped. (So that you have at most initialModusSize amount of cards)
		 */
		CARDS_AND_ITEMS,
		/**
		 * Everything is dropped, even the modus card.
		 */
		ALL
	}
	
	public enum AvailableOptions
	{
		BOTH,
		ON,
		OFF
	}
	
	public enum PermissionType
	{
		NONE,
		OPS,
		GAMEMODE,
		OPS_OR_GAMEMODE,
		ANYONE
	}
	
	public enum TorrentVisibility
	{
		NONE,
		SESSION,
		GLOBAL
	}
	
	public enum AnimationSpeed
	{
		NOTHING(0),
		SLOW(1),
		NORMAL(2),
		FAST(4);
		
		private final int factor;
		
		AnimationSpeed(int factor)
		{
			this.factor = factor;
		}
		
		public int getSpeed()
		{
			return factor;
		}
	}
}
