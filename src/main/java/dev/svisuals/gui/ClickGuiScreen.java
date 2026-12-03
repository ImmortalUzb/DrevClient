package dev.svisuals.gui;
import dev.svisuals.SVisualsClient;
import dev.svisuals.module.ClientModule;
import dev.svisuals.module.ModuleCategory;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import java.util.ArrayList;
import java.util.List;

public final class ClickGuiScreen extends Screen {
    private static final int W=430,H=286;
    private ModuleCategory selected=ModuleCategory.VISUALS;
    private final List<Row> rows=new ArrayList<>();
    public ClickGuiScreen(){super(Component.literal("SVisuals"));}
    @Override protected void init(){rebuild();}
    private void rebuild(){rows.clear(); int y=(height-H)/2+78; for(ClientModule m:SVisualsClient.MODULES.in(selected)){rows.add(new Row(m,y));y+=29;}}
    @Override public void render(GuiGraphics g,int mx,int my,float delta){
        renderBackground(g,mx,my,delta); int x=(width-W)/2,y=(height-H)/2;
        g.fill(0,0,width,height,0x99060910); g.fill(x,y,x+W,y+H,0xFF111827); g.fill(x,y,x+W,y+3,0xFF60A5FA);
        g.drawString(font,"SVisuals",x+18,y+15,0xFFFFFFFF,false);
        g.drawString(font,"CLIENT SETTINGS  •  1.21.11",x+18,y+32,0xFF94A3B8,false);
        int tx=x+16;
        for(ModuleCategory c:ModuleCategory.values()){g.fill(tx,y+53,tx+74,y+73,c==selected?0xFF2563EB:0xFF1F2937);g.drawCenteredString(font,c.name(),tx+37,y+59,0xFFFFFFFF);tx+=78;}
        for(Row r:rows){g.fill(x+16,r.y,x+W-16,r.y+24,0xFF1B2638);g.drawString(font,r.module.name(),x+26,r.y+8,0xFFE5E7EB,false);g.drawString(font,r.module.enabled()?"ON":"OFF",x+W-51,r.y+8,r.module.enabled()?0xFF4ADE80:0xFF94A3B8,false);}
        g.drawString(font,"Right Shift: close  •  Click a module to toggle",x+16,y+H-20,0xFF94A3B8,false);
        super.render(g,mx,my,delta);
    }
    @Override public boolean mouseClicked(double mx,double my,int button){
        if(button!=0)return super.mouseClicked(mx,my,button);
        int x=(width-W)/2,y=(height-H)/2,tx=x+16;
        for(ModuleCategory c:ModuleCategory.values()){if(mx>=tx&&mx<=tx+74&&my>=y+53&&my<=y+73){selected=c;rebuild();return true;}tx+=78;}
        for(Row r:rows)if(mx>=x+16&&mx<=x+W-16&&my>=r.y&&my<=r.y+24){r.module.toggle();SVisualsClient.CONFIG.save(SVisualsClient.MODULES);return true;}
        return super.mouseClicked(mx,my,button);
    }
    @Override public boolean isPauseScreen(){return false;}
    private record Row(ClientModule module,int y){}
}
