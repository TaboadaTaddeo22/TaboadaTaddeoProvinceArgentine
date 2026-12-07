# Progettazione - Province Argentine



### Introduzione



Questo progetto ha come obiettivo la realizzazione di un'applicazione sviluppata in Java, dove l'utente possa consultare informazioni relative alle province.

Attraverso un'interfaccia grafica, sarà possibile selezionare una regione e visualizzare informazioni relative.

I dati saranno recuperati attraverso API provenienti da Georef, un servizio ufficiale fornito dal governo argentino che mette a disposizione dati geografici e amministrativi, e successivamente elaborati utilizzando il formato JSON.



### Mockup e Funzionalità



**Mockup:**

![](mockup.png)



Per inquadrare meglio l'aspetto finale del progetto ho realizzato un mockup, individuando le principali funzionalità del programma.



**Funzionalità:**

- Visualizzare le province argentine attraverso la mappa.

- Consentire all'utente di selezionare una provincia, cliccandola usando il puntatore.

- Mostrare il nome della provincia selezionata.

- Visualizzare dati relativi ad essa.

- Recuperare i dati utilizzando le API.



### Strumenti impiegati



Per realizzare il programma con linguaggio Java ho scelto di utilizzare Apache NetBeans  come IDE.

In particolare per realizzare l'interfaccia grafica creo una JFrame, importando la libreria Swing.

Per elaborare i dati ricevuti dalle API in formato JSON, utilizzo la libreria Gson, sviluppata da Google, che permette di serializzare e deserializzare le informazioni ricevute, convertendole in oggetti Java facilmente utilizzabili all'interno del programma.



### Struttura del codice



Per quanto riguarda la struttura del codice ho realizzato un semplice Class Diagram in [UML](ProvinceArgentine.mdj), usando il programma StarUML.



**Classi Principali:**

| Classe                         | Responsabilità                                                                            |
| ------------------------------ | ----------------------------------------------------------------------------------------- |
| TaboadaTaddeoProvinceArgentine | Classe Main che avvia il programma e crea la Frame                                        |
| Provincia                      | Rappresentazione di una provincia e dei suoi dati                                         |
| Dipartimento                   | Ogni provincia è suddivisa in dipartimenti, che hanno anche essi informazioni da mostrare |
| ArgentinaFrame                 | Gestione dell'interfaccia grafica                                                         |
| GestoreJSON                    | Gestione dei file JSON                                                                    |


