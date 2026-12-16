package tech.mby.questforge;
import org.bukkit.*;
import org.bukkit.block.*;
import org.bukkit.command.*;
import org.bukkit.entity.*;
import org.bukkit.event.*;
import org.bukkit.event.block.*;
import org.bukkit.event.entity.*;
import org.bukkit.event.player.*;
import org.bukkit.inventory.*;
import org.bukkit.inventory.meta.*;
import org.bukkit.persistence.*;
import org.bukkit.potion.*;
import io.papermc.paper.event.player.AsyncChatEvent;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.time.*;

public final class QuestForge extends Base {

 private static final Material[] TARGETS={Material.COAL_ORE,Material.IRON_ORE,Material.COPPER_ORE};
 private String day(){return LocalDate.now(ZoneOffset.UTC).toString();}
 private Material target(){return TARGETS[Math.floorMod(LocalDate.now(ZoneOffset.UTC).toEpochDay(),TARGETS.length)];}
 private String key(Player p){return "quest."+id(p)+"."+day();}
 private int goal(){return limit("goal",24,1,10000);}
 @EventHandler(priority=EventPriority.MONITOR,ignoreCancelled=true) public void place(BlockPlaceEvent e){
  if(Arrays.asList(TARGETS).contains(e.getBlockPlaced().getType()))data.set(mark(e.getBlockPlaced()),"1");
 }
 private String mark(Block b){return "placed."+b.getWorld().getUID()+"."+b.getX()+"."+b.getY()+"."+b.getZ();}
 @EventHandler(priority=EventPriority.MONITOR,ignoreCancelled=true) public void mine(BlockBreakEvent e){
  boolean placed=data.transaction(d->{String k=mark(e.getBlock());boolean exists=!d.get(k,"").isEmpty();if(exists)d.remove(k);return exists;});
  Player p=e.getPlayer();if(placed||e.getBlock().getType()!=target()||p.getGameMode()!=GameMode.SURVIVAL)return;
  String k=key(p);data.transaction(d->{if(d.number(k,0)<goal())d.increment(k,1);return null;});
 }
 private void status(Player p){say(p,"Daily contract: "+target()+" | "+data.number(key(p),0)+"/"+goal()+" | claimed: "+data.get(key(p)+".claimed","no"));}
 private void claim(Player p){
  String k=key(p);
  boolean ok=data.transaction(d->{if(d.number(k,0)<goal()||d.get(k+".claimed","no").equals("yes"))return false;d.set(k+".claimed","yes");return true;});
  if(ok){p.giveExp(limit("reward-xp",40,1,10000));say(p,"Reward claimed!");}else say(p,"Not complete or already claimed.");
 }
 private static final class Menu implements InventoryHolder { Inventory inventory; public Inventory getInventory(){return inventory;}}
 private void menu(Player p){
  Menu holder=new Menu(); Inventory inv=Bukkit.createInventory(holder,27,"QuestForge | Daily"); holder.inventory=inv;
  ItemStack icon=new ItemStack(target());ItemMeta m=icon.getItemMeta();m.setDisplayName("Mining contract");m.setLore(List.of(data.number(key(p),0)+"/"+goal(),"Click emerald to claim"));icon.setItemMeta(m);inv.setItem(11,icon);
  ItemStack reward=new ItemStack(Material.EMERALD);ItemMeta r=reward.getItemMeta();r.setDisplayName("Claim XP");reward.setItemMeta(r);inv.setItem(15,reward);p.openInventory(inv);
 }
 @EventHandler public void click(org.bukkit.event.inventory.InventoryClickEvent e){
  if(!(e.getView().getTopInventory().getHolder() instanceof Menu))return;e.setCancelled(true);
  if(e.getRawSlot()==15&&e.getWhoClicked() instanceof Player p)p.getScheduler().run(this,t->{if(p.hasPermission("questforge.use")){p.closeInventory();claim(p);}},null);
 }
 @EventHandler public void drag(org.bukkit.event.inventory.InventoryDragEvent e){if(e.getView().getTopInventory().getHolder() instanceof Menu)e.setCancelled(true);}
 @Override protected boolean handle(CommandSender s,String[] a){
  Player p=player(s);if(p==null)return true;if(a.length>1)return help(s);
  switch(a.length==0?"status":a[0].toLowerCase(Locale.ROOT)){case "status"->status(p);case "claim"->claim(p);case "menu"->menu(p);default->{return help(s);}}return true;
 }

}
