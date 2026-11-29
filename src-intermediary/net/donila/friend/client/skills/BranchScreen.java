/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.client.skills;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.donila.friend.McFriend;
import net.donila.friend.client.skills.Branches;
import net.donila.friend.client.skills.FightScreen;
import net.donila.friend.client.skills.SkillSounds;
import net.donila.friend.skills.BoryaProgress;
import net.donila.friend.skills.OpenSkills;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1041;
import net.minecraft.class_1109;
import net.minecraft.class_1113;
import net.minecraft.class_156;
import net.minecraft.class_1799;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_437;
import net.minecraft.class_4587;
import net.minecraft.class_6880;
import net.minecraft.class_7833;
import net.minecraft.class_8002;

@Environment(value=EnvType.CLIENT)
public class BranchScreen
extends class_437 {
    private static final int ШИР = 370;
    private static final int ВЫС = 244;
    private static final int РАМКА = 9;
    private static final int ШАПКА = 40;
    private static final int КОЛ = 70;
    private static final int ШАГ = 46;
    private static final int КАРТ_Ш = 374;
    private static final int КАРТ_В = 253;
    private static final class_2960 КРИТ = class_2960.method_60656((String)"textures/particle/critical_hit.png");
    private static final class_2960 ВЗМАХ = class_2960.method_60656((String)"textures/particle/sweep_3.png");
    private static final class_2960 ОПЫТ_ФОН = class_2960.method_60656((String)"hud/experience_bar_background");
    private static final class_2960 ОПЫТ = class_2960.method_60656((String)"hud/experience_bar_progress");
    private final class_437 родитель;
    private final Branches.Ветка ветка;
    private static final int ВЫЕЗД = 160;
    private static final int ВОЗВРАТ = 120;
    private static final int ПОДСКАЗКА_МС = 160;
    private static final float РОСТ_ЗНАЧКА = 0.12f;
    private final Map<String, Ход> ход = new HashMap<String, Ход>();
    private Branches.Узел под;
    private long подсказкаС;

    public BranchScreen(class_437 родитель, Branches.Ветка ветка) {
        super((class_2561)class_2561.method_43470((String)ветка.название()));
        this.родитель = родитель;
        this.ветка = ветка;
    }

    public void method_25419() {
        this.field_22787.method_1507(this.родитель);
    }

    public boolean method_25421() {
        return false;
    }

    private Branches.Вид вид(Branches.Узел n) {
        if (n.вид() == Branches.Вид.ПУСТО) {
            return Branches.Вид.ПУСТО;
        }
        return OpenSkills.открыт(this.ветка.id(), n.id()) ? Branches.Вид.ЕСТЬ : Branches.Вид.МОЖНО;
    }

    public boolean method_25402(double mouseX, double mouseY, int кнопка) {
        if (кнопка == 0 && this.под != null && this.вид(this.под) == Branches.Вид.МОЖНО) {
            if (BoryaProgress.взять(this.под.id())) {
                this.field_22787.method_1483().method_4873((class_1113)class_1109.method_47978((class_6880)class_3417.field_15015, (float)1.0f));
                SkillSounds.звук(class_3417.field_14627, 0.22, 1.1);
                SkillSounds.звук(class_3417.field_26980, 0.5, 1.0);
            } else {
                SkillSounds.звук((class_3414)class_3417.field_14624.comp_349(), 0.35, 0.7);
            }
            return true;
        }
        return super.method_25402(mouseX, mouseY, кнопка);
    }

    private static int цх(Branches.Узел n) {
        return 10 + n.ст() * 70 - 35;
    }

    private static int цу(Branches.Узел n) {
        return 72 + n.ряд() * 46;
    }

    private float масштаб() {
        class_1041 окно = this.field_22787.method_22683();
        return (float)((double)FightScreen.пикселейНаТочку(окно, 370, 244) / окно.method_4495());
    }

    private Ход ход(Branches.Узел n) {
        return this.ход.computeIfAbsent(n.id(), id -> new Ход());
    }

    private static double сПерелётом(double t) {
        double c1 = 1.70158;
        double c3 = c1 + 1.0;
        return 1.0 + c3 * Math.pow(t - 1.0, 3.0) + c1 * Math.pow(t - 1.0, 2.0);
    }

    private static double плавно(double t) {
        return t * t * (3.0 - 2.0 * t);
    }

    private static int рост(double v) {
        return v > 0.66 ? 2 : (v > 0.2 ? 1 : 0);
    }

    private void навести(Branches.Узел над, long now) {
        for (Branches.Узел n : this.ветка.узлы()) {
            Ход х = this.ход(n);
            int цель = n == над ? 1 : 0;
            if (х.цель == цель) continue;
            х.цель = цель;
            х.от = х.v;
            х.t0 = now;
            х.идёт = true;
        }
    }

    private void шаг(long now) {
        for (Ход х : this.ход.values()) {
            if (!х.идёт) continue;
            double t = Math.min(1.0, (double)(now - х.t0) / (double)(х.цель == 1 ? 160 : 120));
            х.v = х.цель == 1 ? х.от + (1.0 - х.от) * BranchScreen.сПерелётом(t) : х.от * (1.0 - BranchScreen.плавно(t));
            х.идёт = t < 1.0;
        }
    }

    private Branches.Узел найти(double x, double y) {
        if (this.под != null && Math.hypot(x + 0.5 - (double)BranchScreen.цх(this.под), y + 0.5 - (double)BranchScreen.цу(this.под)) <= 19.0) {
            return this.под;
        }
        for (Branches.Узел n : this.ветка.узлы()) {
            if (!(Math.hypot(x + 0.5 - (double)BranchScreen.цх(n), y + 0.5 - (double)BranchScreen.цу(n)) <= 16.0)) continue;
            return n;
        }
        return null;
    }

    public void method_25394(class_332 g, int mouseX, int mouseY, float partialTick) {
        this.method_25420(g, mouseX, mouseY, partialTick);
        long now = class_156.method_658();
        float k = this.масштаб();
        class_1041 окно = this.field_22787.method_22683();
        double gs = окно.method_4495();
        double p = (double)k * gs;
        float x0 = (float)(Math.floor(((double)окно.method_4489() - 370.0 * p) / 2.0) / gs);
        float y0 = (float)(Math.floor(((double)окно.method_4506() - 244.0 * p) / 2.0 + 3.0 * p) / gs);
        Branches.Узел над = this.найти(((float)mouseX - x0) / k, ((float)mouseY - y0) / k);
        if (над != this.под) {
            this.под = над;
            this.навести(над, now);
            if (над != null) {
                SkillSounds.звук((class_3414)class_3417.field_15204.comp_349(), 0.15, 1.6 * ((double)SkillSounds.разброс() * 0.05 + 1.0));
                this.подсказкаС = now;
            }
        }
        this.шаг(now);
        class_4587 pose = g.method_51448();
        pose.method_22903();
        pose.method_46416(x0, y0, 0.0f);
        pose.method_22905(k, k, 1.0f);
        RenderSystem.enableBlend();
        g.method_25290(this.ветка.окно(), -2, -7, 0.0f, 0.0f, 374, 253, 374, 253);
        this.связи(g);
        for (Branches.Узел n : this.ветка.узлы()) {
            this.кружок(g, n, BranchScreen.рост(this.ход((Branches.Узел)n).v));
        }
        ArrayList<Branches.Узел> поПорядку = new ArrayList<Branches.Узел>(this.ветка.узлы());
        поПорядку.sort((a, b) -> Double.compare(this.ход((Branches.Узел)a).v, this.ход((Branches.Узел)b).v));
        for (Branches.Узел n : поПорядку) {
            this.значок(g, n, this.ход((Branches.Узел)n).v);
        }
        this.опыт(g);
        if (this.под != null) {
            this.подсказка(g, this.под, now, ((float)this.field_22789 - x0) / k);
        }
        pose.method_22909();
    }

    private void связи(class_332 g) {
        for (int r = 0; r < 4; ++r) {
            if (this.ветка.безСвязей().contains(r)) continue;
            Branches.Узел пред = null;
            for (int ст = 1; ст <= 5; ++ст) {
                Branches.Узел n = this.узел(r, ст);
                if (n == null) continue;
                if (пред != null) {
                    int x1 = BranchScreen.цх(пред);
                    int x2 = BranchScreen.цх(n);
                    int y = BranchScreen.цу(n);
                    boolean вкл = this.вид(пред) == Branches.Вид.ЕСТЬ && this.вид(n) == Branches.Вид.ЕСТЬ;
                    g.method_25294(x1 - 1, y - 1, x2 + 2, y + 2, -956301312);
                    g.method_25294(x1, y, x2 + 1, y + 1, вкл ? -1 : -8224120);
                }
                пред = n;
            }
        }
    }

    private Branches.Узел узел(int ряд, int ст) {
        for (Branches.Узел n : this.ветка.узлы()) {
            if (n.ряд() != ряд || n.ст() != ст) continue;
            return n;
        }
        return null;
    }

    private void кружок(class_332 g, Branches.Узел n, int рост) {
        int cx = BranchScreen.цх(n);
        int cy = BranchScreen.цу(n);
        g.method_51452();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        g.method_52706(McFriend.id("skills/branch_shadow"), cx - 26, cy - 24, 52, 52);
        Branches.Вид в = this.вид(n);
        if (в == Branches.Вид.ЕСТЬ) {
            g.method_52706(McFriend.id("skills/branch_gold_" + рост), cx - 24, cy - 24, 48, 48);
        }
        g.method_52706(McFriend.id(в == Branches.Вид.ПУСТО ? "skills/branch_empty_" + рост : "skills/borya_3_" + рост), cx - 24, cy - 24, 48, 48);
    }

    private void значок(class_332 g, Branches.Узел n, double f) {
        boolean веер;
        if (n.вид() == Branches.Вид.ПУСТО) {
            g.method_51433(this.field_22793, "?", BranchScreen.цх(n) - 2, BranchScreen.цу(n) - 4, 0x9A9A9A, true);
            return;
        }
        float cx = (float)BranchScreen.цх(n) + n.sx();
        float cy = (float)BranchScreen.цу(n) + n.sy() - (float)Math.max(0.0, f);
        float к = 1.0f + 0.12f * (float)f;
        float кт = 1.0f + 0.04f * (float)f;
        float сдв = 2.0f + (float)Math.max(0.0, f);
        float ал = (float)Math.min(1.0, Math.max(0.0, f * 4.0));
        float тень = 0.6f - 0.1f * (float)Math.max(0.0, f);
        boolean bl = веер = !n.веер().isEmpty() && f > 0.001;
        if (веер) {
            for (Branches.Веер в : n.веер()) {
                this.предмет(g, в.что(), cx + сдв, cy + сдв, кт, в.угол() * (float)f, n.рукX(), n.рукY(), 0.0f, 0.0f, 0.0f, 0.0f, ал * тень);
            }
        }
        this.предмет(g, n.значок(), cx + сдв, cy + сдв, кт, 0.0f, n.рукX(), n.рукY(), 1.0f, 0.0f, 0.0f, 0.0f, тень);
        if (веер) {
            for (Branches.Веер в : n.веер()) {
                this.предмет(g, в.что(), cx, cy, к, в.угол() * (float)f, n.рукX(), n.рукY(), 2.0f, 1.0f, 1.0f, 1.0f, ал);
            }
        }
        if (n.знак() == Branches.Знак.ВЗМАХ) {
            this.поверх(g, ВЗМАХ, cx, cy, к, 0, 0, 16, 32, 3.0f, 0.75f);
        }
        this.предмет(g, n.значок(), cx, cy, к, 0.0f, n.рукX(), n.рукY(), 4.0f, 1.0f, 1.0f, 1.0f, 1.0f);
        if (n.знак() == Branches.Знак.КРИТ) {
            this.поверх(g, КРИТ, cx, cy, к, 8, 0, 8, 8, 400.0f, 1.0f);
        }
    }

    private void предмет(class_332 g, class_1799 s, float x, float y, float мас, float угол, float px, float py, float z, float r, float gg, float b, float a) {
        class_4587 pose = g.method_51448();
        pose.method_22903();
        pose.method_46416(x + px * мас, y + py * мас, z);
        if (угол != 0.0f) {
            pose.method_22907(class_7833.field_40718.rotationDegrees(угол));
        }
        pose.method_46416(-16.0f * мас - px * мас, -16.0f * мас - py * мас, 0.0f);
        pose.method_22905(2.0f * мас, 2.0f * мас, 1.0f);
        RenderSystem.setShaderColor((float)r, (float)gg, (float)b, (float)a);
        g.method_51427(s, 0, 0);
        g.method_51452();
        RenderSystem.setShaderColor((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        pose.method_22909();
    }

    private void поверх(class_332 g, class_2960 tex, float x, float y, float мас, int u, int v, int размер, int текстура, float z, float a) {
        class_4587 pose = g.method_51448();
        pose.method_22903();
        pose.method_46416(x - 16.0f * мас, y - 16.0f * мас, z);
        pose.method_22905(2.0f * мас, 2.0f * мас, 1.0f);
        RenderSystem.enableBlend();
        RenderSystem.setShaderColor((float)1.0f, (float)1.0f, (float)1.0f, (float)a);
        g.method_25293(tex, u, v, размер, размер, 0.0f, 0.0f, текстура, текстура, текстура, текстура);
        RenderSystem.setShaderColor((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        pose.method_22909();
    }

    private void опыт(class_332 g) {
        int очки;
        int ox = 185;
        int oy = 40;
        g.method_51452();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        g.method_52706(ОПЫТ_ФОН, ox - 91, oy, 182, 5);
        int пw = (int)Math.floor(182.0f * BoryaProgress.доля());
        if (пw > 0) {
            g.method_52708(ОПЫТ, 182, 5, 0, 0, ox - 91, oy, пw, 5);
        }
        if ((очки = BoryaProgress.очки()) > 0) {
            String тк = "Очки: " + очки;
            g.method_51433(this.field_22793, тк, 353 - this.field_22793.method_1727(тк), oy - 2, 8453920, true);
        }
        String ур = String.valueOf(BoryaProgress.заработано());
        int ux = ox - this.field_22793.method_1727(ур) / 2 + 1;
        int uy = oy - 9;
        g.method_51433(this.field_22793, ур, ux + 1, uy, 0, false);
        g.method_51433(this.field_22793, ур, ux - 1, uy, 0, false);
        g.method_51433(this.field_22793, ур, ux, uy + 1, 0, false);
        g.method_51433(this.field_22793, ур, ux, uy - 1, 0, false);
        g.method_51433(this.field_22793, ур, ux, uy, 8453920, false);
    }

    private String предыдущий(Branches.Узел n) {
        Branches.Узел пред = this.узел(n.ряд(), n.ст() - 1);
        return пред == null ? "" : пред.имя().toLowerCase(Locale.ROOT);
    }

    private List<FightScreen.Строка> строки(Branches.Узел n) {
        FightScreen.Строка как;
        if (n.вид() == Branches.Вид.ПУСТО) {
            return List.of(new FightScreen.Строка(this.ветка.ряды().get(n.ряд()) + " — ступень " + n.ст(), 0xFFFFFF), new FightScreen.Строка("Что здесь будет — решим.", 0xAAAAAA));
        }
        if (this.вид(n) == Branches.Вид.ЕСТЬ) {
            как = new FightScreen.Строка("Взято", 0x55FF55);
        } else if (!BoryaProgress.доступен(n.id())) {
            как = new FightScreen.Строка("Сначала: " + this.предыдущий(n), 0x8A8A8A);
        } else {
            как = new FightScreen.Строка("Можно взять — нужно очко", 0xFFAA00);
            как.хвост = "твое";
            как.хвост2 = ". Нагибайся";
        }
        ArrayList<FightScreen.Строка> стр = new ArrayList<FightScreen.Строка>(List.of(new FightScreen.Строка(n.имя(), 0xFFFFFF), new FightScreen.Строка(n.что(), 0xAAAAAA)));
        if (Branches.ЗАБАГОВАНЫ.contains(n.id())) {
            стр.add(new FightScreen.Строка("Пока очень забаговано", 0xFF5555));
        }
        if (!n.место()) {
            стр.add(new FightScreen.Строка("Место в древе — не решено", 0x8A8A8A));
        }
        стр.add(как);
        return стр;
    }

    private void подсказка(class_332 g, Branches.Узел n, long now, float справа) {
        List<FightScreen.Строка> строки = this.строки(n);
        double τ = (double)(now - this.подсказкаС) - 6000.0;
        for (FightScreen.Строка строка : строки) {
            if (строка.хвост == null) continue;
            строка.шире = FightScreen.зажать(τ / 300.0, 0.0, 1.0);
            строка.хвостА = BranchScreen.плавно(FightScreen.зажать((τ - 300.0) / 2500.0, 0.0, 1.0));
            double τ2 = τ - 7800.0;
            строка.шире2 = FightScreen.зажать(τ2 / 300.0, 0.0, 1.0);
            строка.хвост2А = BranchScreen.плавно(FightScreen.зажать((τ2 - 300.0) / 2500.0, 0.0, 1.0));
        }
        int w = 0;
        for (FightScreen.Строка s : строки) {
            w = Math.max(w, this.ширина(s));
        }
        int n2 = строки.size() == 1 ? 8 : строки.size() * 10;
        int cx = BranchScreen.цх(n);
        int cy = BranchScreen.цу(n);
        int ay = cy - 12;
        boolean вправо = (float)(cx + 12 + w + 8) <= справа;
        int ox = вправо ? cx + 12 : cx - 12;
        int x = вправо ? ox + 4 : ox - w - 4;
        int y = ay - n2 - 4;
        double p = Math.min(1.0, (double)(now - this.подсказкаС) / 160.0);
        double м = Math.max(0.0, BranchScreen.сПерелётом(p));
        if (м < 0.01) {
            return;
        }
        class_4587 pose = g.method_51448();
        pose.method_22903();
        pose.method_46416((float)ox, (float)ay, 400.0f);
        pose.method_22905((float)м, (float)м, 1.0f);
        pose.method_46416((float)(-ox), (float)(-ay), 0.0f);
        class_8002.method_47946((class_332)g, (int)x, (int)y, (int)w, (int)n2, (int)0);
        int yy = y;
        for (int i = 0; i < строки.size(); ++i) {
            FightScreen.Строка s = строки.get(i);
            int c = 0xFF000000 | s.c;
            g.method_51433(this.field_22793, s.t, x, yy, c, true);
            if (s.хвост != null) {
                this.текст(g, s.хвост, x + this.field_22793.method_1727(s.t) + 4, yy, FightScreen.сАльфой(c, s.хвостА));
            }
            if (s.хвост2 != null && s.хвост2А > 0.0) {
                int x2 = x + this.field_22793.method_1727(s.t) + 4 + this.field_22793.method_1727(s.хвост);
                this.текст(g, s.хвост2, x2, yy, FightScreen.сАльфой(c, s.хвост2А));
                RenderSystem.setShaderColor((float)1.0f, (float)1.0f, (float)1.0f, (float)((float)s.хвост2А));
                FightScreen.картинка(g, FightScreen.ТРОЛЛЬ, x2 + this.field_22793.method_1727(s.хвост2) + 4, (double)(yy + 4) - 6.0, FightScreen.КАРТИНКА_Ш, 12.0, 0, 0, 68, 64, 68, 64);
                RenderSystem.setShaderColor((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
            }
            yy += 10 + (i == 0 ? 2 : 0);
        }
        pose.method_22909();
    }

    private int ширина(FightScreen.Строка s) {
        int w = this.field_22793.method_1727(s.t);
        if (s.хвост != null && s.шире > 0.0) {
            w += (int)Math.round((double)(4 + this.field_22793.method_1727(s.хвост)) * s.шире);
        }
        if (s.хвост2 != null && s.шире2 > 0.0) {
            w += (int)Math.round((double)(this.field_22793.method_1727(s.хвост2) + 4 + FightScreen.КАРТИНКА_Ш) * s.шире2);
        }
        return w;
    }

    private void текст(class_332 g, String s, int x, int y, int argb) {
        if (argb >>> 24 >= 4) {
            g.method_51433(this.field_22793, s, x, y, argb, true);
        }
    }

    @Environment(value=EnvType.CLIENT)
    private static final class Ход {
        int цель;
        double от;
        double v;
        long t0 = -1L;
        boolean идёт;

        private Ход() {
        }
    }
}

