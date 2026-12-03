# Z popela

Textová adventura vytvořená v programovacím jazyce Java
v rámci předmětu 4IT107 – Programování v Javě na VŠE v Praze.

## O hře

Hráč se ujímá postavy jménem Yakuza, která přežila ničivý
požár horského chrámu v Asii a byla znovuzrozena božskou silou.

Cílem hry je prozkoumat ruiny chrámu, překonat překážky,
vyřešit hádanku, získat Pečeť svatého plamene a obnovit
posvátný oheň chrámu.

Hra je ovládána textovými příkazy prostřednictvím konzole.

## Stav projektu

Projekt je momentálně ve vývoji.

Pracovní verze: 0.1.0-SNAPSHOT

### Aktuálně implementované funkce

- Základní zpracování textových příkazů.
- Inventář hráče.
- Přidávání a odebírání předmětů z inventáře.
- Výpis obsahu inventáře.
- Základní zpracování neznámých příkazů.

### Plánované funkce

- Sedm vzájemně propojených lokací.
- Pohyb mezi lokacemi.
- Sbírání, pokládání a používání předmětů.
- Prozkoumávání a prohledávání objektů.
- Dialogy s mnichem Satem.
- Plnění úkolu a získávání odměny.
- Hádanka se čtyřmístným heslem.
- Načítání herního světa z datových souborů.
- Ukládání a načítání rozehrané hry.
- Výhra, prohra a ukončení hry.

## Použité technologie

- Java 25 LTS
- Apache Maven
- JUnit 5
- IntelliJ IDEA
- Git a GitHub

## Struktura projektu

```text
Projektova.prace/
├── README.md
├── .gitignore
├── yakuza oyunu.pdf
└── yakuza oyunu/
    ├── pom.xml
    └── src/
        ├── main/
        │   ├── java/
        │   │   ├── Main.java
        │   │   ├── hra.java
        │   │   └── Inventar.java
        │   └── resources/
        └── test/
            └── java/
                ├── HraTest.java
                └── InventarTest.java
```

Složka resources je připravena pro budoucí herní data.

## Spuštění projektu

### Požadavky

- JDK 25
- IntelliJ IDEA s podporou Mavenu nebo samostatně
  nainstalovaný Apache Maven

### Spuštění v IntelliJ IDEA

1. Naklonujte repozitář.
2. Otevřete projekt v IntelliJ IDEA.
3. Nastavte Project SDK na Java 25.
4. Načtěte projekt prostřednictvím souboru pom.xml.
5. Spusťte metodu main ve třídě Main.java.

### Sestavení pomocí Mavenu

V IntelliJ IDEA otevřete panel Maven a spusťte
Lifecycle → package.

Při použití samostatně nainstalovaného Mavenu lze
z kořenové složky repozitáře zadat:

```bash
cd "yakuza oyunu"
mvn clean package
```

Po úspěšném sestavení lze aplikaci spustit příkazem:

```bash
java -jar target/z-popela-0.1.0-SNAPSHOT.jar
```

## Ovládání hry

V aktuální vývojové verzi jsou dostupné příkazy:

| Příkaz | Popis |
|---|---|
| `inventar` | Zobrazí obsah inventáře. |
| `vezmi <předmět>` | Přidá předmět do inventáře. |
| `poloz <předmět>` | Odebere předmět z inventáře. |

Ovládání bude postupně rozšiřováno podle herního
design dokumentu.

## Automatické testování

Projekt využívá knihovnu JUnit 5.
Testy jsou umístěny ve složce src/test/java.

| Testovací třída | Oblast testování | Počet testů |
|---|---|---:|
| InventarTest | Správa inventáře | 8 |
| HraTest | Zpracování příkazů | 8 |
| Celkem | | 16 |

Při posledním testování všech 16 testů úspěšně prošlo.

Testy ověřují zejména:

- Počáteční stav inventáře.
- Přidávání a odebírání předmětů.
- Výpis obsahu inventáře.
- Zpracování základních herních příkazů.
- Reakci na neznámé příkazy.
- Zpracování prázdného vstupu a chybějících argumentů.
- Nezávislost inventářů jednotlivých instancí hry.

Testy zatím pokrývají současnou implementaci.
Další testovací scénáře budou doplňovány v průběhu vývoje.

### Spuštění testů

V IntelliJ IDEA otevřete panel Maven a spusťte
Lifecycle → test.

Při použití samostatně nainstalovaného Mavenu lze
ze složky obsahující pom.xml spustit:

```bash
mvn test
```

## Herní design dokument

Podrobný návrh příběhu, herního světa, předmětů,
příkazů a herních mechanik je dostupný v dokumentu
[Herní design dokument](yakuza%20oyunu.pdf).

## Autoři

Týmový projekt studentů VŠE v Praze.

## Autoři

Týmový projekt studentů VŠE v Praze.

- Lukáš Uher
- Matyáš Hlinka
- Jan Švarc
- Matouš Fürst

## Další vývoj

Dokumentace i automatické testy budou průběžně
aktualizovány podle postupu implementace hry.