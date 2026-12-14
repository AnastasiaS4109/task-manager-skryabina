package skryabina.aa.task.supplementary;

public enum CITY {
    MOSCOW("Москва"), ST_PETERSBURG("Санкт-Петербург"),SAMARA("Самара"),NIZHNY_NOVGOROD("Нижний Новгород");

    private final String name;

    CITY(String name) {
        this.name = name;
    }

    public String getValue() {
        return name;
    }
}
