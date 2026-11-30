package net.donila.friend.skills;

import net.donila.friend.McFriend;

/**
 * Свои очки для веток «Садовничество», «Животноводство» и «Дружба».
 *
 * <p>Раньше эти ветки покупались за общие очки Бори: одно и то же очко
 * можно было потратить сразу в четырёх деревьях. Теперь у каждой ветки
 * отдельный кошелёк, и очки приходят только от её собственных дел:
 * грядки, звери и цветы/время рядом с игроком.
 */
public final class BranchPoints {
    private BranchPoints() {
    }

    public static boolean своя(String ветка) {
        return "garden".equals(ветка) || "herd".equals(ветка) || "friend".equals(ветка) || "build".equals(ветка);
    }

    public static int очки(String ветка) {
        WorldSkills п = WorldSkills.get();
        return switch (ветка) {
            case "garden" -> Math.max(0, п.очкиСада);
            case "herd" -> Math.max(0, п.очкиСтада);
            case "friend" -> Math.max(0, п.очкиДружбы);
            case "build" -> Math.max(0, п.очкиСтройки);
            default -> 0;
        };
    }

    public static void заработать(String ветка, int сколько) {
        if (сколько <= 0 || !BranchPoints.своя(ветка)) {
            return;
        }
        WorldSkills п = WorldSkills.get();
        switch (ветка) {
            case "garden" -> п.очкиСада += сколько;
            case "herd" -> п.очкиСтада += сколько;
            case "friend" -> п.очкиДружбы += сколько;
            case "build" -> п.очкиСтройки += сколько;
            default -> {
                return;
            }
        }
        п.изменено();
    }

    public static boolean доступен(String ветка, String id) {
        return BranchPoints.своя(ветка) && !OpenSkills.открыт(ветка, id);
    }

    /**
     * Узел доступен, если не куплен и (когда указан) предыдущий узел ветки уже
     * куплен. Раньше можно было купить пятый узел первым, а эффекты четвёртого
     * и пятого узлов при этом всё равно применялись.
     */
    public static boolean доступен(String ветка, String id, String предыдущий) {
        return BranchPoints.доступен(ветка, id)
            && (предыдущий == null || OpenSkills.открыт(ветка, предыдущий));
    }

    public static synchronized boolean взять(String ветка, String id) {
        return BranchPoints.взять(ветка, id, null);
    }

    public static synchronized boolean взять(String ветка, String id, String предыдущий) {
        if (!BranchPoints.доступен(ветка, id, предыдущий) || BranchPoints.очки(ветка) <= 0) {
            return false;
        }
        WorldSkills п = WorldSkills.get();
        switch (ветка) {
            case "garden" -> --п.очкиСада;
            case "herd" -> --п.очкиСтада;
            case "friend" -> --п.очкиДружбы;
            case "build" -> --п.очкиСтройки;
            default -> {
                return false;
            }
        }
        OpenSkills.открыть(ветка, id);
        // Покупка узла повышает этап ветки (всего три этапа).
        SkillTiers.повысить(ветка);
        п.изменено();
        McFriend.LOGGER.info("Боря: прокачка {}.{} взята за очко этой ветки", ветка, id);
        return true;
    }
}
