package amu.wmi.eyelearner.story.infrastructure.persistence

import ResourceDb
import ResourceOwnerType
import amu.wmi.eyelearner.app.presentation.theme.ThemeColor
import amu.wmi.eyelearner.common.Resourcable
import amu.wmi.eyelearner.common.Resource
import amu.wmi.eyelearner.common.RgbColor
import amu.wmi.eyelearner.common.Resource.ClickType
import amu.wmi.eyelearner.common.getResources
import amu.wmi.eyelearner.common.getUUID
import amu.wmi.eyelearner.story.domain.model.TaskDb
import amu.wmi.eyelearner.story.domain.repository.ResourceRepository
import org.springframework.stereotype.Repository
import toDb
import java.util.Collections
import kotlin.collections.set


//#region seed data

//Helpers
fun OpenTaskResource(task: TaskDb, vararg resources: Resource): Resourcable {
    return Resource.Resources(
        listOf(Resource.Text(task.name).toResource()) + resources,
        putInsideCard = true,
        isButton = true,
        buttonData = Resource.ClickableData(ClickType.OPEN_TASK, task.id),
    )
}
private fun List<Resourcable>.toDbAll(
    ownerId: String,
    ownerType: ResourceOwnerType
): List<ResourceDb> = map { it.toDb(getUUID(), ownerId, ownerType) }

//region Zbieranie grzybów Fabuła
    private val zbieranieGrzybowResources = listOf(

        Resource.Header(text = "Opis."),
        Resource.Text(text = "Naucz się rozpoznawać, zbierać i bezpiecznie przetwarzać grzyby. Kurs prowadzi od podstaw przez praktyczne rozpoznawanie gatunków aż po zaawansowane techniki zbierania w różnych porach roku."),
        Resource.Spacer(40f),

        Resource.Header(text = "Zadania."),
        Resource.Spacer(20f),
        OpenTaskResource(zg_Task1),
        Resource.Spacer(20f),
        OpenTaskResource(zg_Task2),
        Resource.Spacer(20f),
        OpenTaskResource(zg_Task3,
            Resource.Text(text= "Uwaga należy przygotować odpornośc na kosumowanie muchomorów", textColor = ThemeColor.TERTIARY_TEXT).toResource(),
            Resource.Text(text= "Informacja była w sylabusie", textSize = 16f, textColor = ThemeColor.TERTIARY_TEXT).toResource()
        ),
        Resource.Spacer(20f),


    ).toDbAll(zg_Id, ResourceOwnerType.STORY)


    //region Zbieranie grzybów Task 1
    private val zgTask1Resources = listOf(
        Resource.Text(text = "Nauczysz sie rozpoznować i zbierać podgrzybki."),

        Resource.Header(text = "Znajdź podgrzybki."),

        Resource.MiniGame(5, 5 )

    ).toDbAll(zg_task1_Id, ResourceOwnerType.TASK)
    //endregion


    //region Zbieranie grzybów Task 2
    private val zgTask2Resources = listOf(
        Resource.Text(text = "Kurka a kurka a kurka."),

        Resource.MiniGame(5, 7 , goalX = 3, goalY = 6)

    ).toDbAll(zg_task2_Id, ResourceOwnerType.TASK)
    //endregion


    //region Zbieranie grzybów Task 3
    private val zgTask3Resources = listOf(
        Resource.Text(text = "Zbieramy muchomory na zajęcia z magii praktycznej."),

        Resource.MiniGame(9, 10 , goalX = 7, goalY = 3)

    ).toDbAll(zg_task3_Id, ResourceOwnerType.TASK)
    //endregion

//endregion

//region Algebra psychiczna Fabuła
private val algebraPsychicznaResources = listOf(
    Resource.Header(text = "Opis."),
    Resource.Text(
        text = "Kurs, po którym skończysz w psychiatryku. Algebra psychiczna uczy operowania " +
                "symbolami, które istnieją tylko dlatego, że ktoś w nie uwierzył wystarczająco mocno. " +
                "Wymagana odporność na absurdy formalne."
    ),
    Resource.Spacer(40f),

    Resource.Header(text = "Zadania."),
    Resource.Spacer(20f),
    OpenTaskResource(ap_Task1),
    Resource.Spacer(20f),
    OpenTaskResource(ap_Task2,
        Resource.Text(
            text = "Uwaga: na kolokwium obowiązuje zasada nieoznaczoności podmiotu.",
            textColor = ThemeColor.TERTIARY_TEXT
        ).toResource(),
        Resource.Text(
            text = "Prowadzący nie odpowiada za skutki uboczne obliczeń.",
            textSize = 16f,
            textColor = ThemeColor.TERTIARY_TEXT
        ).toResource()
    ),
    Resource.Spacer(20f),
).toDbAll(ap_Id, ResourceOwnerType.STORY)
//endregion


//Taski algebra
//region Algebra psychiczna Task 1 — "Zapytajcie chata gpt"
private val apTask1Resources = listOf(
    Resource.Text(
        text = "Zapytajcie chata gpt. Ale zanim to zrobicie — zastanówcie się, co właściwie chcecie zapytać."
    ),

    Resource.Resources(
        resources = getResources(
            Resource.Header(text = "Pytanie kontrolne"),
            Resource.Text(
                text = "Sformułujcie pytanie do modelu tak, by dało się je zweryfikować bez wiary w odpowiedź."
            ),
            Resource.Spacer(12f),
            Resource.InputField(
                placeHolderText = "Wpisz swoje pytanie...",
                inputFieldColor = ThemeColor.INTERACTIBLE_PANEL
            ),
            Resource.Spacer(12f),
            Resource.Text(
                text = "Podpowiedź: pytanie, które zakłada odpowiedź, jest już odpowiedzią.",
                textColor = ThemeColor.TERTIARY_TEXT,
                textSize = 16f
            ),
        ),
        putInsideCard = true,
        cardColor = ThemeColor.SECONDARY_PANEL
    ),

    Resource.Spacer(20f),

    Resource.Resources(
        resources = getResources(
            Resource.Header(text = "Weryfikacja"),
            Resource.Text(
                text = "Porównajcie odpowiedź modelu z sylabusem. Jeśli się zgadzają — ktoś tu kłamie."
            ),
            Resource.Spacer(12f),
            Resource.InputField(
                placeHolderText = "Co się nie zgadza?",
                inputFieldColor = ThemeColor.INTERACTIBLE_PANEL
            ),
        ),
        putInsideCard = true,
        cardColor = ThemeColor.SECONDARY_PANEL
    ),

    Resource.Spacer(20f),

    Resource.Button(
        buttonData = Resource.ClickableData(ClickType.SAVE_CHANGES, ""),
        buttonText = "Zapisz odpowiedź",
        buttonColor = ThemeColor.BUTTON_GREEN
    )
).toDbAll(ap_task1_Id, ResourceOwnerType.TASK)
//endregion


//region Algebra psychiczna Task 2 — "Zapytajcie deep seek"
private val apTask2Resources = listOf(
    Resource.Text(
        text = "Zapytajcie deep seek. Tym razem głębiej. Model myśli dłużej, więc wy też."
    ),

    Resource.Resources(
        resources = getResources(
            Resource.Header(text = "Trzy warstwy pytania"),
            Resource.Text(text = "Warstwa 1 — powierzchnia: co model mówi?"),
            Resource.Spacer(8f),
            Resource.Text(text = "Warstwa 2 — założenia: co model przyjmuje milcząco?"),
            Resource.Spacer(8f),
            Resource.Text(text = "Warstwa 3 — konsekwencje: co z tego wynika, jeśli ma rację?"),
            Resource.Spacer(16f),

            Resource.InputField(
                placeHolderText = "Warstwa 1...",
                inputFieldColor = ThemeColor.INTERACTIBLE_PANEL
            ),
            Resource.Spacer(8f),
            Resource.InputField(
                placeHolderText = "Warstwa 2...",
                inputFieldColor = ThemeColor.INTERACTIBLE_PANEL
            ),
            Resource.Spacer(8f),
            Resource.InputField(
                placeHolderText = "Warstwa 3...",
                inputFieldColor = ThemeColor.INTERACTIBLE_PANEL
            ),
        ),
        putInsideCard = true,
        cardColor = ThemeColor.SECONDARY_PANEL
    ),

    Resource.Spacer(20f),

    Resource.Resources(
        resources = getResources(
            Resource.Text(
                text = "Uwaga: jeśli wszystkie trzy warstwy się zgadzają, prawdopodobnie nie myślałeś wystarczająco długo.",
                textColor = ThemeColor.TERTIARY_TEXT,
                textSize = 16f
            )
        ),
        putInsideCard = false,
        useCustomColor = true,
        customColor = RgbColor(60, 30, 30)
    ),

    Resource.Spacer(20f),

    Resource.Button(
        buttonData = Resource.ClickableData(ClickType.SAVE_CHANGES, ""),
        buttonText = "Zapisz trzy warstwy",
        buttonColor = ThemeColor.BUTTON_GREEN
    )
).toDbAll(ap_task2_Id, ResourceOwnerType.TASK)
//endregion



//region Wprowadzenie do magii praktycznej Fabuła
private val wprowadzenieDoMagiiPraktycznejResources = listOf(
    Resource.Header(text = "Opis."),
    Resource.Text(
        text = "Zda ten, kto zamieni dziekana w żabę. Kurs obejmuje podstawy transmutacji " +
                "ożywionej, etykę zaklęć odwracalnych oraz praktyczne aspekty wymazywania pamięci " +
                "w kontekście przedkolokwialnym."
    ),
    Resource.Spacer(40f),

    Resource.Header(text = "Zadania."),
    Resource.Spacer(20f),
    OpenTaskResource(wdmp_Task1),
    Resource.Spacer(20f),
    OpenTaskResource(wdmp_Task2,
        Resource.Text(
            text = "Zaklęcia odwracalne należy wykonywać wyłącznie w obecności świadka.",
            textColor = ThemeColor.TERTIARY_TEXT
        ).toResource(),
        Resource.Text(
            text = "Dziekan nie wyraził zgody na bycie żabą. Zgoda nie jest wymagana.",
            textSize = 16f,
            textColor = ThemeColor.TERTIARY_TEXT
        ).toResource()
    ),
    Resource.Spacer(20f),
).toDbAll(wdmp_Id, ResourceOwnerType.STORY)
//endregion


//Taski magia praktyczna
//region Wprowadzenie do magii praktycznej Task 1 — "Poćwicz zaklęcie zamieniające w żabę"
private val wdmpTask1Resources = listOf(
    Resource.Text(text = "Poćwicz zaklęcie zamieniające w żabę. Na sucho. Na razie."),

    Resource.Resources(
        resources = getResources(
            Resource.Header(text = "Struktura zaklęcia"),
            Resource.Text(text = "Każde zaklęcie transmutacyjne ma trzy części:"),
            Resource.Spacer(8f),
            Resource.Text(text = "1. Cel — co zamieniasz (i czy na pewno chcesz)."),
            Resource.Spacer(8f),
            Resource.Text(text = "2. Kształt — w co zamieniasz (żaba to nie forma dowolna)."),
            Resource.Spacer(8f),
            Resource.Text(text = "3. Kotwica — co trzyma wynik w formie po zakończeniu zaklęcia."),
        ),
        putInsideCard = true,
        cardColor = ThemeColor.SECONDARY_PANEL
    ),

    Resource.Spacer(20f),

    Resource.Resources(
        resources = getResources(
            Resource.Header(text = "Ćwiczenie"),
            Resource.Text(text = "Wpisz cel, kształt i kotwicę swojego pierwszego zaklęcia."),
            Resource.Spacer(12f),
            Resource.InputField(
                placeHolderText = "Cel...",
                inputFieldColor = ThemeColor.INTERACTIBLE_PANEL
            ),
            Resource.Spacer(8f),
            Resource.InputField(
                placeHolderText = "Kształt...",
                inputFieldColor = ThemeColor.INTERACTIBLE_PANEL
            ),
            Resource.Spacer(8f),
            Resource.InputField(
                placeHolderText = "Kotwica...",
                inputFieldColor = ThemeColor.INTERACTIBLE_PANEL
            ),
        ),
        putInsideCard = true,
        cardColor = ThemeColor.SECONDARY_PANEL
    ),

    Resource.Spacer(20f),

    Resource.Resources(
        resources = getResources(
            Resource.Text(
                text = "Uwaga: kotwica musi być czymś, co istnieje niezależnie od zaklęcia. " +
                        "Inaczej żaba wróci do bycia dziekanem, gdy tylko przestaniesz patrzeć.",
                textColor = ThemeColor.TERTIARY_TEXT,
                textSize = 16f
            )
        ),
        putInsideCard = false,
        useCustomColor = true,
        customColor = RgbColor(30, 50, 40)
    ),

    Resource.Spacer(20f),

    Resource.Button(
        buttonData = Resource.ClickableData(ClickType.SAVE_CHANGES, ""),
        buttonText = "Zapisz zaklęcie",
        buttonColor = ThemeColor.BUTTON_GREEN
    )
).toDbAll(wdmp_task1_Id, ResourceOwnerType.TASK)
//endregion


//region Wprowadzenie do magii praktycznej Task 2 — "Wymazywanie pamięci"
private val wdmpTask2Resources = listOf(
    Resource.Text(
        text = "Wymazywanie pamięci — niezwykle użyteczne na współstudentach przed kolokwium."
    ),

    Resource.Resources(
        resources = getResources(
            Resource.Header(text = "Etyka wymazywania"),
            Resource.Text(
                text = "Zanim wymażesz komukolwiek pamięć, odpowiedz na trzy pytania. " +
                        "Nie dlatego, że musisz — dlatego, że potem nie będziesz pamiętać, że nie odpowiedziałeś."
            ),
            Resource.Spacer(16f),
            Resource.Text(text = "Pytanie 1: Co dokładnie wymazujesz?"),
            Resource.InputField(
                placeHolderText = "Zakres wymazania...",
                inputFieldColor = ThemeColor.INTERACTIBLE_PANEL
            ),
            Resource.Spacer(12f),
            Resource.Text(text = "Pytanie 2: Co zostaje?"),
            Resource.InputField(
                placeHolderText = "Co pozostaje nietknięte...",
                inputFieldColor = ThemeColor.INTERACTIBLE_PANEL
            ),
            Resource.Spacer(12f),
            Resource.Text(text = "Pytanie 3: Kto pamięta, że wymazałeś?"),
            Resource.InputField(
                placeHolderText = "Świadek...",
                inputFieldColor = ThemeColor.INTERACTIBLE_PANEL
            ),
        ),
        putInsideCard = true,
        cardColor = ThemeColor.SECONDARY_PANEL
    ),

    Resource.Spacer(20f),

    Resource.Resources(
        resources = getResources(
            Resource.Header(text = "Konsekwencje"),
            Resource.Text(
                text = "Wymazanie pamięci nie wymazuje skutków. Współstudent nadal nie zda kolokwium — " +
                        "tylko nie będzie wiedział, dlaczego."
            ),
            Resource.Spacer(12f),
            Resource.Box(height = 6f, color = RgbColor(200, 80, 80)),
            Resource.Spacer(12f),
            Resource.Text(
                text = "Zastanów się, czy to jest etyczne. Potem zastanów się, czy etyka ma tu zastosowanie.",
                textColor = ThemeColor.TERTIARY_TEXT,
                textSize = 16f
            ),
        ),
        putInsideCard = true,
        cardColor = ThemeColor.SECONDARY_PANEL
    ),

    Resource.Spacer(20f),

    Resource.Button(
        buttonData = Resource.ClickableData(ClickType.SAVE_CHANGES, ""),
        buttonText = "Zapisz analizę",
        buttonColor = ThemeColor.BUTTON_GREEN
    )
).toDbAll(wdmp_task2_Id, ResourceOwnerType.TASK)
//endregion



private val _initialResources: List<ResourceDb> = buildList {
    addAll(zbieranieGrzybowResources)
    addAll(algebraPsychicznaResources)
    addAll(wprowadzenieDoMagiiPraktycznejResources)
    addAll(zgTask1Resources)
    addAll(zgTask2Resources)
    addAll(zgTask3Resources)
    addAll(apTask1Resources)
    addAll(apTask2Resources)
    addAll(wdmpTask1Resources)
    addAll(wdmpTask2Resources)
}
//#endregion


@Repository
class InMemoryResourceRepository(
    initialResources: List<ResourceDb> = _initialResources
) : ResourceRepository {

    // LinkedHashMap preserves insertion order; synchronizedMap makes it thread-safe
    private val resourceById: MutableMap<String, ResourceDb> =
        Collections.synchronizedMap(LinkedHashMap())

    init {
        initialResources.forEach { resourceById[it.id] = it }
    }

    override suspend fun findById(id: String): ResourceDb? =
        resourceById[id]

    override suspend fun findByOwnerId(ownerId: String): List<ResourceDb> =
        synchronized(resourceById) {
            resourceById.values.filter { it.ownerId == ownerId }
        }

    override suspend fun save(resource: ResourceDb): ResourceDb {
        resourceById[resource.id] = resource
        return resource
    }

    override suspend fun deleteById(id: String): Boolean =
        resourceById.remove(id) != null

    fun clear() = resourceById.clear()
}



