package cat.montilivi.examen.dades

import cat.montilivi.examen.model.Assignatura
import cat.montilivi.examen.model.Assignatura.Caracteristica
import cat.montilivi.examen.model.Assignatura.Modalitat
import cat.montilivi.examen.model.Facultat
import cat.montilivi.examen.model.Universitat

/** Objectes fixos, copiats del JSON, per a les `@Preview`. */
object DadesDeMostra {

    /** Universitat (nivell 1) amb `alias` null i un sol idioma. */
    val universitat = Universitat(
        id = "U-01",
        nom = "Universitat Politècnica de Roca Negra",
        sigles = "UPRN",
        ciutat = "Roca Negra",
        email = "info@uprn.cat",
        descripcio = "És coneguda a tot el món per la seva escola de cartografia.",
        alias = null,
        anyFundacio = 1653,
        dataInauguracio = "1653-10-03",
        nombreEstudiants = 25650,
        pressupostAnualMilions = 611.19,
        puntuacio = 19,
        titularitat = Universitat.Titularitat.PUBLICA,
        teCampusInternacional = false,
        logo = "https://placehold.co/200x200/4E342E/FFFFFF/png?text=UPRN",
        colorCorporatiu = "#4E342E",
        idiomes = listOf("Àrab"),
        facultats = listOf("F-001", "F-010", "F-017", "F-018"),
    )

    /** Facultat (nivell 2) de [universitat]. */
    val facultat = Facultat(
        id = "F-001",
        nom = "Institut d'Antropologia",
        sigles = "IA",
        campus = "Campus del Port",
        descripcio = "És el centre de referència en cartografia a Font Gelada.",
        historia = "Va començar amb un grup reduït de professors vinguts de Hyarnustar. " +
            "Va signar un conveni d'intercanvi amb l'acadèmia de Iron Hills. " +
            "Un llegat de Amymone va permetre construir-hi la biblioteca.",
        alias = null,
        idUniversitat = "U-01",
        anyCreacio = 2020,
        dataCreacio = "2020-08-27",
        nombreProfessors = 274,
        nombreEstudiants = 5496,
        superficieMetresQuadrats = 48938.98,
        pressupostMilions = 30.01,
        valoracioDocencia = 8,
        area = Facultat.Area.HUMANITATS,
        activa = true,
        foto = "https://cdn.stocksnap.io/img-thumbs/960w/1D180509DF.jpg",
        color = "#BF4EF2",
        titulacions = listOf("Grau de Filologia", "Doble Grau de Filosofia"),
        assignatures = listOf("A0001", "A0030", "A0049", "A0062", "A0097"),
    )

    /** Assignatura amb tots els camps opcionals plens: observacions, etiquetes i tres característiques. */
    val assignaturaCompleta = Assignatura(
        id = "A0062",
        nom = "Laboratori de Psicologia III",
        codi = "LL0062",
        descripcio = "Es basa en casos pràctics documentats a Vallboira.",
        continguts = "Aplicacions a arquitectura. Mètodes quantitatius i anàlisi de resultats. " +
            "Evolució històrica de la disciplina a Warning beacons of Gondor.",
        idFacultat = "F-001",
        credits = 4.5,
        horesSetmanals = 3,
        curs = 3,
        dificultat = 66,
        dataInici = "2023-02-08",
        modalitat = Modalitat.DUAL,
        obligatoria = true,
        notaMinimaAprovacio = 5.0,
        imatge = "https://cdn.stocksnap.io/img-thumbs/960w/GTWPBBTRRN.jpg",
        colorIdentificador = "#A67BC6",
        etiquetes = listOf("Recerca", "Treball de camp"),
        competencies = listOf("Pensament crític", "Comunicació oral", "Resolució de problemes"),
        observacions = "Es recomana tenir un nivell mitjà d'anglès.",
        caracteristiques = setOf(Caracteristica.PROJECTE, Caracteristica.PRACTIQUES, Caracteristica.TREBALL_GRUPAL),
    )

    /** Assignatura amb els opcionals buits: observacions null, sense etiquetes i una sola característica. */
    val assignaturaBuida = Assignatura(
        id = "A0030",
        nom = "Fonaments de Sociologia III",
        codi = "NK0030",
        descripcio = "Es basa en casos pràctics documentats a Ny Sar.",
        continguts = "Disseny i desenvolupament d'un projecte final. Evolució històrica de la disciplina a Mines of Moria.",
        idFacultat = "F-001",
        credits = 6.0,
        horesSetmanals = 4,
        curs = 4,
        dificultat = 88,
        dataInici = "2022-02-02",
        modalitat = Modalitat.PRESENCIAL,
        obligatoria = true,
        notaMinimaAprovacio = 4.5,
        imatge = "https://cdn.stocksnap.io/img-thumbs/960w/0SP70JWWOK.jpg",
        colorIdentificador = "#7F2DE5",
        etiquetes = emptyList(),
        competencies = listOf("Treball en equip"),
        observacions = null,
        caracteristiques = setOf(Caracteristica.PROJECTE),
    )

    /** Assignatura amb valors límit: 12 crèdits, 8 hores setmanals i dificultat només 7 (barra gairebé buida). */
    val assignaturaLimit = Assignatura(
        id = "A0097",
        nom = "Principis de Sociologia II",
        codi = "SK0097",
        descripcio = "Introdueix els conceptes bàsics i les aplicacions més habituals de la matèria.",
        continguts = "Mètodes quantitatius i anàlisi de resultats. Disseny i desenvolupament d'un projecte final.",
        idFacultat = "F-001",
        credits = 12.0,
        horesSetmanals = 8,
        curs = 1,
        dificultat = 7,
        dataInici = "2025-02-11",
        modalitat = Modalitat.EN_LINIA,
        obligatoria = true,
        notaMinimaAprovacio = 4.5,
        imatge = "https://cdn.stocksnap.io/img-thumbs/960w/3KMIS07MEV.jpg",
        colorIdentificador = "#6EE0E1",
        etiquetes = emptyList(),
        competencies = listOf("Competència digital"),
        observacions = null,
        caracteristiques = setOf(Caracteristica.PRACTIQUES, Caracteristica.TREBALL_GRUPAL),
    )

    /** Les tres assignatures de mostra de [facultat]. */
    val assignatures = listOf(assignaturaCompleta, assignaturaBuida, assignaturaLimit)
}
