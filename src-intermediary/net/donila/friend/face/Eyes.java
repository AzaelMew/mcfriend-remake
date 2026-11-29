/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.face;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import net.donila.friend.debug.Откуда;
import net.donila.friend.entity.BoryaEntity;
import net.donila.friend.entity.WalkerEntity;
import net.donila.friend.face.Aim;
import net.donila.friend.face.Blink;
import net.donila.friend.face.EyeWand;
import net.donila.friend.face.Face;
import net.donila.friend.face.FacePanel;
import net.donila.friend.face.Trick;
import net.donila.friend.meter.Tiredness;
import net.donila.friend.task.Faint;
import net.donila.friend.task.Gaze;
import net.minecraft.class_1282;
import net.minecraft.class_1297;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1429;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2940;
import net.minecraft.class_2945;
import net.minecraft.class_3532;

public final class Eyes {
    private final class_1308 who;
    private final class_2940<class_2487> FACE;
    private boolean головаМоя = true;
    private Кукла кукла;
    private class_1297 отДелаКто;
    private class_243 отДелаГде;
    private boolean отДелаЖивая;
    private boolean отДелаГлазами;
    private String откудаВзгляда;
    private String откудаЛица;
    private class_243 ноги;
    private boolean ногиРабота;
    private int ногиТик = Integer.MIN_VALUE;
    private class_243 вздрогнулКуда;
    private int вздрогнулТиков = 0;
    private boolean вздрогнулСейчас = false;
    private boolean вздрогнулСрочно = true;
    private boolean вздрогнулГоловой = false;
    private boolean вздрогнулРазгляд = false;
    private class_1297 стережёт;
    private static final float СНОВА_ДОСТАЁТ = 15.0f;
    private boolean слежкаМимо;
    private boolean делоМимо;
    private class_243 итогЦель;
    private String итогЧей = "";
    private int цельКто = -1;
    private int отправленКто = -1;
    private int клиентКто = -1;
    private float последнийУгол = Float.MAX_VALUE;
    private Face face = Face.CALM;
    private long blinkStarted = 0L;
    private Integer blinkKnown = null;
    private class_1297 обидчик;
    private class_243 обидчикГде;
    private int смотретьНаОбидчика = 0;
    private static final int ОГЛЯНУЛСЯ_НА_БЕГУ = 10;
    private static final int ОТПУСТИЛ_НА_БЕГУ = 4;
    private boolean срочно = false;
    private int отпускаем = 0;
    private int отпускаемВсего = 1;
    private float отправленСонные = -1.0f;
    private float сонныеКлиент;
    static final double СОННЫЕ_С = 5.0;
    static final float СОННЫЕ_ВЕКИ = 40.0f;
    private static final float УСТАЛ_ГОЛОВА = 12.0f;
    private static final float УСТАЛ_ПРЕДЕЛ = 18.0f;
    private static final float НАКЛОН_ВНИЗ = 35.0f;
    static final float ВВЕРХ_НА_ТЕБЯ = 65.0f;
    static final float ВНИЗ_НА_ТЕБЯ = 65.0f;
    static final float ВВЕРХ_НА_НЕБО = 25.0f;
    static final double НЕБО_ДАЛЬШЕ = 64.0;
    private final float[] хвост = new float[12];
    private double хвостС = -1.0;
    private float хвостЗа = 0.2f;
    private int выходкаКакаяЗнал = 0;
    private long часыТик = Long.MIN_VALUE;
    private long часыНано;
    private double часыБыло;
    private static final double WATCH_RANGE = 32.0;
    private static final int WATCH_LOG = 100;
    private static final boolean ПИСАТЬ_ВЗГЛЯД = false;
    private class_243 записаннаяЦель;
    private int пишемТиков;
    private static final float STRAIGHT = 3.0f;
    private static final int ГОЛОВОЙ_ПОСЛЕ_ГЛАЗ = 3;
    private boolean ведёмГолову = false;
    private int косоТиков = 0;
    private boolean отШеи = false;
    private class_243 прошлоеНаправление = null;
    private int морганийОтВзгляда = 0;
    private static final int ОТ_ВЗГЛЯДА_НЕ_ЧАЩЕ = 20;
    private int отВзглядаЖдать = 0;
    private static final int BLINK_REST = 5;
    private static final int IDLE_FLOOR = 20;
    private int отдыхает = 0;
    private int доСледующего = -1;
    private int двойноеЧерез = 0;
    private int неМоргатьТиков = 0;
    private static final double HOLD_AHEAD = 16.0;
    private static final float ГЛАЗАМ_ЗАПАС = 5.0f;
    private static final int RAMP = 5;
    private static final float TAIL = 20.0f;
    private static final float ХВОСТ_ШАГОВ = 2.5f;
    private int тиковВедём = 0;
    private float скоростьВбок = 1.0f;
    private float скоростьНаклона = 1.0f;
    private float былПоворот;
    private float былНаклон;
    private int былТик = Integer.MIN_VALUE;
    private static final double НА_ХОДУ = 0.05;
    private float торможениеСейчас = 1.0f;
    private boolean ставитГолову = false;
    private boolean наклонЗаведён = false;
    private float наклонСейчас;
    private boolean зрачкиЗаведены = false;
    private float зЛХ;
    private float зЛУ;
    private float зПХ;
    private float зПУ;
    private long зрачкиКогда;
    private boolean зрачкиДоехали = true;
    private long приехалиКогда = 0L;
    private boolean размерЗаведён = false;
    private float ширинаСейчас;
    private float высотаСейчас;
    private long размерКогда;
    private float[] векиСейчас = null;
    private long векиКогда;
    private boolean векиЕдут = false;
    private float плавВбок;
    private float плавВвысь;
    private float плавЦельВбок;
    private float плавЦельВвысь;
    private long ждётДо = 0L;
    private long плаваниеКогда = 0L;
    private int выходкаКакая = 0;
    private int выходкаНомер = 0;
    private int доВыходки = -1;
    private int выходкаИдётТиков = 0;
    private Float выходкаДержит = null;
    private boolean выходкаОтДела = false;
    private Integer выходкаЗнал = null;
    private double выходкаНачалась = -1.0;
    private final float[] выходкаСейчас = new float[12];
    private boolean выходкаРеплики;
    private int ждётКакая = 0;
    private float ждётДержит = -1.0f;
    private boolean ждётРеплики;
    private long ждётС;
    private boolean состояние;
    private boolean злится;
    private int бойЛицо = 0;
    private long бойДо = -4611686018427387904L;
    private static final float БОЙ_ДЕРЖИТ = 1.0f;
    private long обязательноеДо = -4611686018427387904L;

    public Eyes(class_1308 who, class_2940<class_2487> ключ) {
        this.who = who;
        this.FACE = ключ;
    }

    public Eyes головаСвоя(boolean своя) {
        this.головаМоя = своя;
        return this;
    }

    public void кукла(Кукла кукла) {
        this.кукла = кукла;
    }

    public String откудаВзгляда() {
        return this.откудаВзгляда;
    }

    public String откудаЛица() {
        return this.откудаЛица;
    }

    public void откудаЛица(String где) {
        this.откудаЛица = где;
    }

    public void смотреть(class_1297 кто) {
        if (this.дуется(кто)) {
            return;
        }
        this.откудаВзгляда = Откуда.где();
        this.отДелаКто = кто;
        this.отДелаГде = null;
        this.отДелаЖивая = кто instanceof class_1309;
        this.отДелаГлазами = false;
    }

    public void смотреть(class_243 куда, boolean живая) {
        if (this.наТого(куда)) {
            return;
        }
        this.откудаВзгляда = Откуда.где();
        this.отДелаКто = null;
        this.отДелаГде = куда;
        this.отДелаЖивая = живая;
        this.отДелаГлазами = false;
    }

    private boolean дуется(class_1297 кто) {
        BoryaEntity боря;
        class_1308 class_13082 = this.who;
        return class_13082 instanceof BoryaEntity && (боря = (BoryaEntity)class_13082).дуетсяНа(кто) && !боря.фразаТебе();
    }

    private boolean наТого(class_243 куда) {
        BoryaEntity боря;
        class_1308 class_13082;
        if (куда == null || !((class_13082 = this.who) instanceof BoryaEntity) || (боря = (BoryaEntity)class_13082).фразаТебе()) {
            return false;
        }
        class_1657 на = боря.дуетсяНаКого();
        return на != null && на.method_33571().method_1025(куда) < 2.25;
    }

    public void глянуть(class_243 куда) {
        if (this.наТого(куда)) {
            return;
        }
        this.смотреть(куда, false);
        this.отДелаГлазами = true;
        if (this.вздрогнулТиков <= 0 || !this.вздрогнулГоловой) {
            this.ведёмГолову = false;
            this.косоТиков = 0;
        }
    }

    public void ноги(class_243 куда, boolean работа) {
        this.ноги = куда;
        this.ногиРабота = работа;
        this.ногиТик = this.who.field_6012;
    }

    private class_243 ногиСейчас(boolean работа) {
        return this.ноги != null && this.ногиРабота == работа && this.who.field_6012 - this.ногиТик <= 1 ? this.ноги : null;
    }

    public void вздрогнуть(class_243 куда, int тиков) {
        this.вздрогнулКуда = куда;
        this.вздрогнулТиков = Math.max(0, тиков);
        this.вздрогнулСрочно = true;
        this.вздрогнулГоловой = false;
        this.вздрогнулРазгляд = false;
    }

    public void оглянуться(class_243 куда, int тиков) {
        if (this.наТого(куда)) {
            return;
        }
        this.вздрогнулКуда = куда;
        this.вздрогнулТиков = Math.max(0, тиков);
        this.вздрогнулСрочно = false;
        this.вздрогнулГоловой = false;
        this.вздрогнулРазгляд = false;
    }

    public void глядетьГоловой(class_243 куда, int тиков) {
        if (this.наТого(куда)) {
            return;
        }
        this.оглянуться(куда, тиков);
        this.вздрогнулГоловой = true;
    }

    public void разглядывать(class_243 куда, int тиков) {
        if (this.наТого(куда)) {
            return;
        }
        this.глядетьГоловой(куда, тиков);
        this.вздрогнулРазгляд = true;
    }

    public boolean оглядывается() {
        return this.вздрогнулТиков > 0;
    }

    public class_243 кудаОглядывается() {
        return this.вздрогнулТиков > 0 ? this.вздрогнулКуда : null;
    }

    public void стеречь(class_1297 кого) {
        this.стережёт = кого;
    }

    public class_1297 стережёт() {
        return this.стережёт;
    }

    private boolean наХодуНеДовернуть(class_243 точка, boolean былоМимо) {
        double dz;
        WalkerEntity ходок;
        if (!Gaze.ТЕЛО_У_НОГ) {
            return false;
        }
        class_1308 class_13082 = this.who;
        if (!(class_13082 instanceof WalkerEntity) || !(ходок = (WalkerEntity)class_13082).ногиВедутТело()) {
            return false;
        }
        double dx = точка.field_1352 - this.who.method_23317();
        if (dx * dx + (dz = точка.field_1350 - this.who.method_23321()) * dz < 1.0E-4) {
            return false;
        }
        float кЦели = (float)(class_3532.method_15349((double)dz, (double)dx) * 57.29577951308232) - 90.0f;
        float предел = (float)this.who.method_5986() - (былоМимо ? 15.0f : 0.0f);
        return Math.abs(class_3532.method_15393((float)(кЦели - this.who.field_6283))) > предел;
    }

    private boolean наХодуНеДовернутьКакБыло(class_1297 злой) {
        double dz;
        double dx = this.who.method_23317() - this.who.field_6014;
        if (Math.hypot(dx, dz = this.who.method_23321() - this.who.field_5969) <= 0.05) {
            return false;
        }
        float курс = (float)(class_3532.method_15349((double)dz, (double)dx) * 57.29577951308232) - 90.0f;
        float кЗлому = (float)(class_3532.method_15349((double)(злой.method_23321() - this.who.method_23321()), (double)(злой.method_23317() - this.who.method_23317())) * 57.29577951308232) - 90.0f;
        return Math.abs(class_3532.method_15393((float)(кЗлому - курс))) > (float)this.who.method_5986();
    }

    public String итогМимо() {
        return this.делоМимо ? "цель дела головой не достать" : (this.слежкаМимо ? "злого головой не достать" : "");
    }

    public class_243 итогЦель() {
        return this.итогЦель;
    }

    public String итогЧей() {
        return this.итогЧей;
    }

    public class_243 точка() {
        return this.отДелаКто == null ? this.отДелаГде : null;
    }

    public class_1297 кто() {
        return this.отДелаКто;
    }

    public boolean глазами() {
        return this.отДелаГлазами;
    }

    public boolean ведётГолову() {
        return this.ведёмГолову;
    }

    public int цельКто() {
        return this.клиентКто;
    }

    public void отпустить() {
        this.откудаВзгляда = Откуда.где();
        this.отДелаКто = null;
        this.отДелаГде = null;
        this.отДелаГлазами = false;
        this.последнийУгол = Float.MAX_VALUE;
    }

    public boolean наЦели() {
        if (this.куданибудь() == null || this.ведёмГолову) {
            return false;
        }
        return this.последнийУгол <= this.ходЗрачков();
    }

    public float ходЗрачков() {
        return Math.min(FacePanel.squint(), this.face.pupilReach());
    }

    private static class_243 голова(class_1297 кто) {
        class_243 глаза = кто.method_33571();
        if (!(кто instanceof class_1429)) {
            return глаза;
        }
        double поворот = Math.toRadians(кто.method_5791());
        double вперёд = (double)кто.method_17681() * 0.6;
        return глаза.method_1031(-Math.sin(поворот) * вперёд, 0.0, Math.cos(поворот) * вперёд);
    }

    private class_243 куданибудь() {
        if (this.отДелаКто != null) {
            if (this.отДелаКто.method_31481() || this.отДелаКто.method_37908() != this.who.method_37908()) {
                this.отДелаКто = null;
            } else {
                return Eyes.голова(this.отДелаКто);
            }
        }
        return this.отДелаГде;
    }

    public static class_2487 начало() {
        return Face.CALM.save();
    }

    public void tick() {
        boolean голову;
        class_1657 рядом;
        class_243 отДелаКуда;
        BoryaEntity боря;
        class_243 куда;
        if (this.who.method_37908().field_9236) {
            if (this.выходкаЗнал == null) {
                this.разобратьЛицо();
            }
            return;
        }
        class_243 цель = null;
        boolean живая = false;
        this.цельКто = -1;
        this.срочно = false;
        if (this.смотретьНаОбидчика > 0) {
            --this.смотретьНаОбидчика;
            куда = this.кудаОбидчик();
            if (куда != null) {
                цель = куда;
                живая = this.обидчик != null;
                this.цельКто = this.обидчик != null ? this.обидчик.method_5628() : -1;
                this.срочно = true;
                if (this.смотретьНаОбидчика == 0) {
                    BoryaEntity боря2;
                    this.отпускаемВсего = Math.max(1, Math.round(FacePanel.face().hurtBack() * 20.0f));
                    class_1308 class_13082 = this.who;
                    if (class_13082 instanceof BoryaEntity && (боря2 = (BoryaEntity)class_13082).бежитОтЗлого()) {
                        this.отпускаемВсего = Math.min(this.отпускаемВсего, 4);
                    }
                    this.отпускаем = this.отпускаемВсего;
                }
            } else {
                this.смотретьНаОбидчика = 0;
                this.отпускаем = 0;
            }
        } else if (this.отпускаем > 0 && this.вздрогнулТиков > 0 && (this.вздрогнулГоловой || (куда = this.who) instanceof BoryaEntity && (боря = (BoryaEntity)куда).фразаТебе())) {
            this.отпускаем = 0;
        } else if (this.отпускаем > 0) {
            --this.отпускаем;
            class_243 откуда = this.кудаОбидчик();
            if (откуда != null) {
                float доля = Eyes.сглад(1.0f - (float)this.отпускаем / (float)this.отпускаемВсего);
                цель = откуда.method_35590(this.прямоПередСобой(), (double)доля);
                живая = false;
            } else {
                this.отпускаем = 0;
            }
        }
        this.вздрогнулСейчас = false;
        if (this.вздрогнулТиков > 0) {
            --this.вздрогнулТиков;
            if (цель == null && this.вздрогнулКуда != null) {
                цель = this.вздрогнулКуда;
                живая = false;
                this.срочно = this.вздрогнулСрочно;
                this.вздрогнулСейчас = true;
            }
        }
        boolean отНог = false;
        class_243 работа = this.ногиСейчас(true);
        if (цель == null && работа != null) {
            цель = работа;
            живая = false;
            отНог = true;
        }
        boolean отСлежки = false;
        boolean злойМимо = false;
        if (цель == null && this.стережёт != null) {
            if (this.стережёт.method_31481() || this.стережёт.method_37908() != this.who.method_37908()) {
                this.стережёт = null;
            } else {
                злойМимо = Gaze.ТЕЛО_У_НОГ ? this.наХодуНеДовернуть(Eyes.голова(this.стережёт), this.слежкаМимо) : this.наХодуНеДовернутьКакБыло(this.стережёт);
                if (!злойМимо) {
                    цель = Eyes.голова(this.стережёт);
                    this.цельКто = this.стережёт.method_5628();
                    живая = true;
                    отСлежки = true;
                }
            }
        }
        this.слежкаМимо = злойМимо;
        boolean отДелаЦель = false;
        boolean цельДелаМимо = false;
        class_243 class_2432 = отДелаКуда = цель == null ? this.куданибудь() : null;
        if (отДелаКуда != null && !(цельДелаМимо = this.наХодуНеДовернуть(отДелаКуда, this.делоМимо))) {
            цель = отДелаКуда;
            this.цельКто = this.отДелаКто != null ? this.отДелаКто.method_5628() : -1;
            живая = this.отДелаЖивая;
            отДелаЦель = true;
        }
        this.делоМимо = цельДелаМимо;
        class_243 дорога = this.ногиСейчас(false);
        if (дорога != null && this.устал()) {
            дорога = new class_243(дорога.field_1352, this.who.method_23318(), дорога.field_1350);
        }
        if (цель == null && дорога != null) {
            цель = дорога;
            живая = false;
            отНог = true;
        }
        this.отШеи = отНог;
        class_243 отУказки = EyeWand.target(this.who.method_37908());
        if (цель == null && отУказки != null) {
            цель = отУказки;
            живая = EyeWand.alive();
        }
        if (цель == null && FacePanel.watchPlayer() && (рядом = this.who.method_37908().method_18460((class_1297)this.who, 32.0)) != null) {
            цель = рядом.method_33571();
            this.цельКто = рядом.method_5628();
            живая = true;
        }
        if (отУказки == null) {
            this.записаннаяЦель = null;
        }
        boolean передСобой = false;
        if (цель == null && !this.головаМоя && this.who.method_5805() && !this.who.method_6113()) {
            цель = this.устал() ? this.подНоги() : this.прямоПередСобой();
            живая = false;
            передСобой = true;
        }
        this.итогЦель = цель;
        this.итогЧей = цель == null ? "" : (передСобой ? (this.устал() ? "под ноги, устал" : "перед собой") : (this.вздрогнулСейчас ? "вздрогнул" : (работа != null && цель == работа ? "руки" : (отСлежки ? "слежка за злым" : (отДелаЦель ? "дело" : (дорога != null && цель == дорога ? "дорога" : (отУказки != null && цель == отУказки ? "указка" : (this.смотретьНаОбидчика > 0 || this.отпускаем > 0 ? "обидчик" : "игрок рядом"))))))));
        this.вестиМоргание(передСобой ? null : цель);
        this.вестиВыходки();
        Face wanted = FacePanel.face().withBlink((int)(FacePanel.blinkStamp() + (long)this.морганийОтВзгляда));
        wanted = this.выходкаДержит != null ? wanted.withTrick(this.выходкаКакая, this.выходкаНомер, this.выходкаДержит.floatValue()) : wanted.withTrick(this.выходкаКакая, this.выходкаНомер);
        boolean изЗаУдара = this.смотретьНаОбидчика > 0 || this.отпускаем > 0;
        boolean отДела = this.куданибудь() != null;
        boolean bl = голову = цель != null && (изЗаУдара || this.вздрогнулСейчас || отДела || отНог || отСлежки || передСобой || this.головаМоя && FacePanel.turnHead());
        if (голову) {
            this.вестиГолову(цель, wanted);
        } else if (цель != null) {
            float[] углы = this.углыОтГлаз(цель, this.who.method_36455(), wanted);
            this.последнийУгол = Math.max(Math.abs(углы[0]), Math.abs(углы[1]));
            this.ведёмГолову = false;
        }
        if (!голову && this.головаМоя) {
            this.ведёмГолову = false;
            this.косоТиков = 0;
            this.наклонЗаведён = false;
            this.who.method_36457(0.0f);
            this.who.field_6004 = 0.0f;
            this.who.method_5847(this.who.field_6283);
            this.who.field_6259 = this.who.field_6283;
        }
        if (цель != null) {
            wanted = wanted.looking(цель, живая);
            this.записать(цель, wanted);
        }
        float сонные = this.сонныеВеки();
        wanted = wanted.withUpperLidsPlus(сонные);
        if (this.глазаЗакрыты()) {
            wanted = wanted.withTrick(0, this.выходкаНомер).withUpperLids(100.0f);
        }
        if (!wanted.equals(this.face) || this.цельКто != this.отправленКто || сонные != this.отправленСонные) {
            class_2487 свёрток = wanted.save();
            свёрток.method_10569("кто", this.цельКто);
            свёрток.method_10548("сонные", сонные);
            this.отправленСонные = сонные;
            this.who.method_5841().method_12778(this.FACE, (Object)свёрток);
            this.отправленКто = this.цельКто;
            this.face = wanted;
        }
    }

    public void наБегу() {
        this.смотретьНаОбидчика = Math.min(this.смотретьНаОбидчика, 10);
        if (this.смотретьНаОбидчика == 0 && this.отпускаем > 4) {
            float прошло = 1.0f - (float)this.отпускаем / (float)this.отпускаемВсего;
            this.отпускаем = 4;
            this.отпускаемВсего = Math.max(this.отпускаем, Math.round((float)this.отпускаем / Math.max(0.01f, 1.0f - прошло)));
        }
    }

    private class_243 подНоги() {
        double поворот = Math.toRadians(this.who.field_6283);
        return new class_243(this.who.method_23317() - Math.sin(поворот) * 2.0, this.who.method_23318(), this.who.method_23321() + Math.cos(поворот) * 2.0);
    }

    private float сонныеВеки() {
        class_1308 class_13082 = this.who;
        if (!(class_13082 instanceof BoryaEntity)) {
            return 0.0f;
        }
        BoryaEntity боря = (BoryaEntity)class_13082;
        double сил = боря.meters().value("энергия");
        if (сил >= 5.0) {
            return 0.0f;
        }
        double доля = (5.0 - Math.max(сил, 1.0)) / 4.0;
        return Math.round(доля * 40.0);
    }

    public float сонные() {
        return this.отправленСонные < 0.0f ? 0.0f : this.отправленСонные;
    }

    public boolean глазаЗакрыты() {
        BoryaEntity боря;
        class_1308 class_13082;
        return this.who.method_6113() || (class_13082 = this.who) instanceof BoryaEntity && (Faint.лежит(боря = (BoryaEntity)class_13082) || боря.погиб());
    }

    private boolean устал() {
        BoryaEntity боря;
        class_1308 class_13082 = this.who;
        return class_13082 instanceof BoryaEntity && Tiredness.устал(боря = (BoryaEntity)class_13082);
    }

    private float пределНаклона() {
        float предел = FacePanel.pitchLimit();
        if (this.ногиСейчас(true) != null) {
            return Math.max(предел, 35.0f);
        }
        if (this.вздрогнулСейчас && this.вздрогнулРазгляд) {
            return Math.max(предел, 35.0f);
        }
        return this.устал() ? Math.max(предел, 18.0f) : предел;
    }

    private float пределВверх(class_243 цель, float предел) {
        if (this.отДелаКто instanceof class_1657) {
            return Math.max(предел, 65.0f);
        }
        if (this.вздрогнулСейчас && this.вздрогнулРазгляд) {
            return Math.max(предел, 65.0f);
        }
        if (цель.field_1351 > this.who.method_23320() && цель.method_1025(this.who.method_33571()) > 4096.0) {
            return Math.max(предел, 25.0f);
        }
        for (class_1657 ты : this.who.method_37908().method_18456()) {
            if (!(ты.method_33571().method_1025(цель) < 1.0)) continue;
            return Math.max(предел, 65.0f);
        }
        return предел;
    }

    private float пределВниз(class_243 цель, float предел) {
        for (class_1657 ты : this.who.method_37908().method_18456()) {
            if (!(ты.method_33571().method_1025(цель) < 1.0)) continue;
            return Math.max(предел, 65.0f);
        }
        return предел;
    }

    private class_243 прямоПередСобой() {
        double поворот = Math.toRadians(this.who.field_6283);
        return new class_243(this.who.method_23317() - Math.sin(поворот) * 16.0, this.who.method_23318() + 1.501, this.who.method_23321() + Math.cos(поворот) * 16.0);
    }

    private static float сглад(float x) {
        x = Math.max(0.0f, Math.min(1.0f, x));
        return x * x * (3.0f - 2.0f * x);
    }

    private class_243 кудаОбидчик() {
        if (this.обидчик != null) {
            if (this.обидчик.method_31481() || this.обидчик.method_37908() != this.who.method_37908()) {
                this.обидчик = null;
            } else {
                return this.обидчик.method_33571();
            }
        }
        return this.обидчикГде;
    }

    public void ударили(class_1282 откуда) {
        BoryaEntity боря;
        this.выходкаКакая = 5;
        ++this.выходкаНомер;
        this.выходкаИдётТиков = 0;
        this.выходкаДержит = null;
        this.выходкаОтДела = false;
        this.выходкаРеплики = false;
        this.завестиВыходки(FacePanel.trickEvery());
        this.обидчик = откуда.method_5529();
        this.обидчикГде = this.обидчик == null ? откуда.method_5510() : null;
        this.смотретьНаОбидчика = Math.max(1, Math.round(FacePanel.hurtLook() * 20.0f));
        class_1308 class_13082 = this.who;
        if (class_13082 instanceof BoryaEntity && (боря = (BoryaEntity)class_13082).бежитОтЗлого()) {
            this.смотретьНаОбидчика = Math.min(this.смотретьНаОбидчика, 10);
        }
        this.отпускаем = 0;
    }

    public void число(class_2940<?> ключ) {
        if (this.FACE.equals(ключ)) {
            this.разобратьЛицо();
        }
    }

    public void числа(List<class_2945.class_7834<?>> список) {
        for (class_2945.class_7834<?> ч : список) {
            if (ч.comp_1115() != this.FACE.comp_2327()) continue;
            this.разобратьЛицо();
            return;
        }
    }

    private void разобратьЛицо() {
        class_2487 свёрток = (class_2487)this.who.method_5841().method_12789(this.FACE);
        this.face = Face.load(свёрток);
        this.клиентКто = свёрток.method_10545("кто") ? свёрток.method_10550("кто") : -1;
        this.сонныеКлиент = свёрток.method_10583("сонные");
        if (this.blinkKnown == null) {
            this.blinkKnown = this.face.blink();
        } else if (this.blinkKnown.intValue() != this.face.blink()) {
            this.blinkKnown = this.face.blink();
            this.blinkStarted = System.nanoTime();
        }
        if (this.выходкаЗнал == null) {
            this.выходкаЗнал = this.face.trickId();
            if (this.face.trick() != 0) {
                this.выходкаНачалась = this.часы();
            }
        } else if (this.выходкаЗнал.intValue() != this.face.trickId()) {
            this.выходкаЗнал = this.face.trickId();
            this.выходкаНачалась = this.часы();
            this.хвостом(this.face.trick());
        } else if (this.face.trick() == 0 && this.выходкаКакаяЗнал != 0) {
            this.хвостом(0);
        }
        this.выходкаКакаяЗнал = this.face.trick();
    }

    private void хвостом(int новая) {
        boolean есть = false;
        for (int i = 0; i < 12; ++i) {
            this.хвост[i] = this.выходкаСейчас[i];
            есть |= this.хвост[i] != 0.0f;
        }
        this.хвостС = есть ? this.часы() : -1.0;
        this.хвостЗа = Trick.сменаЗа(новая);
    }

    private double часы() {
        double сейчас;
        long тик = this.who.method_37908().method_8510();
        long нано = System.nanoTime();
        if (тик != this.часыТик) {
            this.часыТик = тик;
            this.часыНано = нано;
        }
        double доля = Math.min(1.0, (double)(нано - this.часыНано) / 5.0E7);
        this.часыБыло = сейчас = Math.max(this.часыБыло, ((double)тик + доля) / 20.0);
        return сейчас;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void вестиГолову(class_243 цель, Face лицо) {
        float угол;
        if (!this.наклонЗаведён) {
            this.наклонСейчас = this.who.method_36455();
            this.наклонЗаведён = true;
        }
        float[] углы = this.углыОтГлаз(цель, this.наклонСейчас, лицо);
        float предел = this.пределНаклона();
        float вверх = this.пределВверх(цель, предел);
        float вниз = this.пределВниз(цель, предел);
        float цельНаклона = class_3532.method_15363((float)(this.наклонСейчас - углы[1]), (float)(-вверх), (float)вниз);
        float остатокНаклона = this.наклонСейчас - цельНаклона;
        this.последнийУгол = угол = Math.max(Math.abs(углы[0]), Math.abs(остатокНаклона));
        boolean головой = this.вздрогнулСейчас && this.вздрогнулГоловой;
        boolean чутьЧуть = this.отДелаГлазами && !this.делоМимо && !this.срочно && !головой;
        float лишнееВбок = 0.0f;
        float лишнееВвысь = 0.0f;
        if (чутьЧуть) {
            float хватает = Math.max(0.0f, Math.min(FacePanel.squint(), лицо.pupilReach()) - 5.0f);
            лишнееВбок = Math.max(0.0f, Math.abs(углы[0]) - хватает) * Math.signum(углы[0]);
            float надоВвысь = Math.max(0.0f, Math.abs(углы[1]) - хватает) * Math.signum(углы[1]);
            float можноНаклон = class_3532.method_15363((float)(this.наклонСейчас - надоВвысь), (float)(-вверх), (float)вниз);
            лишнееВвысь = this.наклонСейчас - можноНаклон;
            цельНаклона = можноНаклон;
            if (Math.max(Math.abs(лишнееВбок), Math.abs(лишнееВвысь)) > 3.0f) {
                ++this.косоТиков;
                if (this.косоТиков >= Eyes.тиковГлазам(угол, лицо)) {
                    this.ведёмГолову = true;
                }
            } else {
                this.косоТиков = 0;
                this.ведёмГолову = false;
            }
        }
        if (!чутьЧуть) {
            if (угол > Math.min(FacePanel.squint(), лицо.pupilReach())) {
                ++this.косоТиков;
                if (this.срочно || this.косоТиков >= Eyes.тиковГлазам(угол, лицо)) {
                    this.ведёмГолову = true;
                }
            } else if (угол > 3.0f) {
                ++this.косоТиков;
                if (this.срочно || this.косоТиков >= (головой ? 3 : Math.round(FacePanel.patience() * 20.0f))) {
                    this.ведёмГолову = true;
                }
            } else {
                this.косоТиков = 0;
            }
        }
        if (!чутьЧуть && this.ведёмГолову && угол <= 3.0f) {
            this.ведёмГолову = false;
            this.косоТиков = 0;
        }
        class_243 куда = !this.ведёмГолову ? this.кудаСмотрит() : (чутьЧуть ? this.вбокНа(лишнееВбок) : цель);
        this.считатьСкорость(чутьЧуть ? лишнееВбок : углы[0], чутьЧуть ? лишнееВвысь : остатокНаклона);
        this.неРезчеРазгона(куда, this.ведёмГолову ? цельНаклона : this.наклонСейчас);
        this.ставитГолову = true;
        try {
            Gaze.at(this.who, куда);
        }
        finally {
            this.ставитГолову = false;
        }
        this.наклонСейчас = this.устал() && !this.who.method_6113() ? Eyes.кЦелиУгол(this.наклонСейчас, Math.max(this.ведёмГолову ? цельНаклона : this.наклонСейчас, 12.0f), Math.max(this.скоростьНаклона, 2.0f)) : Eyes.кЦелиУгол(this.наклонСейчас, this.ведёмГолову ? цельНаклона : this.наклонСейчас, this.скоростьНаклона);
        this.who.method_36457(this.наклонСейчас);
    }

    private float[] углыОтГлаз(class_243 цель, float наклон, Face лицо) {
        class_243 стержень = new class_243(this.who.method_23317(), this.who.method_23318() + 1.501, this.who.method_23321());
        float[] углы = Aim.pupil(стержень.field_1352, стержень.field_1351, стержень.field_1350, цель.field_1352, цель.field_1351, цель.field_1350, this.who.method_5791(), наклон, 1.0f);
        if (!this.отШеи) {
            углы[1] = углы[1] - Aim.ниже(цель.method_1022(стержень), лицо.eyeSideY(true));
        }
        return углы;
    }

    public void неМоргать(int тиков) {
        this.неМоргатьТиков = Math.max(0, тиков);
        this.двойноеЧерез = 0;
    }

    public void моргнутьСейчас() {
        this.неМоргатьТиков = 0;
        this.моргнуть(false, "по реплике");
    }

    private void вестиМоргание(class_243 цель) {
        if (this.отдыхает > 0) {
            --this.отдыхает;
        }
        if (this.отВзглядаЖдать > 0) {
            --this.отВзглядаЖдать;
        }
        boolean резко = this.резкийПеревод(цель);
        if (this.неМоргатьТиков > 0) {
            --this.неМоргатьТиков;
            return;
        }
        if (this.двойноеЧерез > 0) {
            --this.двойноеЧерез;
            if (this.двойноеЧерез == 0) {
                this.моргнуть(false, "сдвоенное");
            }
            return;
        }
        if (резко && this.отВзглядаЖдать <= 0) {
            this.моргнуть(false, "перевод взгляда");
            return;
        }
        float среднее = FacePanel.blinkEvery();
        if (среднее <= 0.0f) {
            this.доСледующего = -1;
            return;
        }
        if (this.доСледующего < 0) {
            this.завестиЧасы();
            return;
        }
        if (this.доСледующего > 0) {
            --this.доСледующего;
            return;
        }
        this.моргнуть(true, "по времени");
    }

    private void моргнуть(boolean сдвоенное, String отчего) {
        ++this.морганийОтВзгляда;
        this.отдыхает = 5;
        this.отВзглядаЖдать = 20;
        this.завестиЧасы();
        if (сдвоенное && this.who.method_59922().method_43057() * 100.0f < FacePanel.doubleBlink()) {
            this.двойноеЧерез = 5;
        }
    }

    private void завестиЧасы() {
        this.доСледующего = Blink.gap(this.who.method_59922().method_43058(), FacePanel.blinkEvery(), 20);
    }

    private boolean резкийПеревод(class_243 цель) {
        if (цель == null) {
            this.прошлоеНаправление = null;
            return false;
        }
        class_243 теперь = цель.method_1023(this.who.method_23317(), this.who.method_23318() + 1.501, this.who.method_23321());
        class_243 было = this.прошлоеНаправление;
        this.прошлоеНаправление = теперь;
        if (было == null || this.отдыхает > 0 || FacePanel.blinkOnTurn() <= 0.0f) {
            return false;
        }
        float поворот = Aim.between(было.field_1352, было.field_1351, было.field_1350, теперь.field_1352, теперь.field_1351, теперь.field_1350);
        return поворот >= FacePanel.blinkOnTurn();
    }

    private class_243 кудаСмотрит() {
        double поворот = Math.toRadians(this.who.method_5791());
        double наклон = Math.toRadians(this.наклонСейчас);
        double вдаль = Math.cos(наклон);
        return new class_243(this.who.method_23317() - Math.sin(поворот) * вдаль * 16.0, this.who.method_23318() + 1.501 - Math.sin(наклон) * 16.0, this.who.method_23321() + Math.cos(поворот) * вдаль * 16.0);
    }

    private class_243 вбокНа(float лишнее) {
        double поворот = Math.toRadians(this.who.method_5791() - лишнее);
        return new class_243(this.who.method_23317() - Math.sin(поворот) * 16.0, this.who.method_23318() + 1.501, this.who.method_23321() + Math.cos(поворот) * 16.0);
    }

    private void записать(class_243 цель, Face лицо) {
    }

    private static String округлить(double з) {
        return String.format(Locale.ROOT, "%.1f", з);
    }

    private void считатьСкорость(float вбок, float наклон) {
        float торможение;
        if (!this.ведёмГолову) {
            this.тиковВедём = 0;
            this.торможениеСейчас = 1.0f;
            this.скоростьВбок = FacePanel.headSpeed();
            this.скоростьНаклона = FacePanel.headSpeed();
            return;
        }
        ++this.тиковВедём;
        float дальше = Math.max(Math.abs(вбок), Math.abs(наклон));
        float разгон = this.срочно ? 1.0f : Math.min(1.0f, (float)this.тиковВедём / 5.0f);
        float хвост = Math.max(20.0f, FacePanel.headSpeed() * 2.5f);
        this.торможениеСейчас = торможение = Math.min(1.0f, дальше / хвост);
        float общая = FacePanel.headSpeed() * разгон * торможение;
        if (дальше < 0.001f) {
            this.скоростьВбок = общая;
            this.скоростьНаклона = общая;
            return;
        }
        this.скоростьВбок = Math.max(1.0f, общая * Math.abs(вбок) / дальше);
        this.скоростьНаклона = Math.max(1.0f, общая * Math.abs(наклон) / дальше);
    }

    private void неРезчеРазгона(class_243 куда, float наклонЦель) {
        double dz;
        float поворот = this.who.method_5791();
        boolean подряд = this.былТик == this.who.field_6012 - 1;
        float шёлВбок = подряд ? class_3532.method_15393((float)(поворот - this.былПоворот)) : 0.0f;
        float шёлНаклоном = подряд ? this.наклонСейчас - this.былНаклон : 0.0f;
        this.былПоворот = поворот;
        this.былНаклон = this.наклонСейчас;
        this.былТик = this.who.field_6012;
        if (this.срочно || Math.hypot(this.who.method_23317() - this.who.field_6014, this.who.method_23321() - this.who.field_5969) > 0.05) {
            return;
        }
        float прибавка = FacePanel.headSpeed() / 5.0f * Math.max(0.2f, this.торможениеСейчас);
        double dx = куда.field_1352 - this.who.method_23317();
        float надоВбок = dx * dx + (dz = куда.field_1350 - this.who.method_23321()) * dz < 1.0E-6 ? 0.0f : class_3532.method_15393((float)((float)(class_3532.method_15349((double)dz, (double)dx) * 57.29577951308232) - 90.0f - поворот));
        float надоНаклоном = наклонЦель - this.наклонСейчас;
        this.скоростьВбок = Math.min(this.скоростьВбок, Math.max(1.0f, Math.signum(надоВбок) * шёлВбок + прибавка));
        this.скоростьНаклона = Math.min(this.скоростьНаклона, Math.max(1.0f, Math.signum(надоНаклоном) * шёлНаклоном + прибавка));
    }

    public int getHeadRotSpeed() {
        return Math.max(1, Math.round(this.скоростьВбок));
    }

    public boolean ставитГолову() {
        return this.ставитГолову;
    }

    private static float кЦелиУгол(float откуда, float куда, float шаг) {
        float разница = class_3532.method_15393((float)(куда - откуда));
        if (Math.abs(разница) <= шаг) {
            return куда;
        }
        return откуда + Math.copySign(шаг, разница);
    }

    private static int тиковГлазам(float угол, Face лицо) {
        float ехать = Math.min(Math.abs(угол), лицо.pupilReach());
        float секунд = ехать / Math.max(лицо.eyeSpeed(), 1.0f);
        return Math.max(2, Math.round(секунд * 20.0f) + 2);
    }

    public int getMaxHeadYRot() {
        return Math.max(1, Math.round(FacePanel.headLimit()));
    }

    public void вестиЗрачки(float лх, float лу, float пх, float пу, float скорость, float размах) {
        if (this.кукла != null) {
            return;
        }
        long сейчас = System.nanoTime();
        if (!this.зрачкиЗаведены || скорость <= 0.0f) {
            this.зрачкиЗаведены = true;
            this.зрачкиКогда = сейчас;
            this.зЛХ = лх;
            this.зЛУ = лу;
            this.зПХ = пх;
            this.зПУ = пу;
            return;
        }
        float прошло = (float)(сейчас - this.зрачкиКогда) / 1.0E9f;
        this.зрачкиКогда = сейчас;
        if (прошло <= 0.0f || прошло > 0.5f) {
            this.зЛХ = лх;
            this.зЛУ = лу;
            this.зПХ = пх;
            this.зПУ = пу;
            return;
        }
        float шаг = скорость * Math.max(размах, 1.0E-4f) * прошло;
        this.зЛХ = Eyes.кЦели(this.зЛХ, лх, шаг);
        this.зЛУ = Eyes.кЦели(this.зЛУ, лу, шаг);
        this.зПХ = Eyes.кЦели(this.зПХ, пх, шаг);
        this.зПУ = Eyes.кЦели(this.зПУ, пу, шаг);
        this.отметитьПриезд(this.зЛХ == лх && this.зЛУ == лу && this.зПХ == пх && this.зПУ == пу, сейчас);
    }

    private void отметитьПриезд(boolean доехали, long сейчас) {
        if (доехали && !this.зрачкиДоехали) {
            this.приехалиКогда = сейчас;
        }
        this.зрачкиДоехали = доехали;
    }

    private static float кЦели(float откуда, float куда, float шаг) {
        float разница = куда - откуда;
        if (Math.abs(разница) <= шаг) {
            return куда;
        }
        return откуда + Math.copySign(шаг, разница);
    }

    public void вестиРазмер(float ширина, float высота, float за) {
        if (this.кукла != null) {
            return;
        }
        long сейчас = System.nanoTime();
        if (!this.размерЗаведён || за <= 0.0f) {
            this.размерЗаведён = true;
            this.размерКогда = сейчас;
            this.ширинаСейчас = ширина;
            this.высотаСейчас = высота;
            return;
        }
        float прошло = (float)(сейчас - this.размерКогда) / 1.0E9f;
        this.размерКогда = сейчас;
        if (прошло <= 0.0f || прошло > 0.5f) {
            this.ширинаСейчас = ширина;
            this.высотаСейчас = высота;
            return;
        }
        float доля = Math.min(1.0f, прошло / за);
        this.ширинаСейчас += (ширина - this.ширинаСейчас) * доля;
        this.высотаСейчас += (высота - this.высотаСейчас) * доля;
    }

    public void вестиВеки(Face лицо, float за) {
        if (this.кукла != null) {
            return;
        }
        float[] надо = new float[]{лицо.leftUp(), лицо.leftUpTilt(), лицо.leftDown(), лицо.leftDownTilt(), лицо.rightUp(), лицо.rightUpTilt(), лицо.rightDown(), лицо.rightDownTilt()};
        long сейчас = System.nanoTime();
        if (this.векиСейчас == null || за <= 0.0f) {
            this.векиСейчас = надо;
            this.векиКогда = сейчас;
            return;
        }
        float прошло = (float)(сейчас - this.векиКогда) / 1.0E9f;
        this.векиКогда = сейчас;
        if (прошло <= 0.0f || прошло > 0.5f) {
            this.векиСейчас = надо;
            return;
        }
        float доля = Math.min(1.0f, прошло / за);
        this.векиЕдут = false;
        for (int i = 0; i < надо.length; ++i) {
            if (Math.abs(надо[i] - this.векиСейчас[i]) > 0.01f) {
                this.векиЕдут = true;
            }
            int n = i;
            this.векиСейчас[n] = this.векиСейчас[n] + (надо[i] - this.векиСейчас[i]) * доля;
        }
    }

    public float векоВерх(boolean левый) {
        if (this.кукла != null) {
            return this.кукла.верх;
        }
        return this.векиСейчас[левый ? 0 : 4];
    }

    public float наклонВерх(boolean левый) {
        if (this.кукла != null) {
            return 0.0f;
        }
        return this.векиСейчас[левый ? 1 : 5];
    }

    public float векоНиз(boolean левый) {
        if (this.кукла != null) {
            return this.кукла.низ;
        }
        return this.векиСейчас[левый ? 2 : 6];
    }

    public float наклонНиз(boolean левый) {
        if (this.кукла != null) {
            return 0.0f;
        }
        return this.векиСейчас[левый ? 3 : 7];
    }

    public float ширинаЗрачка() {
        if (this.кукла != null) {
            return this.кукла.ширина;
        }
        return this.ширинаСейчас;
    }

    public float высотаЗрачка() {
        if (this.кукла != null) {
            return this.кукла.высота;
        }
        return this.высотаСейчас;
    }

    public void вестиПлавание(Face лицо) {
        boolean можно;
        if (this.кукла != null) {
            this.плавВбок = 0.0f;
            this.плавВвысь = 0.0f;
            return;
        }
        long сейчас = System.nanoTime();
        if (this.плаваниеКогда == 0L) {
            this.плаваниеКогда = сейчас;
            return;
        }
        float прошло = (float)(сейчас - this.плаваниеКогда) / 1.0E9f;
        this.плаваниеКогда = сейчас;
        if (прошло <= 0.0f || прошло > 0.5f) {
            прошло = 0.0f;
        }
        float размах = лицо.sway() * (лицо.alive() ? лицо.swayAlive() / 100.0f : 1.0f);
        boolean bl = можно = лицо.aiming() && размах > 0.0f && !this.векиЕдут && this.зрачкиДоехали && !this.выходкаИдёт() && (float)(сейчас - this.приехалиКогда) / 1.0E9f >= лицо.swayPause();
        if (!можно) {
            this.плавЦельВбок = 0.0f;
            this.плавЦельВвысь = 0.0f;
            this.ждётДо = 0L;
        } else if (лицо.swaySmooth()) {
            double т = (double)сейчас / 1.0E9 / Math.max((double)лицо.swayWait(), 0.01);
            this.плавЦельВбок = (float)(Math.cos(т * 2.0 * Math.PI) * (double)размах);
            this.плавЦельВвысь = (float)(Math.sin(т * 2.0 * Math.PI) * (double)размах * 0.5);
        } else {
            boolean доехал;
            boolean bl2 = доехал = Math.abs(this.плавВбок - this.плавЦельВбок) < 0.01f && Math.abs(this.плавВвысь - this.плавЦельВвысь) < 0.01f;
            if (доехал) {
                if (this.ждётДо == 0L) {
                    int пол = Math.max(1, Math.round(лицо.swayWait() * 20.0f * 0.25f));
                    int тиков = Blink.gap(this.who.method_59922().method_43058(), лицо.swayWait(), пол);
                    this.ждётДо = сейчас + (long)((double)тиков / 20.0 * 1.0E9);
                }
                if (сейчас >= this.ждётДо) {
                    double угол = this.who.method_59922().method_43058() * 2.0 * Math.PI;
                    double даль = Math.sqrt(this.who.method_59922().method_43058()) * (double)размах;
                    this.плавЦельВбок = (float)(Math.cos(угол) * даль);
                    this.плавЦельВвысь = (float)(Math.sin(угол) * даль * 0.6);
                    this.ждётДо = 0L;
                }
            }
        }
        float шаг = лицо.swaySpeed() * прошло;
        this.плавВбок = Eyes.кЦели(this.плавВбок, this.плавЦельВбок, шаг);
        this.плавВвысь = Eyes.кЦели(this.плавВвысь, this.плавЦельВвысь, шаг);
    }

    private void вестиВыходки() {
        float среднее;
        this.отложенное();
        if (this.выходкаКакая != 0) {
            float держит;
            ++this.выходкаИдётТиков;
            Face лицо = FacePanel.face();
            float прошло = (float)this.выходкаИдётТиков / 20.0f;
            float f = держит = this.выходкаДержит != null ? this.выходкаДержит.floatValue() : лицо.trickHold();
            if (прошло >= Trick.длится(this.выходкаКакая, держит, лицо.hurtBack())) {
                this.выходкаКакая = 0;
                this.выходкаДержит = null;
                this.выходкаРеплики = false;
            }
        }
        if ((среднее = FacePanel.trickEvery()) <= 0.0f) {
            this.доВыходки = -1;
            return;
        }
        if (this.доВыходки < 0) {
            this.завестиВыходки(среднее);
            return;
        }
        if (this.доВыходки > 0) {
            --this.доВыходки;
            return;
        }
        if (this.выходкаОтДела && this.выходкаКакая != 0) {
            this.завестиВыходки(среднее);
            return;
        }
        if (this.состояние || this.злится || this.испугИграет()) {
            this.завестиВыходки(среднее);
            return;
        }
        int какая = Trick.выбрать(this.who.method_59922().method_43058(), FacePanel.trickWeights());
        if (какая != 0) {
            this.выходкаКакая = this.who.method_59922().method_43056() ? какая : -какая;
            ++this.выходкаНомер;
            this.выходкаИдётТиков = 0;
            this.выходкаДержит = null;
            this.выходкаОтДела = false;
        }
        this.завестиВыходки(среднее);
    }

    private void завестиВыходки(float среднее) {
        this.доВыходки = Blink.gap(this.who.method_59922().method_43058(), среднее, Math.max(1, Math.round(среднее * 20.0f * 0.25f)));
    }

    public void вестиВыходку(Face лицо) {
        Arrays.fill(this.выходкаСейчас, 0.0f);
        if (this.кукла != null) {
            return;
        }
        this.выходкаНовая(лицо);
        if (this.хвостС >= 0.0) {
            float доля = (float)((this.часы() - this.хвостС) / (double)Math.max(0.01f, this.хвостЗа));
            if (доля >= 1.0f) {
                this.хвостС = -1.0;
            } else {
                float остаток = 1.0f - Eyes.сглад(доля);
                for (int i = 0; i < 12; ++i) {
                    int n = i;
                    this.выходкаСейчас[n] = this.выходкаСейчас[n] + this.хвост[i] * остаток;
                }
            }
        }
    }

    private void выходкаНовая(Face лицо) {
        float f;
        if (this.выходкаНачалась < 0.0 || лицо.trick() == 0 || this.векиСейчас == null) {
            return;
        }
        float прошло = (float)(this.часы() - this.выходкаНачалась);
        class_1308 class_13082 = this.who;
        if (class_13082 instanceof BoryaEntity) {
            BoryaEntity боря = (BoryaEntity)class_13082;
            f = боря.охотаСила();
        } else {
            f = 0.0f;
        }
        float сила = f;
        float[] шаг = Trick.шаг(лицо.trick(), прошло, лицо.trickHold(), this.векиСейчас, лицо.hurtBack(), this.сонныеКлиент, сила);
        if (шаг == null) {
            return;
        }
        System.arraycopy(шаг, 0, this.выходкаСейчас, 0, Math.min(шаг.length, this.выходкаСейчас.length));
    }

    public boolean выходкаИдёт() {
        for (float ч : this.выходкаСейчас) {
            if (ч == 0.0f) continue;
            return true;
        }
        return false;
    }

    public float выходкаВбок() {
        return this.выходкаСейчас[0];
    }

    public float выходкаВвысь() {
        return this.выходкаСейчас[1];
    }

    public float выходкаВерх(boolean левый) {
        return this.выходкаСейчас[левый ? 2 : 6];
    }

    public float выходкаНиз(boolean левый) {
        return this.выходкаСейчас[левый ? 3 : 7];
    }

    public float выходкаНаклонВерх(boolean левый) {
        return this.выходкаСейчас[левый ? 8 : 10];
    }

    public float выходкаНаклонНиз(boolean левый) {
        return this.выходкаСейчас[левый ? 9 : 11];
    }

    public float выходкаЩель() {
        return this.выходкаСейчас[4];
    }

    public float выходкаШире() {
        return this.выходкаСейчас[5];
    }

    public void выходка(int какая) {
        this.выходка(какая, -1.0f);
    }

    public void выходка(int какая, float держит) {
        if (this.who.method_37908().field_9236) {
            return;
        }
        this.откудаЛица = Откуда.где();
        if (Math.abs(какая) != 5 && (this.испугИграет() || this.выходкаРеплики && this.выходкаКакая != 0)) {
            this.отложить(какая, держит, false);
            return;
        }
        this.начать(какая, держит);
    }

    private void начать(int какая, float держит) {
        this.выходкаРеплики = false;
        this.выходкаДержит = держит < 0.0f ? null : Float.valueOf(держит);
        this.выходкаКакая = какая;
        ++this.выходкаНомер;
        this.выходкаИдётТиков = 0;
        this.выходкаОтДела = true;
        this.завестиВыходки(Math.max(1.0f, FacePanel.trickEvery()));
    }

    public void лицоРеплики(int какая, float держит) {
        if (this.who.method_37908().field_9236) {
            return;
        }
        if (Math.abs(какая) != 5 && this.испугИграет()) {
            this.отложить(какая, держит, true);
            return;
        }
        this.начать(какая, держит);
        this.выходкаРеплики = true;
    }

    private void отложить(int какая, float держит, boolean реплики) {
        this.ждётКакая = какая;
        this.ждётДержит = держит;
        this.ждётРеплики = реплики;
        this.ждётС = this.who.method_37908().method_8510();
    }

    private void отложенное() {
        if (this.ждётКакая == 0 || this.испугИграет() || !this.ждётРеплики && this.выходкаРеплики && this.выходкаКакая != 0) {
            return;
        }
        int какая = this.ждётКакая;
        float держит = this.ждётДержит;
        boolean реплики = this.ждётРеплики;
        float прошло = (float)(this.who.method_37908().method_8510() - this.ждётС) / 20.0f;
        this.ждётКакая = 0;
        if (держит < 0.0f) {
            this.начать(какая, держит);
        } else if (держит - прошло > 0.25f) {
            this.начать(какая, держит - прошло);
        } else {
            return;
        }
        this.выходкаРеплики = реплики;
    }

    public void состояние(boolean держится) {
        this.состояние = держится;
    }

    public boolean состояние() {
        return this.состояние;
    }

    public void злиться(float осталось, boolean важное) {
        boolean возвращается;
        if (this.who.method_37908().field_9236) {
            return;
        }
        boolean bl = this.злится = осталось > 0.0f;
        if (!this.злится || this.испугИграет() || this.ждётКакая != 0) {
            return;
        }
        float держит = this.выходкаДержит != null ? this.выходкаДержит.floatValue() : FacePanel.face().trickHold();
        boolean bl2 = возвращается = this.выходкаКакая != 0 && Trick.возвращается(this.выходкаКакая, (float)this.выходкаИдётТиков / 20.0f, держит);
        if (this.выходкаКакая == 11 && !возвращается) {
            this.продлить(11, осталось);
            if (!важное) {
                this.выходкаРеплики = false;
            }
            return;
        }
        if (важное && this.выходкаКакая != 0 && !возвращается) {
            return;
        }
        this.начать(11, осталось);
    }

    public boolean злится() {
        return this.злится;
    }

    public void бой(int какая) {
        boolean возвращается;
        if (this.who.method_37908().field_9236) {
            return;
        }
        long сейчас = this.who.method_37908().method_8510();
        this.бойЛицо = какая;
        this.бойДо = сейчас + 2L;
        if (this.испугИграет() || this.ждётКакая != 0) {
            return;
        }
        float держит = this.выходкаДержит != null ? this.выходкаДержит.floatValue() : FacePanel.face().trickHold();
        boolean bl = возвращается = this.выходкаКакая != 0 && Trick.возвращается(this.выходкаКакая, (float)this.выходкаИдётТиков / 20.0f, держит);
        if (this.выходкаКакая == какая && !возвращается) {
            if (сейчас % 10L == 0L) {
                this.продлить(какая, 1.0f);
            }
            this.выходкаРеплики = false;
            return;
        }
        if (сейчас < this.обязательноеДо && this.выходкаКакая != 0 && !возвращается) {
            return;
        }
        if (какая == 16 && this.выходкаРеплики && this.выходкаКакая != 0 && !возвращается) {
            return;
        }
        this.начать(какая, 1.0f);
    }

    public boolean охотится() {
        return this.бойЛицо == 17 && this.who.method_37908().method_8510() <= this.бойДо;
    }

    public boolean бойЛицо() {
        return this.бойЛицо != 0 && this.who.method_37908().method_8510() <= this.бойДо;
    }

    public void обязательное(float секунд) {
        this.обязательноеДо = this.who.method_37908().method_8510() + (long)Math.round(секунд * 20.0f);
    }

    public void мимоходом(int какая, float держит) {
        if (this.состояние || this.злится || this.бойЛицо() || this.выходкаРеплики && this.выходкаКакая != 0 || this.испугИграет()) {
            return;
        }
        this.выходка(какая, держит);
    }

    public void погасить(int какая) {
        if (!this.who.method_37908().field_9236 && this.ждётКакая == какая) {
            this.ждётКакая = 0;
        }
        if (this.who.method_37908().field_9236 || this.выходкаКакая != какая) {
            return;
        }
        float было = this.выходкаДержит != null ? this.выходкаДержит.floatValue() : FacePanel.face().trickHold();
        this.выходкаДержит = Float.valueOf(Math.min(было, Trick.держатьДо(какая, (float)this.выходкаИдётТиков / 20.0f)));
    }

    public void продлить(int какая, float ещё) {
        if (this.who.method_37908().field_9236 || this.выходкаКакая != какая) {
            return;
        }
        float было = this.выходкаДержит != null ? this.выходкаДержит.floatValue() : FacePanel.face().trickHold();
        this.выходкаДержит = Float.valueOf(Math.max(было, Trick.держатьЕщё(какая, (float)this.выходкаИдётТиков / 20.0f, ещё)));
    }

    public void продлитьРеплики(int какая, float ещё) {
        if (this.who.method_37908().field_9236 || this.выходкаКакая != какая) {
            return;
        }
        this.продлить(какая, ещё);
        this.выходкаРеплики = true;
    }

    public boolean испугИграет() {
        if (Math.abs(this.выходкаКакая) != 5) {
            return false;
        }
        float держит = this.выходкаДержит != null ? this.выходкаДержит.floatValue() : FacePanel.face().trickHold();
        return (float)this.выходкаИдётТиков / 20.0f < Trick.испугИграет(держит);
    }

    public int выходкаСейчас() {
        return this.выходкаКакая;
    }

    public float плаваниеВбок() {
        return this.плавВбок;
    }

    public float плаваниеВвысь() {
        return this.плавВвысь;
    }

    public float зрачокХ(boolean левый) {
        if (this.кукла != null) {
            return this.кукла.зрачок[левый ? 0 : 1][0];
        }
        return левый ? this.зЛХ : this.зПХ;
    }

    public float зрачокУ(boolean левый) {
        if (this.кукла != null) {
            return this.кукла.зрачок[левый ? 0 : 1][1];
        }
        return левый ? this.зЛУ : this.зПУ;
    }

    public Face face() {
        if (this.кукла != null) {
            return Face.CALM;
        }
        return this.face;
    }

    public float blinkAmount() {
        if (this.кукла != null) {
            return this.кукла.моргание;
        }
        if (this.blinkStarted == 0L) {
            return 0.0f;
        }
        long passed = (System.nanoTime() - this.blinkStarted) / 1000000L;
        if (passed < 0L || passed >= 233L) {
            return 0.0f;
        }
        double done = (double)passed / 233.0;
        return (float)Math.sin(done * Math.PI) * 96.0f;
    }

    public static final class Кукла {
        public final float[][] зрачок = new float[2][2];
        public float верх = Face.CALM.leftUp();
        public float низ = Face.CALM.leftDown();
        public float ширина = Face.CALM.pupilW();
        public float высота = Face.CALM.pupilH();
        public float моргание;
    }
}

