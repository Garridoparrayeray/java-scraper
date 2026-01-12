# 🚀 Web Scraper Java

![alt text](image.png)

- [🚀 Web Scraper Java](#-web-scraper-java)
  - [Proiektuaren Deskribapena](#proiektuaren-deskribapena)
  - [`Scraper.java`-ren Funtzionalitatea](#scraperjava-ren-funtzionalitatea)
  - [Proiektua lokalean exekutatu (Gomendatua)](#proiektua-lokalean-exekutatu-gomendatua)
    - [Aurrebaldintzak](#aurrebaldintzak)
    - [Proiektua Konpilatu](#proiektua-konpilatu)
    - [Scraper-a Exekutatu](#scraper-a-exekutatu)
  - [Nola Exekutatu Proiektua (Garapen Ingurunea) DOCKER-ekin](#nola-exekutatu-proiektua-garapen-ingurunea-docker-ekin)
    - [1. Edukiontzia Eraiki eta Altxatu](#1-edukiontzia-eraiki-eta-altxatu)
    - [2. Kodea Exekutatu eta Probatu](#2-kodea-exekutatu-eta-probatu)
  - [Emaitza](#emaitza)
- [🎯 ATAZA: Mundu Errealeko Scraper-a](#-ataza-mundu-errealeko-scraper-a)
  - [A Fasea: Benetako Konplexutasuna Ulertzen](#a-fasea-benetako-konplexutasuna-ulertzen)
  - [B Fasea: `Scraper.java` Internetera Egokitzen](#b-fasea-scraperjava-internetera-egokitzen)

## Proiektuaren Deskribapena

Proiektu hau Java aplikazio sinple bat da, web-orri estatiko batetik (`index.html`) datuak ateratzeko eta AI sistemetarako **Datu Bilketaren** oinarriak ezartzeko diseinatua. `Jsoup` liburutegia erabiltzen du HTML edukia analizatzeko, produktuen informazio zehatza (izenburua eta prezioa) ateratzeko, datuak garbitzeko eta CSV fitxategi egituratu batean gordetzeko.

Proiektua edukiontzian dago Docker erabiliz, garapen eta exekuzio ingurune sendoa ahalbidetuz.

## `Scraper.java`-ren Funtzionalitatea

`Scraper.java` fitxategi nagusiak ekintza hauek burutzen ditu:

1. **HTMLa kargatu:** `index.html` izeneko fitxategi lokala irakurri eta analizatzen du.
2. **Elementuak hautatu:** Dokumentuan `producto` CSS klasea duten elementu guztiak bilatzen ditu.
3. **Datuak atera:** Aurkitutako produktu bakoitzeko, **izenburua** eta **prezioa** ateratzen ditu.
4. **Datuak garbitu:** Prezioaren testua prozesatzen du zenbaki-formatuetarako egokia izan dadin (ikurrak ezabatu eta komak puntuekin ordezkatu).
5. **CSVa sortu:** Testu-kate bat eraikitzen du CSV formatuan `Titulo;Precio_Euros` goiburuekin.
6. **Fitxategia gorde:** Datu egituratuak `productos_limpios.csv` izeneko fitxategi berri batean idazten ditu proiektuaren erro-direktorioan.

## Proiektua lokalean exekutatu (Gomendatua)

### Aurrebaldintzak


* Instalatu ondorengo luzapena, jada instalatuta ez baduzu:
![alt text](image-1.png)

* Ziurtatu Java 25 instalatuta daukazula zure makina lokalean. Hemendik deskarga dezakezu: [https://www.oracle.com/java/technologies/javase/jdk25-archive-downloads.html](https://www.oracle.com/java/technologies/javase/jdk25-archive-downloads.html)
* Instalatu maven zure makina lokalean argibide ofizialak jarraituz: [https://maven.apache.org/install.html](https://maven.apache.org/install.html)
* 1. Gehitu maven karpeta Program Files-era (Programa Fitxategiak).


* 2. Konfiguratu `PATH` ingurune-aldagaiak maven bin karpetara bideratzeko.


* 3. Berrabiarazi VS Code ingurune-aldagai berriak antzeman ditzan.





### Proiektua Konpilatu

* Ireki terminal bat proiektuaren erro-karpeta eta exekutatu honako komando hau proiektua konpilatzeko eta maven-ek beharrezko mendekotasunak deskarga ditzan:

```bash
mvn compile

```

### Scraper-a Exekutatu

VS Code-ko Java luzapenari esker, `Scraper.java` fitxategia zuzenean editoretik exekutatu/araztu (debug) dezakezu.

![alt text](image-2.png)

## Nola Exekutatu Proiektua (Garapen Ingurunea) DOCKER-ekin

Aplikazioa exekutatzeko, beharrezkoa da Docker instalatuta izatea. Prozesua bi urrats nagusitan egiten da:

### 1. Edukiontzia Eraiki eta Altxatu

Komando honek Docker irudia eraikitzen du eta Java/Maven ingurunea exekutatzen mantentzen du atzeko planoan (`-d`), lan egin eta iteratu ahal izateko.

```bash
docker-compose up --build -d


```

### 2. Kodea Exekutatu eta Probatu

Edukiontzia (`java-scraper-dev`) martxan dagoenean, erabili komando hauek sartu eta zure aplikazioa exekutatzeko.

1. **Edukiontzian sartu:**

```bash
docker exec -it java-scraper-dev bash


```

2. **Scraper Script-a Exekutatu:**
*Script honek zure Java kodea konpilatu (`mvn compile`) eta exekutatzen (`mvn exec:java`) du urrats azkar bakar batean.*

```bash
./run.sh


```

## Emaitza

Script-a exekutatu ondoren, `productos_limpios.csv` izeneko fitxategi bat sortuko da proiektuaren direktorioan (Docker-en bolumen-mapaketari esker). Fitxategi honek egituratu gabeko `index.html`-tik ateratako datu **egituratuak** izango ditu.

---

# 🎯 ATAZA: Mundu Errealeko Scraper-a

**Datu Bilketan** (4.3 atala) *scraping*-aren helburu nagusia AIak behar duen informazioa lortzea da. Praktikan, benetako web-orriak gure `index.html` baino konplexuagoak dira.

Ataza webgune honetako informazioa ateratzea da: zein liburu dauden eta zein diren prezioak. Ez mugatu orri bakar batera; egin ezazu webgunearen orri guztiak zeharkatuko dituen scraper bat.

[https://books.toscrape.com/](https://books.toscrape.com/)

## A Fasea: Benetako Konplexutasuna Ulertzen

Orain `Scraper.java`-k funtzionatzen duela, zure erronka Interneteko benetako orri batetik datuak ateratzeko egokitzea da.

**⚠️ Ohar Garrantzitsua:**

Webgune modernoak "scrapeatzeko" zailak izan daitezke hainbat arrazoirengatik:

1. **Blokeoa:** Webguneak bot bat zarela antzeman dezake (Javaren User-Agent-agatik) eta konexioa blokeatu.
2. **JavaScript:** Edukiaren zati handi bat (prezioak adibidez) dinamikoki karga daiteke JavaScript-ekin, eta Jsoup-ek (lehenetsiz) hasierako HTMLa soilik irakurtzen du.
3. **Hautatzaile Aldakorrak (Selectores Variables):** CSS klaseak (`.titulo-producto`, `.precio`) maiz alda daitezke.

## B Fasea: `Scraper.java` Internetera Egokitzen

Aldatu zure `Scraper.java` fitxategia, `index.html` lokala irakurri beharrean, kanpoko URL batera konektatu dadin.

* **Jsoup Pista:** URL batera konektatzeko, lerro hau ordezkatu behar duzu:

```java
File input = new File("index.html");
Document doc = Jsoup.parse(input, "UTF-8", "");


```

...konexio eta *fetch* komando honengatik:

```java
Document doc = Jsoup.connect("ORRIAREN_URL_A").get();


```