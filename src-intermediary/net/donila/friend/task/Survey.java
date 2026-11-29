/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.task;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.donila.friend.McFriend;
import net.donila.friend.entity.BoryaEntity;
import net.donila.friend.meter.Tiredness;
import net.donila.friend.task.Gaze;
import net.donila.friend.task.Sights;
import net.minecraft.class_1297;
import net.minecraft.class_1308;
import net.minecraft.class_2338;
import net.minecraft.class_2374;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import net.minecraft.class_3532;

final class Survey {
    static final int РАДИУС = 12;
    static final int ВЫСОТА = 6;
    static final int ПЕРЕСМОТР = 40;
    static final int НЕ_ЧАЩЕ = 600;
    static final int ПАУЗА_ОТ = 4;
    static final int ПАУЗА_ДО = 10;
    static final int ПОД_НОГИ_ОТ = 25;
    static final int ПОД_НОГИ_ДО = 50;
    static final int ПРИМЕТНОЕ_ОТ = 25;
    static final int ПРИМЕТНОЕ_ДО = 70;
    static final int ВДАЛЬ_ОТ = 50;
    static final int ВДАЛЬ_ДО = 100;
    static final int ПЛЕЧО_ОТ = 20;
    static final int ПЛЕЧО_ДО = 35;
    static final float ДОЛГИЙ = 0.08f;
    static final int СКАН_ТОЧЕК_ОТ = 3;
    static final int СКАН_ТОЧЕК_ДО = 5;
    static final int СКАН_ОТ = 8;
    static final int СКАН_ДО = 14;
    static final float СКАН_ШАГ_ОТ = 6.0f;
    static final float СКАН_ШАГ_ДО = 9.0f;
    static final float СКАН = 0.35f;
    static final float ЩУРИТСЯ = 0.3f;
    static final double ОТКРЫТО = 12.0;
    static final double ДАЛЬ = 32.0;
    static final double ПОД_НОГИ_БЛИЖЕ = 2.0;
    static final double ПОД_НОГИ_ДАЛЬШЕ = 4.0;
    static final float ГЛАЗАМИ = 20.0f;
    static final float ШИРЕ = 55.0f;
    static final float РЯДОМ_ДОЛЯ = 0.8f;
    static final int ДЕРЖИТ_ОТ = 40;
    static final int ДЕРЖИТ_ДО = 100;
    static final float ВБОК_ОТ = 20.0f;
    static final float ВБОК_ДО = 60.0f;
    static final float ИНОЕ = 15.0f;
    static final float НАКЛОН_ОТ = 5.0f;
    static final float НАКЛОН_ДО = 20.0f;
    static final float ВЫШЕ = 0.3f;
    static final float НИЖЕ = 0.3f;
    static final int ПОВОРОТ_ОТ = 20;
    static final int ПОВОРОТ_ДО = 35;
    static final double СТЕНА = 2.0;
    static final int СТОРОН = 16;
    static final float ДОГНАЛО = 10.0f;
    static final int ОТ_СТЕНЫ_ДО = 60;
    static final int ОГЛЯНУТЬСЯ_ОТ = 400;
    static final int ОГЛЯНУТЬСЯ_ДО = 800;
    static final int ВЕС_ПРИМЕТНОГО = 5;
    static final int ВЕС_ВДАЛЬ = 3;
    static final int ВЕС_ПОД_НОГИ = 2;
    static final int ПРИМЕРИТЬ = 6;
    static final int ДАВНО = 900;
    static final double НОВОЕ_ВЕЩИ = 2.0;
    static final double НОВОЕ_ВИДА = 1.5;
    private class_243 точка;
    private int left;
    private String что = "";
    private boolean щурится;
    private final List<class_243> скан = new ArrayList<class_243>();
    private int пауза;
    private int оглянуться;
    private final Map<Long, Integer> видел = new HashMap<Long, Integer>();
    private final Map<Sights.Примета, Integer> видПоследний = new HashMap<Sights.Примета, Integer>();
    private float держитВбок;
    private float держитНаклон;
    private int держитДо;
    private boolean оглядывается;
    private boolean начал;
    private boolean отворачивается;
    private int отворачиваетсяС;
    private List<Sights.Приметное> приметы = List.of();
    private int искатьСнова;
    private class_2338 искалГде;

    Survey() {
    }

    void tick(BoryaEntity who) {
        if (this.точка != null && who.eyes().точка() != this.точка) {
            this.забыть(who);
        }
        if (!this.начал) {
            this.начал = true;
            this.держитДо = 0;
        }
        if (this.отворачивается) {
            if (!this.отвернулся(who)) {
                return;
            }
            this.отворачивается = false;
            this.держитДо = who.field_6012 + this.between(who, 40, 100);
            this.досмотрел(who);
            this.пауза = this.between(who, 4, 10);
        }
        who.осматриваться();
        if (who.field_6012 >= this.держитДо && !this.оглядывается) {
            if (this.отСтены(who)) {
                return;
            }
            if (!Tiredness.устал(who)) {
                this.новаяСторона(who);
                return;
            }
            this.держитДо = who.field_6012 + this.between(who, 40, 100);
        }
        if (this.пауза > 0) {
            --this.пауза;
            return;
        }
        if (this.точка != null && this.left > 0) {
            if (--this.left > 0) {
                return;
            }
            if (!this.скан.isEmpty()) {
                this.туда(who, this.скан.remove(0), this.between(who, 8, 14), this.что, true);
                return;
            }
            this.досмотрел(who);
            this.пауза = this.between(who, 4, 10);
            return;
        }
        this.выбрать(who);
    }

    void сброс(BoryaEntity who) {
        if (this.точка != null) {
            this.кончить(who);
        }
        this.пауза = 0;
        this.начал = false;
        this.отворачивается = false;
        this.оглядывается = false;
    }

    String что() {
        return this.точка == null || this.left <= 0 ? "" : this.что;
    }

    private void выбрать(BoryaEntity who) {
        if (Tiredness.устал(who)) {
            this.подНоги(who);
            return;
        }
        boolean ночь = who.method_37908().method_23886();
        if (this.оглянуться == 0) {
            this.оглянуться = who.field_6012 + this.когдаОглянуться(who, ночь);
        }
        if (who.field_6012 >= this.оглянуться) {
            this.оглянуться = who.field_6012 + this.когдаОглянуться(who, ночь);
            this.черезПлечо(who);
            return;
        }
        Sights.Приметное вещь = this.приметное(who, ночь);
        double весПримет = вещь == null ? 0.0 : 5.0 * this.заметно(who, вещь.где()) * (this.давно(who, вещь.вид()) ? 1.5 : 1.0);
        double жребий = who.method_59922().method_43058() * (весПримет + 3.0 + 2.0);
        if (жребий < весПримет) {
            this.наПриметное(who, вещь);
            return;
        }
        if (жребий < весПримет + 3.0 && !who.враги().настороже() && this.вдаль(who)) {
            return;
        }
        this.подНоги(who);
    }

    private void подНоги(BoryaEntity who) {
        float поворот = this.опора(who);
        for (int попытка = 0; попытка < 4; ++попытка) {
            float можно = this.опора(who) + this.вбок(who);
            if (!(this.открыто(who, можно) >= 2.0)) continue;
            поворот = можно;
            break;
        }
        double даль = 2.0 + who.method_59922().method_43058() * 2.0;
        double угол = Math.toRadians(поворот);
        class_243 куда = who.method_19538().method_1031(-Math.sin(угол) * даль, 0.1, Math.cos(угол) * даль);
        this.туда(who, куда, this.длина(who, 25, 50), "под ноги", true);
    }

    private boolean вдаль(BoryaEntity who) {
        for (int попытка = 0; попытка < 4; ++попытка) {
            int всего;
            float поворот = this.опора(who) + this.вбок(who);
            float наклон = this.держитНаклон - who.method_59922().method_43057() * 4.0f;
            class_243 сторона = class_243.method_1030((float)наклон, (float)поворот);
            if (!Sights.открыто((class_1297)who, сторона, 12.0)) continue;
            if (who.method_59922().method_43057() < 0.35f) {
                int точек = this.between(who, 3, 5);
                float шаг = 6.0f + who.method_59922().method_43057() * 3.0f;
                if (who.method_59922().method_43056()) {
                    шаг = -шаг;
                }
                float начало = поворот - шаг * (float)(точек - 1) / 2.0f;
                this.скан.clear();
                for (int i = 1; i < точек; ++i) {
                    this.скан.add(this.вдаль(who, наклон, начало + шаг * (float)i));
                }
                int первая = this.between(who, 8, 14);
                this.туда(who, this.вдаль(who, наклон, начало), первая, "вдаль", true);
                всего = первая + (точек - 1) * 14;
            } else {
                всего = this.длина(who, 50, 100);
                this.туда(who, who.method_33571().method_1019(сторона.method_1021(32.0)), всего, "вдаль", true);
            }
            if (who.method_59922().method_43057() < 0.3f) {
                this.прищуриться(who, всего);
            }
            return true;
        }
        return false;
    }

    private class_243 вдаль(BoryaEntity who, float наклон, float поворот) {
        return who.method_33571().method_1019(class_243.method_1030((float)наклон, (float)поворот).method_1021(32.0));
    }

    private void черезПлечо(BoryaEntity who) {
        Sights.Приметное сзади = this.сзади(who);
        if (сзади != null) {
            int сколько = this.between(who, 20, 35) + 10;
            this.видел.put(сзади.где().method_10063(), who.field_6012 + 600);
            this.видПоследний.put(сзади.вид(), who.field_6012);
            this.туда(who, class_243.method_24953((class_2382)сзади.где()), сколько, "через плечо " + сзади.вид().словами, false);
            this.оглядывается = true;
            if (сзади.вид() == Sights.Примета.ВОДА) {
                this.прищуриться(who, сколько);
            }
            return;
        }
        for (int попытка = 0; попытка < 4; ++попытка) {
            float поворот = who.field_6283 + 180.0f + (who.method_59922().method_43057() * 2.0f - 1.0f) * 40.0f;
            if (this.открыто(who, поворот) < 2.0) continue;
            class_243 куда = who.method_33571().method_1019(class_243.method_1030((float)0.0f, (float)поворот).method_1021(8.0));
            this.туда(who, куда, this.between(who, 20, 35), "через плечо", false);
            this.оглядывается = true;
            return;
        }
        this.подНоги(who);
    }

    private Sights.Приметное сзади(BoryaEntity who) {
        this.искать(who);
        ArrayList<Sights.Приметное> можно = new ArrayList<Sights.Приметное>();
        for (Sights.Приметное вещь : this.приметы) {
            Integer до = this.видел.get(вещь.где().method_10063());
            if (до != null && до > who.field_6012 || this.наВиду(who, вещь.где()) > 0.15 || вещь.вид() == Sights.Примета.ЛИСТВА) continue;
            можно.add(вещь);
        }
        for (int попытка = 0; попытка < 6 && !можно.isEmpty(); ++попытка) {
            Sights.Приметное вещь;
            вещь = (Sights.Приметное)можно.remove(who.method_59922().method_43048(можно.size()));
            if (!Sights.видноКлетку((class_1297)who, вещь.где())) continue;
            return вещь;
        }
        return null;
    }

    private void наПриметное(BoryaEntity who, Sights.Приметное вещь) {
        class_243 куда;
        class_2338 где = вещь.где();
        int сколько = switch (вещь.вид()) {
            case Sights.Примета.ВОДА -> {
                куда = new class_243((double)где.method_10263() + 0.5, (double)где.method_10264() + 0.9, (double)где.method_10260() + 0.5);
                yield this.длина(who, 25, 50);
            }
            case Sights.Примета.ЛИСТВА -> {
                куда = new class_243((double)где.method_10263() + 0.5, (double)где.method_10264(), (double)где.method_10260() + 0.5);
                yield this.длина(who, 25, 50);
            }
            default -> {
                куда = class_243.method_24953((class_2382)где);
                yield this.длина(who, 25, 70);
            }
        };
        this.видел.put(где.method_10063(), who.field_6012 + 600);
        this.видПоследний.put(вещь.вид(), who.field_6012);
        this.туда(who, куда, сколько, вещь.вид().словами, true);
        if (вещь.вид() == Sights.Примета.ВОДА) {
            this.прищуриться(who, сколько);
        }
    }

    private Sights.Приметное приметное(BoryaEntity who, boolean ночь) {
        this.искать(who);
        ArrayList<Sights.Приметное> можно = new ArrayList<Sights.Приметное>();
        ArrayList<Double> веса = new ArrayList<Double>();
        double глазаВысота = who.method_23320();
        for (Sights.Приметное вещь : this.приметы) {
            Integer до = this.видел.get(вещь.где().method_10063());
            if (до != null && до > who.field_6012 || вещь.вид() == Sights.Примета.ЛИСТВА && (double)вещь.где().method_10264() < глазаВысота + 1.0 || вещь.вид() == Sights.Примета.ВОДА && !who.method_37908().method_8316(вещь.где().method_10084()).method_15769()) continue;
            double даль = Math.sqrt(вещь.где().method_19770((class_2374)who.method_33571()));
            можно.add(вещь);
            веса.add(this.вес(вещь.вид(), ночь) / (1.0 + даль / 6.0) * this.наВиду(who, вещь.где()) * (this.давно(who, вещь.вид()) ? 2.0 : 1.0));
        }
        for (int попытка = 0; попытка < 6 && !можно.isEmpty(); ++попытка) {
            int i = this.наугад(who, веса);
            Sights.Приметное вещь = (Sights.Приметное)можно.remove(i);
            веса.remove(i);
            if (!Sights.видноКлетку((class_1297)who, вещь.где())) continue;
            return вещь;
        }
        return null;
    }

    private double наВиду(BoryaEntity who, class_2338 где) {
        double dx = (double)где.method_10263() + 0.5 - who.method_23317();
        double dz = (double)где.method_10260() + 0.5 - who.method_23321();
        float туда = (float)(Math.toDegrees(Math.atan2(dz, dx)) - 90.0);
        float угол = Math.abs(class_3532.method_15393((float)(туда - this.опора(who))));
        if (угол <= 25.0f) {
            return 3.0;
        }
        return угол <= 70.0f ? 0.6 : 0.1;
    }

    private boolean давно(BoryaEntity who, Sights.Примета вид) {
        Integer когда = this.видПоследний.get((Object)вид);
        return когда == null || who.field_6012 - когда > 900;
    }

    private double заметно(BoryaEntity who, class_2338 где) {
        double наВиду = this.наВиду(who, где);
        return наВиду >= 3.0 ? 1.0 : (наВиду >= 0.6 ? 0.4 : 0.1);
    }

    private double вес(Sights.Примета вид, boolean ночь) {
        return switch (вид) {
            default -> throw new MatchException(null, null);
            case Sights.Примета.РУДА -> 3.0;
            case Sights.Примета.СВЕТ -> {
                if (ночь) {
                    yield 4.0;
                }
                yield 2.0;
            }
            case Sights.Примета.ЦВЕТОК -> 2.0;
            case Sights.Примета.ВОДА, Sights.Примета.ЛИСТВА, Sights.Примета.ВЕЩЬ -> 1.0;
        };
    }

    private void искать(BoryaEntity who) {
        class_2338 здесь = who.method_24515();
        if (who.field_6012 < this.искатьСнова && this.искалГде != null && здесь.method_19455((class_2382)this.искалГде) <= 2) {
            return;
        }
        this.приметы = Sights.приметное(who.method_37908(), (class_1297)who, 12, 6, who.method_59922());
        this.искатьСнова = who.field_6012 + 40;
        this.искалГде = здесь;
        this.видел.values().removeIf(до -> до <= who.field_6012);
    }

    private void туда(BoryaEntity who, class_243 куда, int тиков, String что, boolean глазами) {
        this.точка = куда;
        this.left = Math.max(1, тиков);
        this.что = что;
        if (глазами) {
            who.eyes().глянуть(куда);
        } else {
            who.eyes().смотреть(куда, false);
        }
    }

    private void прищуриться(BoryaEntity who, int тиков) {
        who.eyes().мимоходом(3, (float)тиков / 20.0f);
        this.щурится = true;
    }

    private void досмотрел(BoryaEntity who) {
        if (this.щурится) {
            who.eyes().погасить(3);
        }
        this.щурится = false;
        this.оглядывается = false;
        this.скан.clear();
        this.left = 0;
        this.что = "";
    }

    private void кончить(BoryaEntity who) {
        if (who.eyes().точка() == this.точка) {
            who.eyes().отпустить();
        }
        this.забыть(who);
    }

    private void забыть(BoryaEntity who) {
        if (this.щурится) {
            who.eyes().погасить(3);
        }
        this.щурится = false;
        this.оглядывается = false;
        this.отворачивается = false;
        this.точка = null;
        this.скан.clear();
        this.что = "";
    }

    private float опора(BoryaEntity who) {
        return who.field_6283 + this.держитВбок;
    }

    private void новаяСторона(BoryaEntity who) {
        float вбок = Float.NaN;
        float рядом = Float.NaN;
        float дальшеВбок = this.держитВбок;
        double дальше = -1.0;
        for (int попытка = 0; попытка < 8; ++попытка) {
            float угол = 20.0f + who.method_59922().method_43057() * 40.0f;
            float можно = who.method_59922().method_43056() ? угол : -угол;
            double даль = this.открыто(who, who.field_6283 + можно);
            if (даль >= 2.0) {
                if (Math.abs(можно - this.держитВбок) >= 15.0f) {
                    вбок = можно;
                    break;
                }
                if (Float.isNaN(рядом)) {
                    рядом = можно;
                }
            }
            if (!(даль > дальше)) continue;
            дальше = даль;
            дальшеВбок = можно;
        }
        if (Float.isNaN(вбок)) {
            вбок = Float.isNaN(рядом) ? дальшеВбок : рядом;
        }
        float r = who.method_59922().method_43057();
        float наклон = 5.0f + who.method_59922().method_43057() * 15.0f;
        this.держитВбок = вбок;
        this.держитНаклон = r < 0.3f ? -наклон : (r < 0.6f ? наклон : 0.0f);
        this.держитДо = who.field_6012 + this.between(who, 40, 100);
        this.досмотрел(who);
        this.пауза = 0;
        class_243 куда = who.method_33571().method_1019(class_243.method_1030((float)this.держитНаклон, (float)this.опора(who)).method_1021(8.0));
        this.туда(who, куда, this.between(who, 20, 35), "по сторонам", false);
    }

    private double открыто(BoryaEntity who, float поворот) {
        return Sights.открытоНа((class_1297)who, class_243.method_1030((float)0.0f, (float)поворот), 12.0);
    }

    private boolean отСтены(BoryaEntity who) {
        if (this.открыто(who, who.field_6283) >= 2.0) {
            return false;
        }
        double[] даль = new double[16];
        double дальше = 0.0;
        for (int i = 1; i < 16; ++i) {
            даль[i] = this.открыто(who, who.field_6283 + (float)i * 360.0f / 16.0f);
            дальше = Math.max(дальше, даль[i]);
        }
        if (дальше < 2.0) {
            return false;
        }
        int лучше = -1;
        for (int i = 1; i < 16; ++i) {
            if (!(даль[i] >= дальше - 0.5) || лучше >= 0 && Math.min(i, 16 - i) >= Math.min(лучше, 16 - лучше)) continue;
            лучше = i;
        }
        float поворот = who.field_6283 + (float)лучше * 360.0f / 16.0f;
        class_243 куда = who.method_33571().method_1019(class_243.method_1030((float)0.0f, (float)поворот).method_1021(8.0));
        this.держитВбок = 0.0f;
        this.держитНаклон = 0.0f;
        this.отворачивается = true;
        this.отворачиваетсяС = who.field_6012;
        this.туда(who, куда, 60, "отворачивается от стены", false);
        McFriend.LOGGER.info("Боря: встал лицом к стене ({} бл) — поворачиваюсь на {}°, там открыто на {} бл", new Object[]{String.format(Locale.ROOT, "%.1f", this.открыто(who, who.field_6283)), Math.round(class_3532.method_15393((float)((float)лучше * 360.0f / 16.0f))), String.format(Locale.ROOT, "%.0f", даль[лучше])});
        return true;
    }

    private boolean отвернулся(BoryaEntity who) {
        if (this.точка == null || who.field_6012 - this.отворачиваетсяС >= 60) {
            return true;
        }
        return Gaze.вбокДо((class_1308)who, this.точка) <= 10.0 && Math.abs(class_3532.method_15393((float)(who.method_5791() - who.field_6283))) <= 10.0f;
    }

    private float вбок(BoryaEntity who) {
        float размах = who.method_59922().method_43057() < 0.8f ? 20.0f : 55.0f;
        return (who.method_59922().method_43057() * 2.0f - 1.0f) * размах;
    }

    private int длина(BoryaEntity who, int от, int до) {
        double r = who.method_59922().method_43058();
        int сколько = от + (int)Math.round((double)(до - от) * r * r);
        return who.method_59922().method_43057() < 0.08f ? сколько * 2 : сколько;
    }

    private int когдаОглянуться(BoryaEntity who, boolean ночь) {
        int сколько = this.between(who, 400, 800);
        return ночь ? сколько / 2 : сколько;
    }

    private int наугад(BoryaEntity who, List<Double> веса) {
        double всего = 0.0;
        for (double в : веса) {
            всего += в;
        }
        double r = who.method_59922().method_43058() * всего;
        for (int i = 0; i < веса.size(); ++i) {
            if (!((r -= веса.get(i).doubleValue()) < 0.0)) continue;
            return i;
        }
        return веса.size() - 1;
    }

    private int between(BoryaEntity who, int least, int most) {
        return least + who.method_59922().method_43048(most - least + 1);
    }
}

