package br.com.escudodomestre

import android.content.Context
import java.text.Normalizer
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

private val SpellBg = Color(0xFF101010)
private val SpellPanel = Color(0xFF191919)
private val SpellCardColor = Color(0xFF202020)
private val SpellRaised = Color(0xFF292929)
private val SpellInk = Color(0xFFF2F0EA)
private val SpellMuted = Color(0xFFAAA69D)
private val SpellGold = Color(0xFFD6C9A8)
private val SpellRed = Color(0xFFE58A82)

private data class LibrarySpell(
    val id: String,
    val name: String,
    val level: Int,
    val school: String,
    val castingTime: String,
    val range: String,
    val components: String,
    val duration: String,
    val classes: String,
    val description: String,
    val source: String,
    val custom: Boolean = false,
    val areaOfEffect: String? = null,
    val damageOrHealing: String? = null,
    val savingThrow: String? = null,
    val attack: String? = null,
    val mechanics: String? = null,
    val higherLevels: String? = null,
    val englishName: String? = null,
    val statBlock: String? = null,
    val ritual: Boolean = false
)

private val spellCatalogCache = mutableMapOf<String, List<LibrarySpell>>()

private fun normalizedSpellName(name: String): String =
    Normalizer.normalize(name.trim().lowercase(), Normalizer.Form.NFD)
        .replace(Regex("\\p{Mn}+"), "")
        .replace(Regex("[^a-z0-9]"), "")

private val spellIdentityAliases = mapOf(
    "boladefogoadiavel" to "delayedblastfireball",
    "boladefogoretardada" to "delayedblastfireball",
    "boladefogocontrolavel" to "delayedblastfireball",
    "esguichoprismatico" to "prismaticspray",
    "rajadaprismatica" to "prismaticspray",
    "portao" to "gate",
    "portal" to "gate",
    "eterealidade" to "etherealness",
    "formaeterea" to "etherealness",
    "muralhadeenergia" to "wallofforce",
    "muralhadeforca" to "wallofforce",
    "enxamedemeteoros" to "meteorswarm",
    "chuvademeteoros" to "meteorswarm",
    "telecinesia" to "telekinesis",
    "telecinese" to "telekinesis",
    "gaioladeforca" to "forcecage",
    "jauladeforca" to "forcecage",
    "carceredeenergia" to "forcecage",
    "invertergravidade" to "reversegravity",
    "inverteragravidade" to "reversegravity",
    "lequedecores" to "colorspray",
    "lequecolorido" to "colorspray",
    "lequecromatico" to "colorspray",
    "pequenacabana" to "tinyhut",
    "pequenorefugio" to "tinyhut",
    "dificultardeteccao" to "nondetection",
    "indetectavel" to "nondetection",
    "enviarmensagem" to "sending",
    "remeter" to "sending",
    "nevoamortal" to "cloudkill",
    "nuvemmortifera" to "cloudkill",
    "erguerosmortos" to "raisedead",
    "reviverosmortos" to "raisedead",
    "sextosentido" to "foresight",
    "pressentirofuturo" to "foresight",
    "respingosacidos" to "acidsplash",
    "bolhaacida" to "acidsplash",
    "borrifoacido" to "acidsplash",
    "borrifodeacido" to "acidsplash",
    "desfoque" to "blur",
    "nublar" to "blur",
    "turvar" to "blur",
    "invocarrelampago" to "calllightning",
    "convocarrelampagos" to "calllightning",
    "murchar" to "blight",
    "malogro" to "blight",
    "guardiaodafe" to "guardianoffaith",
    "defensordafe" to "guardianoffaith",
    "caofieldemordenkainen" to "faithfulhound",
    "caofiel" to "faithfulhound",
    "maodebigby" to "arcanehand",
    "maoarcana" to "arcanehand",
    "peledearvore" to "barkskin",
    "pelecasca" to "barkskin",
    "paralisarpessoa" to "holdperson",
    "imobilizarpessoa" to "holdperson",
    "paralisarmonstro" to "holdmonster",
    "imobilizarmonstro" to "holdmonster",
    "destruicaoradiante" to "shiningsmite",
    "golpebrilhante" to "shiningsmite",
    "destruicaocauterizante" to "searingsmite",
    "golpeabrasador" to "searingsmite",
    "aprimorarhabilidade" to "enhanceability",
    "aprimoraratributo" to "enhanceability",
    "convocarmontaria" to "findsteed",
    "encontrarmontaria" to "findsteed",
    "similaridade" to "seeming",
    "aparencia" to "seeming",
    "raioguiador" to "guidingbolt",
    "raioguia" to "guidingbolt",
    "raioardente" to "scorchingray",
    "raioescaldante" to "scorchingray",
    "despedacar" to "shatter",
    "estilhacar" to "shatter",
    "reencarnar" to "reincarnate",
    "reencarnacao" to "reincarnate",
    "circulodeteletransporte" to "teleportationcircle",
    "circulodeteleporte" to "teleportationcircle",
    "andarnaagua" to "waterwalk",
    "caminharsobreasaguas" to "waterwalk",
    "aceleracao" to "haste",
    "celeridade" to "haste",
    "velocidade" to "haste",
    "doencaplena" to "harm",
    "ferir" to "harm",
    "metamorfoseverdadeira" to "truepolymorph",
    "polimorfiaverdadeira" to "truepolymorph",
    "polimorfiatotal" to "truepolymorph",
    "teletransporteporarvores" to "transportviaplants",
    "transporteviaplantas" to "transportviaplants",
    "golpeconstritor" to "ensnaringstrike",
    "golpeenredador" to "ensnaringstrike",
    "oracaocurativa" to "prayerofhealing",
    "precedecura" to "prayerofhealing",
    "esferacongelante" to "freezingsphere",
    "esferacongelantedeotiluke" to "freezingsphere",
    "peledepedra" to "stoneskin",
    "pelerocha" to "stoneskin",
    "escudoardente" to "fireshield",
    "escudodefogo" to "fireshield",
    "tempestadeglacial" to "icestorm",
    "tempestadedegelo" to "icestorm",
    "linguas" to "tongues",
    "idiomas" to "tongues",
    "vitalidadevazia" to "falselife",
    "vitalidadefalsa" to "falselife",
    "toquearrepiante" to "chilltouch",
    "toquenecrotico" to "chilltouch",
    "zombariaviciosa" to "viciousmockery",
    "zombariaperversa" to "viciousmockery",
    "estabilizar" to "sparethedying",
    "acudirosmoribundos" to "sparethedying",
    "pouparosmoribundos" to "sparethedying",
    "ampliarplantas" to "plantgrowth",
    "crescimentodeplantas" to "plantgrowth",
    "criarcomidaeagua" to "createfoodandwater",
    "criaralimentos" to "createfoodandwater",
    "criaralimentoseagua" to "createfoodandwater",
    "maldicao" to "bestowcurse",
    "rogarmaldicao" to "bestowcurse",
    "raionauseante" to "rayofsickness",
    "raiodeenjoo" to "rayofsickness",
    "maosmagicas" to "magehand",
    "maomagica" to "magehand",
    "passonebuloso" to "mistystep",
    "passodenevoa" to "mistystep",
    "escudo" to "shield",
    "escudoarcano" to "shield",
    "nevasca" to "sleetstorm",
    "tempestadedegranizo" to "sleetstorm",
    "palavradepoderatordoar" to "powerwordstun",
    "muralhadefogo" to "walloffire",
    "parededefogo" to "walloffire",
    // Traduções alternativas reconhecidas na biblioteca.
    "aumentarhabilidade" to "enhanceability",
    "bocaencantada" to "magicmouth",
    "bocamagica" to "magicmouth",
    "clavamagica" to "shillelagh",
    "bordaomagico" to "shillelagh",
    "bordaomistico" to "shillelagh",
    "desventura" to "bane",
    "perdicao" to "bane",
    "faroldeesperanca" to "beaconofhope",
    "sinaldeesperanca" to "beaconofhope",
    "visaonoescuro" to "darkvision",
    "visaonoturna" to "darkvision",
    "definhamentohorrendodeabidalzim" to "abidalzimshorridwilting",
    "absorverelementos" to "absorbelements",
    "chamaescaldantedeaganazzar" to "aganazzarsscorcher",
    "vinculobestial" to "beastbond",
    "ossosdaterra" to "bonesoftheearth",
    "catapulta" to "catapult",
    "sestamagica" to "catnap",
    "causarmedo" to "causefear",
    "cerimonia" to "ceremony",
    "raiodocaos" to "chaosbolt",
    "enfeiticarmonstro" to "charmmonster",
    "controlarchamas" to "controlflames",
    "controlarventos" to "controlwinds",
    "criarfogueira" to "createbonfire",
    "criarhomunculo" to "createhomunculus",
    "coroaestelar" to "crownofstars",
    "dancamacabra" to "dansemacabre",
    "aurora" to "dawn",
    "bosquedruidico" to "druidgrove",
    "demoniodapoeira" to "dustdevil",
    "tremorterrestre" to "earthtremor",
    "prenderaterra" to "earthbind",
    "flageloelemental" to "elementalbane",
    "inimigosportodaparte" to "enemiesabound",
    "drenarvitalidade" to "enervation",
    "terraemerupcao" to "eruptingearth",
    "passodistante" to "farstep",
    "encontrarmontariasuperior" to "findgreatersteed",
    "flechasflamejantes" to "flamearrows",
    "mordidagelida" to "frostbite",
    "guardiaodanatureza" to "guardianofnature",
    "rajada" to "gust",
    "espiritocurativo" to "healingspirit",
    "armasagrada" to "holyweapon",
    "facadegelo" to "iceknife",
    "dragaoilusorio" to "illusorydragon",
    "imolacao" to "immolation",
    "convocacaoinfernal" to "infernalcalling",
    "infestacao" to "infestation",
    "investiduradaschamas" to "investitureofflame",
    "investiduradogelo" to "investitureofice",
    "investiduradapedra" to "investitureofstone",
    "investiduradovento" to "investitureofwind",
    "invulnerabilidade" to "invulnerability",
    "transferenciadevida" to "lifetransference",
    "escuridaoenlouquecedora" to "maddeningdarkness",
    "vorticeaquatico" to "maelstrom",
    "pedramagica" to "magicstone",
    "metamorfoseemmassa" to "masspolymorph",
    "apertoterrestredemaximilian" to "maximiliansearthengrasp",
    "meteorosminusculosdemelf" to "melfsminutemeteors",
    "prisaomental" to "mentalprison",
    "fortalezaimponente" to "mightyfortress",
    "espinhomental" to "mindspike",
    "moldarterra" to "moldearth",
    "inundacaodeenergianegativa" to "negativeenergyflood",
    "palavradepoderdor" to "powerwordpain",
    "selvageriaprimitiva" to "primalsavagery",
    "protecaoprimordial" to "primordialward",
    "gritopsiquico" to "psychicscream",
    "pirotecnia" to "pyrotechnics",
    "dispersar" to "scatter",
    "laminasombria" to "shadowblade",
    "sombrademoil" to "shadowofmoil",
    "moldaragua" to "shapewater",
    "radiacaonauseante" to "sickeningradiance",
    "aprimorarpericia" to "skillempowerment",
    "escritaceleste" to "skywrite",
    "armadilha" to "snare",
    "enxamedebolasdenevedesnilloc" to "snillocssnowballswarm",
    "carceredaalma" to "soulcage",
    "golpedoventodeaco" to "steelwindstrike",
    "esferatempestuosa" to "stormsphere",
    "invocardemoniomaior" to "summongreaterdemon",
    "invocardemoniosmenores" to "summonlesserdemons",
    "estaticasinaptica" to "synapticstatic",
    "templodosdeuses" to "templeofthegods",
    "transformacaodetenser" to "tenserstransformation",
    "passotrovejante" to "thunderstep",
    "estourotrovejante" to "thunderclap",
    "ondademare" to "tidalwave",
    "servominusculo" to "tinyservant",
    "toquedosmortos" to "tollthedead",
    "transmutarrocha" to "transmuterock",
    "esferavitriolica" to "vitriolicsphere",
    "muralhadeluz" to "walloflight",
    "muralhadeareia" to "wallofsand",
    "muralhadeagua" to "wallofwater",
    "ventoprotetor" to "wardingwind",
    "esferaaquatica" to "waterysphere",
    "redemoinho" to "whirlwind",
    "palavraradiante" to "wordofradiance",
    "iradanatureza" to "wrathofnature",
    "golpedezefiro" to "zephyrstrike",
    "laminadodesastre" to "bladeofdisaster",
    "laminatrovejante" to "boomingblade",
    "sonhodoveuazul" to "dreamoftheblueveil",
    "laminadechamaverde" to "greenflameblade",
    "fortalezaintelectual" to "intellectfortress",
    "iscarelampejante" to "lightninglure",
    "farpasmentais" to "mindsliver",
    "sudarioespiritual" to "spiritshroud",
    "invocaraberracao" to "summonaberration",
    "invocarfera" to "summonbeast",
    "invocarcelestial" to "summoncelestial",
    "invocarconstruto" to "summonconstruct",
    "invocarelemental" to "summonelemental",
    "invocarfeerico" to "summonfey",
    "invocarinfero" to "summonfiend",
    "invocarcriaturadassombras" to "summonshadowspawn",
    "invocarmortovivo" to "summonundead",
    "explosaodeespadas" to "swordburst",
    "misturacausticadetasha" to "tashascausticbrew",
    "chicotementaldetasha" to "tashasmindwhip",
    "disfarcesobrenaturaldetasha" to "tashasotherworldlyguise",
    "estrelanegra" to "darkstar",
    "favordafortuna" to "fortunesfavor",
    "dadivadaalacridade" to "giftofalacrity",
    "fissuragravitacional" to "gravityfissure",
    "sumidourogravitacional" to "gravitysinkhole",
    "objetoimovel" to "immovableobject",
    "ampliargravidade" to "magnifygravity",
    "ondapulsante" to "pulsewave",
    "vaziovoraz" to "ravenousvoid",
    "rupturadarealidade" to "realitybreak",
    "ferroadadebilitante" to "sappingsting",
    "desviotemporal" to "temporalshunt",
    "vinculoessencial" to "tetheressence",
    "devastacaotemporal" to "timeravage",
    "bolsodimensional" to "wristpocket",
    "passadadeashardalon" to "ashardalonsstride",
    "transformacaodraconica" to "draconictransformation",
    "escudodeplatinadefizban" to "fizbansplatinumshield",
    "travessuradenathair" to "nathairsmischief",
    "lancapsiquicaderaulothim" to "raulothimspsychiclance",
    "gelorestritivoderime" to "rimesbindingice",
    "invocarespiritodraconico" to "summondraconicspirit",
    "codificarpensamentos" to "encodethoughts",
    "distorcervalor" to "distortvalue",
    "amigosrapidos" to "fastfriends",
    "domdalabia" to "giftofgab",
    "incitarganancia" to "incitegreed",
    "moedabrilhantedejim" to "jimsglowingcoin",
    "missilmagicodejim" to "jimsmagicmissile",
    "discursomotivacional" to "motivationalspeech",
    "bolhadear" to "airbubble",
    "criarlemedenavegacao" to "createspelljamminghelm",
    "antagonizar" to "antagonize",
    "espiritodamorte" to "spiritofdeath",
    "lequedecartas" to "sprayofcards",
    "conhecimentoemprestado" to "borrowedknowledge",
    "passocinetico" to "kineticjaunt",
    "farpasprateadas" to "silverybarbs",
    "distorcaodevortice" to "vortexwarp",
    "murchareflorescer" to "witherandbloom",
    "criarmagen" to "createmagen",
    "dedosgelidos" to "frostfingers",
    "bandodefamiliares" to "flockoffamiliars",
    "mensageirovelozdegalder" to "galdersspeedycourier",
    "torredegalder" to "galderstower",
    "selodeportal" to "gateseal",
    "sentirportais" to "warpsense",
    "auradeevasao" to "auraofevasion",
    "familiardebatalha" to "battlefamiliar",
    "detonar" to "detonate",
    "melodiadisruptiva" to "disruptivetune",
    "distanciadistorcida" to "distorteddistance",
    "campodeduelo" to "duelingground",
    "espelhosfascinantes" to "entrancingmirrors",
    "explosaosupurante" to "festeringblast",
    "percepcaofraturada" to "fracturedawareness",
    "solosepulcral" to "graveground",
    "visaodopassado" to "hindsight",
    "instilarduvida" to "inflictdoubt",
    "corpodeferro" to "ironbody",
    "anelrelampejante" to "lightningring",
    "momentodepresciencia" to "momentofprescience",
    "lucubracaodemordenkainen" to "mordenkainenslucubration",
    "recomporodestino" to "reweavefate",
    "lanternaespiritual" to "spiritlantern",
    "invocardinossauro" to "summondinosaur",
    "invocarplanta" to "summonplant",
    "fixar" to "transfix",
    "passosincertos" to "uncertainfooting",
    "visaodaseraspassageiras" to "visionofelapsingeons",
    "lamentodabanshee" to "wailofthebanshee",
    "ondasdeexaustao" to "wavesofexhaustion",
    "zonadeamabilidade" to "zoneofamicability",
    "mantolunardealustriel" to "alustrielsmooncloak",
    "retaliacao" to "backlash",
    "escudocacofonico" to "cacophonicshield",
    "conjurarconstrutos" to "conjureconstructs",
    "armaduradamorte" to "deatharmor",
    "homunculosprestativosdederyan" to "deryanshelpfulhomunculi",
    "cantofunebre" to "dirge",
    "maredaruina" to "doomtide",
    "esferasradiantesdeelminster" to "elminsterseffulgentspheres",
    "evasaodeelminster" to "elminsterselusion",
    "estrelasagradademystra" to "holystarofmystra",
    "lancaprateadadelaeral" to "laeralssilverlance",
    "sinostodweomerodesimbul" to "simbulssynostodweomer",
    "infusaoelementaldesongal" to "songalselementalsuffusion",
    "claraodefogomagico" to "spellfireflare",
    "tempestadedefogomagico" to "spellfirestorm",
    "viboradesylune" to "sylunesviper",
    "afastamento" to "wardaway",
    "servohomunculo" to "homunculusservant"
)

private fun spellIdentityKey(spell: LibrarySpell): String {
    val normalized = normalizedSpellName(spell.name)
    return spellIdentityAliases[normalized] ?: normalized
}

// An entry created by the user must never be hidden by an official spell with the same name.
// These two Power Word Pain records are source-specific variants with different durations.
private val independentSpellVariantIds = setOf(
    // Arcana Unleashed carries updated 2024 versions of spells from earlier supplements.
    "supp-xge-enervation", "supp-au-enervation",
    "supp-xge-illusorydragon", "supp-au-illusorydragon",
    "supp-xge-negativeenergyflood", "supp-au-negativeenergyflood",
    "supp-xge-powerwordpain", "supp-au-powerwordpain",
    "supp-scc-witherandbloom", "supp-au-witherandbloom"
)

private fun spellDeduplicationKey(spell: LibrarySpell): String {
    val origin = if (spell.custom) "custom:" else "official:"
    val identity = spellIdentityKey(spell)
    return origin + identity +
        if (spell.id in independentSpellVariantIds) ":${spell.id}" else ""
}

private fun deduplicateSpellEntries(
    spells: List<LibrarySpell>
): List<LibrarySpell> =
    spells.groupBy { spellDeduplicationKey(it) }.values.map { group ->
        val ranked = group.sortedByDescending { spell ->
            listOf(spell.areaOfEffect, spell.damageOrHealing, spell.savingThrow,
                spell.attack, spell.mechanics, spell.higherLevels)
                .count { !it.isNullOrBlank() } * 1000 + spell.description.length
        }
        // FRHOF republishes Blade of Disaster with the 2024 rules.
        // Prefer that record so the older Tasha mechanics are not merged into it.
        val preferredEdition = group.firstOrNull { it.id == "supp-frhof-bladeofdisaster" }
        val best = preferredEdition ?: ranked.first()
        fun richer(select: (LibrarySpell) -> String?): String? =
            group.mapNotNull(select).filter { it.isNotBlank() }.maxByOrNull { it.length }
        best.copy(
            source = preferredEdition?.source ?: group.map { it.source }.distinct().joinToString("; "),
            description = preferredEdition?.description ?: richer { it.description } ?: best.description,
            areaOfEffect = preferredEdition?.areaOfEffect ?: richer { it.areaOfEffect },
            damageOrHealing = preferredEdition?.damageOrHealing ?: richer { it.damageOrHealing },
            savingThrow = preferredEdition?.savingThrow ?: richer { it.savingThrow },
            attack = preferredEdition?.attack ?: richer { it.attack },
            mechanics = preferredEdition?.mechanics ?: richer { it.mechanics },
            higherLevels = preferredEdition?.higherLevels ?: richer { it.higherLevels },
            ritual = group.any { it.ritual }
        )
    }


private fun librarySpellSlugSet(value: String): Set<String> =
    value.trim().split(Regex("\\s+")).filter { it.isNotBlank() }.toSet()

private val xgeClassSpellSlugs = linkedMapOf(
    "Artífice" to librarySpellSlugSet("catapult catnap"),
    "Bardo" to librarySpellSlugSet("thunderclap earthtremor pyrotechnics skywrite wardingwind catnap enemiesabound charmmonster skillempowerment synapticstatic masspolymorph psychicscream"),
    "Clérigo" to librarySpellSlugSet("tollthedead wordofradiance ceremony lifetransference dawn holyweapon templeofthegods"),
    "Druida" to librarySpellSlugSet("controlflames createbonfire frostbite gust infestation magicstone moldearth primalsavagery shapewater thunderclap absorbelements beastbond earthtremor iceknife snare dustdevil earthbind healingspirit skywrite wardingwind eruptingearth flamearrows tidalwave wallofwater charmmonster elementalbane guardianofnature waterysphere controlwinds maelstrom transmuterock wrathofnature bonesoftheearth druidgrove investitureofflame investitureofice investitureofstone investitureofwind primordialward whirlwind"),
    "Paladino" to librarySpellSlugSet("ceremony findgreatersteed holyweapon"),
    "Patrulheiro" to librarySpellSlugSet("absorbelements beastbond snare zephyrstrike healingspirit flamearrows guardianofnature steelwindstrike wrathofnature"),
    "Feiticeiro" to librarySpellSlugSet("controlflames createbonfire frostbite gust infestation moldearth shapewater thunderclap absorbelements catapult chaosbolt earthtremor iceknife aganazzarsscorcher dustdevil earthbind maximiliansearthengrasp mindspike pyrotechnics shadowblade snillocssnowballswarm wardingwind catnap enemiesabound eruptingearth flamearrows melfsminutemeteors thunderstep tidalwave wallofwater charmmonster sickeningradiance stormsphere vitriolicsphere waterysphere controlwinds enervation farstep immolation skillempowerment synapticstatic walloflight investitureofflame investitureofice investitureofstone investitureofwind mentalprison scatter crownofstars powerwordpain whirlwind abidalzimshorridwilting masspolymorph psychicscream"),
    "Bruxo" to librarySpellSlugSet("createbonfire frostbite infestation magicstone thunderclap tollthedead causefear earthbind mindspike shadowblade enemiesabound thunderstep summonlesserdemons charmmonster elementalbane shadowofmoil sickeningradiance summongreaterdemon dansemacabre enervation farstep infernalcalling negativeenergyflood synapticstatic walloflight investitureofflame investitureofice investitureofstone investitureofwind mentalprison scatter soulcage crownofstars powerwordpain maddeningdarkness psychicscream"),
    "Mago" to librarySpellSlugSet("controlflames createbonfire frostbite gust infestation moldearth shapewater thunderclap tollthedead absorbelements catapult causefear earthtremor iceknife snare aganazzarsscorcher dustdevil earthbind maximiliansearthengrasp mindspike pyrotechnics shadowblade skywrite snillocssnowballswarm wardingwind catnap enemiesabound eruptingearth flamearrows lifetransference melfsminutemeteors summonlesserdemons thunderstep tidalwave tinyservant wallofsand wallofwater charmmonster elementalbane sickeningradiance stormsphere summongreaterdemon vitriolicsphere waterysphere controlwinds dansemacabre dawn enervation farstep immolation infernalcalling negativeenergyflood skillempowerment steelwindstrike synapticstatic createhomunculus investitureofflame investitureofice investitureofstone investitureofwind mentalprison scatter soulcage tenserstransformation crownofstars powerwordpain whirlwind abidalzimshorridwilting illusorydragon maddeningdarkness mightyfortress invulnerability masspolymorph psychicscream")
)

private val supplementClassOverrides = mapOf(
    // Tasha's Cauldron of Everything
    "supp-tce-bladeofdisaster" to "Feiticeiro, Bruxo, Mago",
    "supp-tce-boomingblade" to "Artífice, Feiticeiro, Bruxo, Mago",
    "supp-tce-dreamoftheblueveil" to "Bardo, Feiticeiro, Bruxo, Mago",
    "supp-tce-greenflameblade" to "Artífice, Feiticeiro, Bruxo, Mago",
    "supp-tce-intellectfortress" to "Artífice, Bardo, Feiticeiro, Bruxo, Mago",
    "supp-tce-lightninglure" to "Artífice, Feiticeiro, Bruxo, Mago",
    "supp-tce-mindsliver" to "Feiticeiro, Bruxo, Mago",
    "supp-tce-spiritshroud" to "Clérigo, Paladino, Bruxo, Mago",
    "supp-tce-summonaberration" to "Bruxo, Mago",
    "supp-tce-summonbeast" to "Druida, Patrulheiro",
    "supp-tce-summoncelestial" to "Clérigo, Paladino",
    "supp-tce-summonconstruct" to "Artífice, Mago",
    "supp-tce-summonelemental" to "Druida, Patrulheiro, Mago, Bruxo (Patrono Abissal; somente forma Água)",
    "supp-tce-summonfey" to "Druida, Patrulheiro, Bruxo, Mago",
    "supp-tce-summonfiend" to "Bruxo, Mago",
    "supp-tce-summonshadowspawn" to "Bruxo, Mago",
    "supp-tce-summonundead" to "Bruxo, Mago",
    "supp-tce-swordburst" to "Artífice, Feiticeiro, Bruxo, Mago",
    "supp-tce-tashascausticbrew" to "Artífice, Feiticeiro, Mago",
    "supp-tce-tashasmindwhip" to "Feiticeiro, Mago",
    "supp-tce-tashasotherworldlyguise" to "Feiticeiro, Bruxo, Mago",

    // Paladin additions from the 2014 rules and Tasha's expanded class list.
    // These spells already exist in the 2014 catalog; only their class metadata was incomplete.
    "5e-detectar-veneno-doenca" to "Clérigo, Druida, Paladino, Patrulheiro",
    "5e-localizar-objeto" to "Bardo, Clérigo, Druida, Paladino, Patrulheiro, Mago",
    "5e-prece-cura" to "Clérigo, Paladino",
    "5e-repouso-gentil" to "Clérigo, Paladino, Mago",
    "5e-vinculo-protetor" to "Clérigo, Paladino",
    "5e-protecao-veneno" to "Clérigo, Druida, Paladino, Patrulheiro",
    "5e-luz-dia" to "Clérigo, Druida, Paladino, Patrulheiro",

    // Explorer's Guide to Wildemount. Dunamancy is normally a wizard discipline;
    // access for other spellcasters requires the DM's approval.
    "supp-egw-darkstar" to "Mago (Graviturgista; outras classes com aprovação do Mestre)",
    "supp-egw-fortunesfavor" to "Mago (Cronurgista ou Graviturgista; outras classes com aprovação do Mestre)",
    "supp-egw-giftofalacrity" to "Mago (Cronurgista; outras classes com aprovação do Mestre)",
    "supp-egw-gravityfissure" to "Mago (Graviturgista; outras classes com aprovação do Mestre)",
    "supp-egw-gravitysinkhole" to "Mago (Graviturgista; outras classes com aprovação do Mestre)",
    "supp-egw-immovableobject" to "Mago (Graviturgista; outras classes com aprovação do Mestre)",
    "supp-egw-magnifygravity" to "Mago (Graviturgista; outras classes com aprovação do Mestre)",
    "supp-egw-pulsewave" to "Mago (Cronurgista ou Graviturgista; outras classes com aprovação do Mestre)",
    "supp-egw-ravenousvoid" to "Mago (Graviturgista; outras classes com aprovação do Mestre)",
    "supp-egw-realitybreak" to "Mago (Cronurgista; outras classes com aprovação do Mestre)",
    "supp-egw-sappingsting" to "Mago (Cronurgista ou Graviturgista; outras classes com aprovação do Mestre)",
    "supp-egw-temporalshunt" to "Mago (Cronurgista; outras classes com aprovação do Mestre)",
    "supp-egw-tetheressence" to "Mago (Cronurgista ou Graviturgista; outras classes com aprovação do Mestre)",
    "supp-egw-timeravage" to "Mago (Cronurgista; outras classes com aprovação do Mestre)",
    "supp-egw-wristpocket" to "Mago (Cronurgista ou Graviturgista; outras classes com aprovação do Mestre)",

    // Fizban's Treasury of Dragons
    "supp-ftd-ashardalonsstride" to "Artífice, Patrulheiro, Feiticeiro, Mago",
    "supp-ftd-draconictransformation" to "Druida, Feiticeiro, Mago",
    "supp-ftd-fizbansplatinumshield" to "Feiticeiro, Mago",
    "supp-ftd-nathairsmischief" to "Bardo, Feiticeiro, Mago",
    "supp-ftd-raulothimspsychiclance" to "Bardo, Feiticeiro, Bruxo, Mago",
    "supp-ftd-rimesbindingice" to "Feiticeiro, Mago",
    "supp-ftd-summondraconicspirit" to "Druida, Feiticeiro, Mago",

    // Guildmasters' Guide to Ravnica. The source gives this to the Dimir Operative background.
    "supp-ggr-encodethoughts" to "Antecedente Agente Dimir (com característica de Conjuração ou Magia de Pacto)",

    // Acquisitions Incorporated
    "supp-ai-distortvalue" to "Bardo, Feiticeiro, Bruxo, Mago",
    "supp-ai-fastfriends" to "Bardo, Clérigo, Mago",
    "supp-ai-giftofgab" to "Bardo, Mago",
    "supp-ai-incitegreed" to "Clérigo, Feiticeiro, Bruxo, Mago",
    "supp-ai-jimsglowingcoin" to "Mago",
    "supp-ai-jimsmagicmissile" to "Mago",
    "supp-ai-motivationalspeech" to "Bardo, Clérigo",

    // Astral Adventurer's Guide
    "supp-aag-airbubble" to "Artífice, Druida, Patrulheiro, Feiticeiro, Mago",
    "supp-aag-createspelljamminghelm" to "Artífice, Mago",

    // The Book of Many Things
    "supp-bmt-antagonize" to "Bardo, Feiticeiro, Bruxo, Mago",
    "supp-bmt-spiritofdeath" to "Feiticeiro, Bruxo, Mago",
    "supp-bmt-sprayofcards" to "Bardo, Feiticeiro, Bruxo, Mago",

    // Strixhaven: A Curriculum of Chaos
    "supp-scc-borrowedknowledge" to "Bardo, Clérigo, Bruxo, Mago",
    "supp-scc-kineticjaunt" to "Artífice, Bardo, Feiticeiro, Mago",
    "supp-scc-silverybarbs" to "Bardo, Feiticeiro, Mago",
    "supp-scc-vortexwarp" to "Artífice, Feiticeiro, Mago",
    "supp-scc-witherandbloom" to "Druida, Feiticeiro, Mago",

    // Icewind Dale: Rime of the Frostmaiden and Lost Laboratory of Kwalish
    "supp-idrotf-createmagen" to "Mago",
    "supp-idrotf-frostfingers" to "Mago",
    "supp-llk-flockoffamiliars" to "Bruxo, Mago",
    "supp-llk-galdersspeedycourier" to "Bruxo, Mago",
    "supp-llk-galderstower" to "Mago",

    // Planescape: Adventures in the Multiverse
    "supp-sato-gateseal" to "Feiticeiro, Bruxo, Mago",
    "supp-sato-warpsense" to "Feiticeiro, Bruxo, Mago",

    // Arcana Unleashed (2026)
    "supp-au-auraofevasion" to "Feiticeiro, Bruxo, Mago",
    "supp-au-battlefamiliar" to "Druida, Bruxo, Mago",
    "supp-au-catnap" to "Artífice, Bardo, Feiticeiro, Mago",
    "supp-au-detonate" to "Feiticeiro, Bruxo, Mago",
    "supp-au-disruptivetune" to "Bardo, Feiticeiro, Mago",
    "supp-au-distorteddistance" to "Artífice, Bardo, Bruxo, Mago",
    "supp-au-duelingground" to "Artífice, Bardo, Clérigo, Druida, Paladino, Patrulheiro, Feiticeiro, Bruxo, Mago",
    "supp-au-enervation" to "Feiticeiro, Bruxo, Mago",
    "supp-au-entrancingmirrors" to "Bardo, Feiticeiro, Bruxo, Mago",
    "supp-au-festeringblast" to "Druida, Feiticeiro, Bruxo, Mago",
    "supp-au-fracturedawareness" to "Bardo, Feiticeiro, Bruxo, Mago",
    "supp-au-graveground" to "Clérigo, Bruxo, Mago",
    "supp-au-hindsight" to "Mago",
    "supp-au-illusorydragon" to "Mago",
    "supp-au-inflictdoubt" to "Bardo, Feiticeiro, Bruxo, Mago",
    "supp-au-invulnerability" to "Mago",
    "supp-au-ironbody" to "Feiticeiro, Bruxo, Mago",
    "supp-au-lightningring" to "Druida, Feiticeiro, Bruxo, Mago",
    "supp-au-momentofprescience" to "Mago",
    "supp-au-mordenkainenslucubration" to "Mago",
    "supp-au-negativeenergyflood" to "Bruxo, Mago",
    "supp-au-powerwordpain" to "Bardo, Feiticeiro, Bruxo, Mago",
    "supp-au-reweavefate" to "Bardo, Clérigo, Bruxo, Mago",
    "supp-au-spiritlantern" to "Artífice, Clérigo, Bruxo, Mago",
    "supp-au-summondinosaur" to "Druida",
    "supp-au-summonplant" to "Druida, Patrulheiro",
    "supp-au-transfix" to "Bardo, Bruxo, Mago",
    "supp-au-uncertainfooting" to "Artífice, Bardo, Bruxo, Mago",
    "supp-au-visionofelapsingeons" to "Bardo, Feiticeiro, Bruxo, Mago",
    "supp-au-wailofthebanshee" to "Feiticeiro, Bruxo, Mago",
    "supp-au-wavesofexhaustion" to "Feiticeiro, Bruxo, Mago",
    "supp-au-witherandbloom" to "Druida, Feiticeiro, Mago",
    "supp-au-zoneofamicability" to "Bardo, Bruxo",

    // Forgotten Realms: Heroes of Faerûn (2025)
    "supp-frhof-alustrielsmooncloak" to "Bardo, Druida, Patrulheiro, Mago",
    "supp-frhof-backlash" to "Bardo, Feiticeiro, Bruxo, Mago",
    "supp-frhof-bladeofdisaster" to "Feiticeiro, Bruxo, Mago",
    "supp-frhof-cacophonicshield" to "Bardo, Feiticeiro, Mago",
    "supp-frhof-conjureconstructs" to "Mago",
    "supp-frhof-deatharmor" to "Feiticeiro, Mago",
    "supp-frhof-deryanshelpfulhomunculi" to "Clérigo, Mago",
    "supp-frhof-dirge" to "Bardo, Clérigo",
    "supp-frhof-doomtide" to "Bardo, Clérigo, Bruxo",
    "supp-frhof-elminsterseffulgentspheres" to "Druida, Feiticeiro, Mago",
    "supp-frhof-elminsterselusion" to "Mago",
    "supp-frhof-holystarofmystra" to "Clérigo, Mago",
    "supp-frhof-laeralssilverlance" to "Clérigo, Feiticeiro, Mago",
    "supp-frhof-simbulssynostodweomer" to "Feiticeiro, Mago",
    "supp-frhof-songalselementalsuffusion" to "Druida, Feiticeiro, Mago",
    "supp-frhof-spellfireflare" to "Feiticeiro, Mago",
    "supp-frhof-spellfirestorm" to "Feiticeiro, Mago",
    "supp-frhof-sylunesviper" to "Druida, Mago",
    "supp-frhof-wardaway" to "Bardo, Clérigo, Paladino, Mago",

    // Eberron: Forge of the Artificer (2025)
    "supp-efa-homunculusservant" to "Artífice"
)

private val verifiedSupplementComponents = mapOf(
    "supp-xge-catnap" to "S, M (uma pitada de areia)",
    "supp-au-catnap" to "S, M (uma pitada de areia)",
    // Xanathar's Guide to Everything — requisitos materiais específicos.
    "supp-xge-abidalzimshorridwilting" to "V, S, M (um pedaço de esponja)",
    "supp-xge-aganazzarsscorcher" to "V, S, M (uma escama de dragão vermelho)",
    "supp-xge-beastbond" to "V, S, M (um pouco de pelo enrolado em tecido)",
    "supp-xge-ceremony" to "V, S, M (25 PO em prata em pó, consumidos pela magia)",
    "supp-xge-createhomunculus" to "V, S, M (argila, cinzas e raiz de mandrágora, consumidos; punhal cravejado de joias de pelo menos 1.000 PO)",
    "supp-xge-dawn" to "V, S, M (um pingente em forma de sol radiante de pelo menos 100 PO)",
    "supp-xge-druidgrove" to "V, S, M (visco colhido com foice dourada sob a luz da lua cheia, consumido pela magia)",
    "supp-xge-dustdevil" to "V, S, M (uma pitada de poeira)",
    "supp-xge-eruptingearth" to "V, S, M (um pedaço de obsidiana)",
    "supp-xge-infernalcalling" to "V, S, M (um rubi de pelo menos 999 PO)",
    "supp-xge-infestation" to "V, S, M (uma pulga viva)",
    "supp-xge-invulnerability" to "V, S, M (um pequeno pedaço de adamantina de pelo menos 500 PO, consumido)",
    "supp-xge-maelstrom" to "V, S, M (papel ou folha em forma de funil)",
    "supp-xge-masspolymorph" to "V, S, M (um casulo de lagarta)",
    "supp-xge-maximiliansearthengrasp" to "V, S, M (uma miniatura de mão esculpida em argila)",
    "supp-xge-melfsminutemeteors" to "V, S, M (salitre, enxofre e alcatrão de pinho moldados em uma conta)",
    "supp-xge-mightyfortress" to "V, S, M (um diamante de pelo menos 500 PO, consumido)",
    "supp-xge-shadowofmoil" to "V, S, M (um globo ocular de morto-vivo engastado em gema de pelo menos 150 PO)",
    "supp-xge-snillocssnowballswarm" to "V, S, M (um pedaço de gelo ou uma pequena lasca de rocha branca)",
    "supp-xge-soulcage" to "V, S, M (uma pequena gaiola de prata de 100 PO)",
    "supp-xge-summongreaterdemon" to "V, S, M (um frasco de sangue de humanoide morto nas últimas 24 horas)",
    "supp-xge-summonlesserdemons" to "V, S, M (um frasco de sangue de humanoide morto nas últimas 24 horas)",
    "supp-xge-templeofthegods" to "V, S, M (um símbolo sagrado de pelo menos 5 PO)",
    "supp-xge-tenserstransformation" to "V, S, M (alguns pelos de um touro)",
    "supp-xge-tidalwave" to "V, S, M (uma gota de água)",
    "supp-xge-transmuterock" to "V, S, M (argila e água)",
    "supp-xge-vitriolicsphere" to "V, S, M (uma gota de bile de lesma gigante)",
    "supp-xge-walloflight" to "V, S, M (um espelho de mão)",
    "supp-xge-wallofsand" to "V, S, M (um punhado de areia)",
    "supp-xge-wallofwater" to "V, S, M (uma gota de água)",
    "supp-xge-waterysphere" to "V, S, M (uma gotícula de água)",
    "supp-tce-dreamoftheblueveil" to "V, S, M (um item mágico ou uma criatura voluntária originária do mundo de destino)",
    "supp-tce-summonaberration" to "V, S, M (um tentáculo em conserva e um globo ocular em frasco incrustado de platina de pelo menos 400 PO)",
    "supp-tce-summonbeast" to "V, S, M (uma pena, um tufo de pelo e uma cauda de peixe dentro de uma bolota dourada de pelo menos 200 PO)",
    "supp-tce-summoncelestial" to "V, S, M (um relicário de ouro de pelo menos 500 PO)",
    "supp-tce-summonconstruct" to "V, S, M (uma caixa ornamentada de pedra e metal de pelo menos 400 PO)",
    "supp-tce-summonelemental" to "V, S, M (ar, uma pedra, cinzas e água dentro de um frasco com incrustações de ouro de pelo menos 400 PO)",
    "supp-tce-summonfey" to "V, S, M (uma flor dourada de pelo menos 300 PO)",
    "supp-tce-summonfiend" to "V, S, M (sangue de humanoide dentro de um frasco de rubi de pelo menos 600 PO)",
    "supp-tce-summonshadowspawn" to "V, S, M (lágrimas dentro de um frasco de cristal de pelo menos 300 PO)",
    "supp-tce-summonundead" to "V, S, M (um crânio dourado de pelo menos 300 PO)",
    "supp-tce-tashascausticbrew" to "V, S, M (um pouco de comida estragada)",
    "supp-tce-tashasotherworldlyguise" to "V, S, M (um objeto gravado com um símbolo dos Planos Exteriores, de pelo menos 500 PO)",
    "supp-egw-darkstar" to "V, S, M (um fragmento de ônix e uma gota do sangue do conjurador, ambos consumidos)",
    "supp-egw-fortunesfavor" to "V, S, M (uma pérola branca de pelo menos 100 PO, consumida)",
    "supp-egw-gravityfissure" to "V, S, M (um punhado de limalha de ferro)",
    "supp-egw-gravitysinkhole" to "V, S, M (uma bolinha de gude preta)",
    "supp-egw-immovableobject" to "V, S, M (pó de ouro de pelo menos 25 PO, consumido)",
    "supp-egw-ravenousvoid" to "V, S, M (uma pequena estrela de ferro de nove pontas)",
    "supp-egw-realitybreak" to "V, S, M (um prisma de cristal)",
    "supp-egw-tetheressence" to "V, S, M (um carretel de cordão de platina de pelo menos 250 PO, consumido)",
    "supp-egw-timeravage" to "V, S, M (uma ampulheta preenchida com pó de diamante de pelo menos 5.000 PO, consumida)",
    "supp-ftd-draconictransformation" to "V, S, M (uma estatueta de dragão de pelo menos 500 PO)",
    "supp-ftd-fizbansplatinumshield" to "V, S, M (uma escama de dragão revestida de platina de pelo menos 500 PO)",
    "supp-ftd-summondraconicspirit" to "V, S, M (um objeto gravado com a imagem de um dragão, de pelo menos 500 PO)",
    "supp-ai-incitegreed" to "V, S, M (uma gema de pelo menos 50 PO)",
    "supp-aag-createspelljamminghelm" to "V, S, M (um bastão de cristal de pelo menos 5.000 PO, consumido)",
    "supp-scc-borrowedknowledge" to "V, S, M (um livro de pelo menos 25 PO)",
    "supp-idrotf-createmagen" to "V, S, M (um frasco de mercúrio de 500 PO e um boneco humano em tamanho real, ambos consumidos; uma haste de cristal intrincada de pelo menos 1.500 PO, não consumida)",
    "supp-sato-gateseal" to "V, S, M (uma chave de portal quebrada, consumida)",
    "supp-sato-warpsense" to "V, S, M (uma folha de videira-navalha)",
    "supp-bmt-antagonize" to "V, S, M (uma carta de baralho que represente um ladino)",
    "supp-bmt-spiritofdeath" to "V, S, M (uma carta de baralho dourada, de pelo menos 400 PO, que represente um avatar da Morte)",
    "supp-bmt-sprayofcards" to "V, S, M (um baralho de cartas)",
    "supp-scc-witherandbloom" to "V, S, M (uma videira murcha torcida em um laço)",
    "supp-llk-galderstower" to "V, S, M (um fragmento de pedra, madeira ou outro material de construção)",
    "supp-au-battlefamiliar" to "V, S, M (um diamante de pelo menos 25 PO)",
    "supp-au-detonate" to "V, S, M (um pedaço de isca)",
    "supp-au-duelingground" to "V, S, M (uma bandeira de seda de pelo menos 100 PO)",
    "supp-au-entrancingmirrors" to "V, S, M (um fragmento de espelho)",
    "supp-au-graveground" to "V, S, M (um punhado de terra de sepultura)",
    "supp-au-hindsight" to "V, S, M (uma pequena ampulheta de pelo menos 500 PO, consumida)",
    "supp-au-invulnerability" to "V, S, M (um pedaço de adamantina de pelo menos 500 PO, consumido)",
    "supp-au-ironbody" to "V, S, M (pó de diamante de pelo menos 250 PO, consumido)",
    "supp-au-lightningring" to "V, S, M (um pouco de pelo de animal e um anel de vidro)",
    "supp-au-spiritlantern" to "V, S, M (uma lanterna negra)",
    "supp-au-summondinosaur" to "V, S, M (uma escama polida de pelo menos 600 PO)",
    "supp-au-summonplant" to "V, S, M (ervas de pelo menos 500 PO)",
    "supp-au-uncertainfooting" to "V, S, M (uma lente distorcida)",
    "supp-au-wavesofexhaustion" to "V, S, M (um pedaço de carne seca)",
    "supp-frhof-alustrielsmooncloak" to "V, S, M (uma pedra-da-lua de pelo menos 50 PO)",
    "supp-frhof-conjureconstructs" to "V, S, M (uma engrenagem de latão)",
    "supp-frhof-deatharmor" to "V, S, M (um ônix de pelo menos 50 PO, consumido)",
    "supp-frhof-deryanshelpfulhomunculi" to "V, S, M (gemas pulverizadas de pelo menos 100 PO, consumidas, e um conjunto de Ferramentas de Artesão com que você tenha proficiência)",
    "supp-frhof-doomtide" to "V, S, M (fuligem e uma enguia seca; na conjuração como Magia de Círculo, também exige três pérolas negras de Pandemônio, consumidas)",
    "supp-frhof-elminsterseffulgentspheres" to "V, S, M (uma opala de pelo menos 1.000 PO)",
    "supp-frhof-laeralssilverlance" to "V, S, M (um alfinete de prata de pelo menos 250 PO)",
    "supp-frhof-songalselementalsuffusion" to "V, S, M (uma pérola de pelo menos 100 PO)",
    "supp-frhof-sylunesviper" to "V, S, M (uma presa de cobra)",
    "supp-frhof-wardaway" to "V, S, M (uma miniatura de mão feita de argila)",
    "supp-au-witherandbloom" to "V, S, M (uma videira murcha torcida em um laço)",
)

private val verifiedSupplementUpcasting = mapOf(
    // Xanathar's Guide to Everything
    "supp-xge-absorbelements" to "O dano adicional do próximo ataque corpo a corpo aumenta em 1d6 por espaço acima do 1º.",
    "supp-xge-aganazzarsscorcher" to "O dano de fogo aumenta em 1d8 por espaço acima do 2º.",
    "supp-xge-bonesoftheearth" to "A magia cria dois pilares adicionais por espaço acima do 6º.",
    "supp-xge-catapult" to "O peso máximo do objeto aumenta em aproximadamente 2,27 kg e o dano em 1d8 por espaço acima do 1º.",
    "supp-xge-catnap" to "Você pode afetar uma criatura voluntária adicional por espaço acima do 3º.",
    "supp-xge-causefear" to "Você pode escolher uma criatura adicional por espaço acima do 1º; os alvos devem ficar a até 9 m uns dos outros.",
    "supp-xge-chaosbolt" to "Cada alvo sofre 1d6 de dano adicional do tipo rolado por espaço acima do 1º.",
    "supp-xge-charmmonster" to "Você pode escolher uma criatura adicional por espaço acima do 4º; os alvos devem ficar a até 9 m uns dos outros.",
    "supp-xge-crownofstars" to "Você cria dois orbes adicionais por espaço acima do 7º.",
    "supp-xge-dansemacabre" to "Você anima dois cadáveres adicionais por espaço acima do 5º.",
    "supp-xge-dustdevil" to "O dano aumenta em 1d8 por espaço acima do 2º.",
    "supp-xge-earthtremor" to "O dano aumenta em 1d6 por espaço acima do 1º.",
    "supp-xge-elementalbane" to "Você pode escolher uma criatura adicional por espaço acima do 4º; os alvos devem ficar a até 9 m uns dos outros.",
    "supp-xge-enervation" to "O dano necrótico aumenta em 1d8 por espaço acima do 5º.",
    "supp-xge-eruptingearth" to "O dano contundente aumenta em 1d12 por espaço acima do 3º.",
    "supp-xge-flamearrows" to "Você afeta duas munições adicionais por espaço acima do 3º.",
    "supp-xge-healingspirit" to "A cura aumenta em 1d6 por espaço acima do 2º.",
    "supp-xge-iceknife" to "O dano de frio aumenta em 1d6 por espaço acima do 1º.",
    "supp-xge-infernalcalling" to "O ND máximo do diabo convocado aumenta em 1 por espaço acima do 5º.",
    "supp-xge-lifetransference" to "O dano necrótico sofrido pelo conjurador aumenta em 1d8 por espaço acima do 3º; a cura continua sendo o dobro do dano sofrido.",
    "supp-xge-melfsminutemeteors" to "Você cria dois meteoros adicionais por espaço acima do 3º.",
    "supp-xge-mindspike" to "O dano psíquico aumenta em 1d8 por espaço acima do 2º.",
    "supp-xge-shadowblade" to "O dano da lâmina passa a 3d8 com espaços de 3º ou 4º círculo, 4d8 com 5º ou 6º, e 5d8 com 7º ou superior.",
    "supp-xge-snillocssnowballswarm" to "O dano de frio aumenta em 1d6 por espaço acima do 2º.",
    "supp-xge-stormsphere" to "O dano de ambos os efeitos (contundente e elétrico) aumenta em 1d6 por espaço acima do 4º.",
    "supp-xge-summongreaterdemon" to "O ND máximo do demônio convocado aumenta em 1 por espaço acima do 4º.",
    "supp-xge-summonlesserdemons" to "Com espaço de 6º ou 7º círculo, você convoca o dobro de demônios; com 8º ou 9º, o triplo.",
    "supp-xge-thunderstep" to "O dano trovejante aumenta em 1d10 por espaço acima do 3º.",
    "supp-xge-tinyservant" to "Você anima dois objetos adicionais por espaço acima do 3º.",
    "supp-xge-vitriolicsphere" to "O dano ácido inicial aumenta em 2d4 por espaço acima do 4º.",
    "supp-xge-walloflight" to "O dano causado pela magia aumenta em 1d8 por espaço acima do 5º.",

    // Tasha's Cauldron of Everything
    "supp-tce-intellectfortress" to "Você pode afetar uma criatura adicional por espaço acima do 3º; os alvos devem ficar a até 9 m uns dos outros.",
    "supp-tce-spiritshroud" to "O dano adicional aumenta em 1d8 com espaços de 5º ou 6º círculo e em 2d8 com espaços de 7º círculo ou superior.",
    "supp-tce-summonaberration" to "Ao usar um espaço de 5º círculo ou superior, use o nível desse espaço nos valores correspondentes do bloco de estatísticas da aberração.",
    "supp-tce-summonbeast" to "Ao usar um espaço de 3º círculo ou superior, use o nível desse espaço nos valores correspondentes do bloco de estatísticas da fera.",
    "supp-tce-summoncelestial" to "Ao usar um espaço de 6º círculo ou superior, use o nível desse espaço nos valores correspondentes do bloco de estatísticas do celestial.",
    "supp-tce-summonconstruct" to "Ao usar um espaço de 5º círculo ou superior, use o nível desse espaço nos valores correspondentes do bloco de estatísticas do construto.",
    "supp-tce-summonelemental" to "Ao usar um espaço de 5º círculo ou superior, use o nível desse espaço nos valores correspondentes do bloco de estatísticas do elemental.",
    "supp-tce-summonfey" to "Ao usar um espaço de 4º círculo ou superior, use o nível desse espaço nos valores correspondentes do bloco de estatísticas do feérico.",
    "supp-tce-summonfiend" to "Ao usar um espaço de 7º círculo ou superior, use o nível desse espaço nos valores correspondentes do bloco de estatísticas do ínfero.",
    "supp-tce-summonshadowspawn" to "Ao usar um espaço de 4º círculo ou superior, use o nível desse espaço nos valores correspondentes do bloco de estatísticas da criatura das sombras.",
    "supp-tce-summonundead" to "Ao usar um espaço de 4º círculo ou superior, use o nível desse espaço nos valores correspondentes do bloco de estatísticas do morto-vivo.",
    "supp-tce-tashascausticbrew" to "O dano ácido aumenta em 2d4 por espaço acima do 1º.",
    "supp-tce-tashasmindwhip" to "Você pode escolher uma criatura adicional por espaço acima do 2º; os alvos devem ficar a até 9 m uns dos outros.",

    // Explorer's Guide to Wildemount
    "supp-egw-fortunesfavor" to "Você pode escolher uma criatura adicional por espaço acima do 2º.",
    "supp-egw-gravityfissure" to "O dano de força aumenta em 1d8 por espaço acima do 6º.",
    "supp-egw-gravitysinkhole" to "O dano de força aumenta em 1d10 por espaço acima do 4º.",
    "supp-egw-immovableobject" to "Com espaço de 4º ou 5º círculo, a CD para mover o objeto aumenta em 5, a capacidade chega a 3.629 kg e a duração a 24 horas. Com espaço de 6º ou superior, a CD aumenta em 10, a capacidade chega a 9.072 kg e o efeito torna-se permanente até ser dissipado.",
    "supp-egw-magnifygravity" to "O dano de força aumenta em 1d8 por espaço acima do 1º.",
    "supp-egw-pulsewave" to "O dano aumenta em 1d6 e a distância de empurrão ou atração em 1,5 m por espaço acima do 3º.",

    // Fizban's Treasury of Dragons
    "supp-ftd-ashardalonsstride" to "A velocidade aumenta em 1,5 m e o dano de fogo em 1d6 por espaço acima do 3º.",
    "supp-ftd-raulothimspsychiclance" to "O dano psíquico aumenta em 1d6 por espaço acima do 4º.",
    "supp-ftd-rimesbindingice" to "O dano de frio aumenta em 1d8 por espaço acima do 2º.",
    "supp-ftd-summondraconicspirit" to "Ao usar um espaço de 6º círculo ou superior, use o nível desse espaço nos valores correspondentes do bloco de estatísticas do espírito dracônico.",

    // Acquisitions Incorporated
    "supp-ai-fastfriends" to "Você pode escolher uma criatura adicional por espaço acima do 3º.",
    "supp-ai-jimsmagicmissile" to "Você cria um dardo adicional e paga 1 PO adicional de taxa por espaço acima do 1º.",
    "supp-ai-motivationalspeech" to "A quantidade de pontos de vida temporários concedidos aumenta em 5 por espaço acima do 3º.",

    // Astral Adventurer's Guide
    "supp-aag-airbubble" to "Você cria dois globos adicionais de ar fresco por espaço acima do 2º.",

    // The Book of Many Things
    "supp-bmt-antagonize" to "O dano psíquico aumenta em 1d4 por espaço acima do 3º.",
    "supp-bmt-spiritofdeath" to "Ao usar um espaço de 5º círculo ou superior, use o nível desse espaço nos valores correspondentes do bloco de estatísticas do espírito ceifador.",
    "supp-bmt-sprayofcards" to "O dano das cartas cortantes aumenta em 1d10 para cada dois níveis de espaço acima do 2º.",

    // Strixhaven, Icewind Dale, Lost Laboratory of Kwalish, Planescape
    "supp-scc-vortexwarp" to "O alcance aumenta em 9 m por espaço acima do 2º.",
    "supp-scc-witherandbloom" to "O dano necrótico aumenta em 1d6 por espaço acima do 2º, e a quantidade de Dados de Vida que o alvo pode gastar para a cura aumenta em um por espaço acima do 2º.",
    "supp-idrotf-frostfingers" to "O dano de frio aumenta em 1d8 por espaço acima do 1º.",
    "supp-llk-flockoffamiliars" to "Você convoca um familiar adicional por espaço acima do 2º.",
    "supp-llk-galdersspeedycourier" to "Com um espaço de 8º círculo, o mensageiro pode entregar a carga a um destino em outro plano.",
    "supp-llk-galderstower" to "A torre recebe um andar adicional por espaço acima do 3º.",
    "supp-sato-gateseal" to "Com um espaço de 6º círculo ou superior, a proteção permanece até ser dissipada.",

    // Corrections/additions confirmed against spell-specific rules entries (2024).
    "supp-egw-temporalshunt" to "Você pode escolher uma criatura adicional por espaço acima do 5º; todas as criaturas escolhidas devem estar a até 9 m umas das outras.",
    "supp-ai-distortvalue" to "O tamanho máximo do objeto aumenta em 30 cm por espaço acima do 1º.",
    "supp-au-battlefamiliar" to "Use o nível do espaço no lugar do nível da magia nos valores do bloco de estatísticas do familiar; os pontos de vida aumentam em 5 por nível acima do 2º.",
    "supp-au-catnap" to "Você pode escolher uma criatura voluntária adicional por espaço acima do 3º.",
    "supp-au-duelingground" to "Você pode designar uma criatura voluntária adicional por espaço acima do 2º.",
    "supp-au-enervation" to "O dano necrótico inicial aumenta em 1d8 por espaço acima do 5º.",
    "supp-au-festeringblast" to "O dano necrótico inicial aumenta em 1d10 por espaço acima do 4º; o dano recorrente de veneno não aumenta.",
    "supp-au-graveground" to "O dano necrótico aumenta em 1d6 por espaço acima do 5º.",
    "supp-au-mordenkainenslucubration" to "Com espaço de 6º ou 7º círculo, você pode recuperar espaços de até 3º círculo; com espaço de 8º ou 9º, até 4º círculo. A magia continua recuperando no máximo dois espaços.",
    "supp-au-negativeenergyflood" to "O dano necrótico aumenta em 1d10 por espaço acima do 5º; os pontos de vida temporários concedidos a mortos-vivos não aumentam.",
    "supp-au-summondinosaur" to "Use o nível do espaço no lugar do nível da magia nos valores do bloco de estatísticas do espírito dinossauro.",
    "supp-au-summonplant" to "Use o nível do espaço no lugar do nível da magia nos valores do bloco de estatísticas do espírito vegetal.",
    "supp-au-transfix" to "O dano psíquico aumenta em 1d8 por espaço acima do 7º.",
    "supp-au-witherandbloom" to "O dano necrótico aumenta em 1d6 por espaço acima do 2º, e a quantidade de Dados de Vida que o alvo pode gastar para a cura aumenta em um por espaço acima do 2º.",
    "supp-frhof-backlash" to "A redução de dano e o dano de energia aumentam, cada um, em 1d6 por espaço acima do 4º.",
    "supp-frhof-cacophonicshield" to "O dano trovejante aumenta em 1d6 por espaço acima do 3º.",
    "supp-frhof-conjureconstructs" to "O dano de força e os pontos de vida temporários concedidos aumentam, cada um, em 1d6 por espaço acima do 3º.",
    "supp-frhof-elminsterseffulgentspheres" to "Você cria uma esfera cromática adicional por espaço acima do 6º.",
    "supp-frhof-laeralssilverlance" to "O dano de força aumenta em 1d10 por espaço acima do 3º.",
    "supp-frhof-sylunesviper" to "Os pontos de vida temporários aumentam em 5 e o dano da mordida aumenta em 1d6 por espaço acima do 3º.",
    "supp-efa-homunculusservant" to "Use o nível do espaço no lugar do nível da magia nos valores do bloco de estatísticas do homúnculo.",

    // Forgotten Realms: Heroes of Faerûn
    "supp-frhof-spellfireflare" to "Você dispara um clarão adicional por espaço acima do 1º; cada clarão exige uma jogada de ataque separada.",
    "supp-frhof-spellfirestorm" to "O dano radiante aumenta em 1d10 por espaço acima do 4º.",
    "supp-frhof-wardaway" to "O dano de energia aumenta em 2d4 por espaço acima do 1º."
)

private const val GENERIC_HIGHER_LEVELS_PLACEHOLDER =
    "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."

private val canonicalPtBrSpellNames: Map<String, Pair<String, String>> = mapOf(
    // Explorer's Guide to Wildemount — manter o título original pesquisável.
    "supp-egw-darkstar" to ("Dark Star" to "Estrela Negra"),
    "supp-egw-fortunesfavor" to ("Fortune's Favor" to "Favor da Fortuna"),
    "supp-egw-giftofalacrity" to ("Gift of Alacrity" to "Dádiva da Alacridade"),
    "supp-egw-gravityfissure" to ("Gravity Fissure" to "Fissura Gravitacional"),
    "supp-egw-gravitysinkhole" to ("Gravity Sinkhole" to "Sumidouro Gravitacional"),
    "supp-egw-immovableobject" to ("Immovable Object" to "Objeto Imóvel"),
    "supp-egw-magnifygravity" to ("Magnify Gravity" to "Ampliar Gravidade"),
    "supp-egw-pulsewave" to ("Pulse Wave" to "Onda Pulsante"),
    "supp-egw-ravenousvoid" to ("Ravenous Void" to "Vazio Voraz"),
    "supp-egw-realitybreak" to ("Reality Break" to "Ruptura da Realidade"),
    "supp-egw-sappingsting" to ("Sapping Sting" to "Ferroada Debilitante"),
    "supp-egw-temporalshunt" to ("Temporal Shunt" to "Desvio Temporal"),
    "supp-egw-tetheressence" to ("Tether Essence" to "Vínculo Essencial"),
    "supp-egw-timeravage" to ("Time Ravage" to "Devastação Temporal"),
    "supp-egw-wristpocket" to ("Wristpocket" to "Bolso Dimensional"),

    // Xanathar's Guide to Everything — títulos originais pesquisáveis.
    "supp-xge-abidalzimshorridwilting" to ("Abi-Dalzim's Horrid Wilting" to "Definhamento Horrendo de Abi-Dalzim"),
    "supp-xge-absorbelements" to ("Absorb Elements" to "Absorver Elementos"),
    "supp-xge-aganazzarsscorcher" to ("Aganazzar's Scorcher" to "Chama Escaldante de Aganazzar"),
    "supp-xge-beastbond" to ("Beast Bond" to "Vínculo Bestial"),
    "supp-xge-bonesoftheearth" to ("Bones of the Earth" to "Ossos da Terra"),
    "supp-xge-catapult" to ("Catapult" to "Catapulta"),
    "supp-xge-catnap" to ("Catnap" to "Sesta Mágica"),
    "supp-xge-causefear" to ("Cause Fear" to "Causar Medo"),
    "supp-xge-ceremony" to ("Ceremony" to "Cerimônia"),
    "supp-xge-chaosbolt" to ("Chaos Bolt" to "Raio do Caos"),
    "supp-xge-charmmonster" to ("Charm Monster" to "Enfeitiçar Monstro"),
    "supp-xge-controlflames" to ("Control Flames" to "Controlar Chamas"),
    "supp-xge-controlwinds" to ("Control Winds" to "Controlar Ventos"),
    "supp-xge-createbonfire" to ("Create Bonfire" to "Criar Fogueira"),
    "supp-xge-createhomunculus" to ("Create Homunculus" to "Criar Homúnculo"),
    "supp-xge-crownofstars" to ("Crown of Stars" to "Coroa Estelar"),
    "supp-xge-dansemacabre" to ("Danse Macabre" to "Dança Macabra"),
    "supp-xge-dawn" to ("Dawn" to "Aurora"),
    "supp-xge-druidgrove" to ("Druid Grove" to "Bosque Druídico"),
    "supp-xge-dustdevil" to ("Dust Devil" to "Demônio da Poeira"),
    "supp-xge-earthtremor" to ("Earth Tremor" to "Tremor Terrestre"),
    "supp-xge-earthbind" to ("Earthbind" to "Prender à Terra"),
    "supp-xge-elementalbane" to ("Elemental Bane" to "Flagelo Elemental"),
    "supp-xge-enemiesabound" to ("Enemies Abound" to "Inimigos por Toda Parte"),
    "supp-xge-enervation" to ("Enervation" to "Drenar Vitalidade"),
    "supp-xge-eruptingearth" to ("Erupting Earth" to "Terra em Erupção"),
    "supp-xge-farstep" to ("Far Step" to "Passo Distante"),
    "supp-xge-findgreatersteed" to ("Find Greater Steed" to "Encontrar Montaria Superior"),
    "supp-xge-flamearrows" to ("Flame Arrows" to "Flechas Flamejantes"),
    "supp-xge-frostbite" to ("Frostbite" to "Mordida Gélida"),
    "supp-xge-guardianofnature" to ("Guardian of Nature" to "Guardião da Natureza"),
    "supp-xge-gust" to ("Gust" to "Rajada"),
    "supp-xge-healingspirit" to ("Healing Spirit" to "Espírito Curativo"),
    "supp-xge-holyweapon" to ("Holy Weapon" to "Arma Sagrada"),
    "supp-xge-iceknife" to ("Ice Knife" to "Faca de Gelo"),
    "supp-xge-illusorydragon" to ("Illusory Dragon" to "Dragão Ilusório"),
    "supp-xge-immolation" to ("Immolation" to "Imolação"),
    "supp-xge-infernalcalling" to ("Infernal Calling" to "Convocação Infernal"),
    "supp-xge-infestation" to ("Infestation" to "Infestação"),
    "supp-xge-investitureofflame" to ("Investiture of Flame" to "Investidura das Chamas"),
    "supp-xge-investitureofice" to ("Investiture of Ice" to "Investidura do Gelo"),
    "supp-xge-investitureofstone" to ("Investiture of Stone" to "Investidura da Pedra"),
    "supp-xge-investitureofwind" to ("Investiture of Wind" to "Investidura do Vento"),
    "supp-xge-invulnerability" to ("Invulnerability" to "Invulnerabilidade"),
    "supp-xge-lifetransference" to ("Life Transference" to "Transferência de Vida"),
    "supp-xge-maddeningdarkness" to ("Maddening Darkness" to "Escuridão Enlouquecedora"),
    "supp-xge-maelstrom" to ("Maelstrom" to "Vórtice Aquático"),
    "supp-xge-magicstone" to ("Magic Stone" to "Pedra Mágica"),
    "supp-xge-masspolymorph" to ("Mass Polymorph" to "Metamorfose em Massa"),
    "supp-xge-maximiliansearthengrasp" to ("Maximilian's Earthen Grasp" to "Aperto Terrestre de Maximilian"),
    "supp-xge-melfsminutemeteors" to ("Melf's Minute Meteors" to "Meteoros Minúsculos de Melf"),
    "supp-xge-mentalprison" to ("Mental Prison" to "Prisão Mental"),
    "supp-xge-mightyfortress" to ("Mighty Fortress" to "Fortaleza Imponente"),
    "supp-xge-mindspike" to ("Mind Spike" to "Espinho Mental"),
    "supp-xge-moldearth" to ("Mold Earth" to "Moldar Terra"),
    "supp-xge-negativeenergyflood" to ("Negative Energy Flood" to "Inundação de Energia Negativa"),
    "supp-xge-powerwordpain" to ("Power Word Pain" to "Palavra de Poder: Dor"),
    "supp-xge-primalsavagery" to ("Primal Savagery" to "Selvageria Primitiva"),
    "supp-xge-primordialward" to ("Primordial Ward" to "Proteção Primordial"),
    "supp-xge-psychicscream" to ("Psychic Scream" to "Grito Psíquico"),
    "supp-xge-pyrotechnics" to ("Pyrotechnics" to "Pirotecnia"),
    "supp-xge-scatter" to ("Scatter" to "Dispersar"),
    "supp-xge-shadowblade" to ("Shadow Blade" to "Lâmina Sombria"),
    "supp-xge-shadowofmoil" to ("Shadow of Moil" to "Sombra de Moil"),
    "supp-xge-shapewater" to ("Shape Water" to "Moldar Água"),
    "supp-xge-sickeningradiance" to ("Sickening Radiance" to "Radiação Nauseante"),
    "supp-xge-skillempowerment" to ("Skill Empowerment" to "Aprimorar Perícia"),
    "supp-xge-skywrite" to ("Skywrite" to "Escrita Celeste"),
    "supp-xge-snare" to ("Snare" to "Armadilha"),
    "supp-xge-snillocssnowballswarm" to ("Snilloc's Snowball Swarm" to "Enxame de Bolas de Neve de Snilloc"),
    "supp-xge-soulcage" to ("Soul Cage" to "Cárcere da Alma"),
    "supp-xge-steelwindstrike" to ("Steel Wind Strike" to "Golpe do Vento de Aço"),
    "supp-xge-stormsphere" to ("Storm Sphere" to "Esfera Tempestuosa"),
    "supp-xge-summongreaterdemon" to ("Summon Greater Demon" to "Invocar Demônio Maior"),
    "supp-xge-summonlesserdemons" to ("Summon Lesser Demons" to "Invocar Demônios Menores"),
    "supp-xge-synapticstatic" to ("Synaptic Static" to "Estática Sináptica"),
    "supp-xge-templeofthegods" to ("Temple of the Gods" to "Templo dos Deuses"),
    "supp-xge-tenserstransformation" to ("Tenser's Transformation" to "Transformação de Tenser"),
    "supp-xge-thunderstep" to ("Thunder Step" to "Passo Trovejante"),
    "supp-xge-thunderclap" to ("Thunderclap" to "Estouro Trovejante"),
    "supp-xge-tidalwave" to ("Tidal Wave" to "Onda de Maré"),
    "supp-xge-tinyservant" to ("Tiny Servant" to "Servo Minúsculo"),
    "supp-xge-tollthedead" to ("Toll the Dead" to "Toque dos Mortos"),
    "supp-xge-transmuterock" to ("Transmute Rock" to "Transmutar Rocha"),
    "supp-xge-vitriolicsphere" to ("Vitriolic Sphere" to "Esfera Vitriólica"),
    "supp-xge-walloflight" to ("Wall of Light" to "Muralha de Luz"),
    "supp-xge-wallofsand" to ("Wall of Sand" to "Muralha de Areia"),
    "supp-xge-wallofwater" to ("Wall of Water" to "Muralha de Água"),
    "supp-xge-wardingwind" to ("Warding Wind" to "Vento Protetor"),
    "supp-xge-waterysphere" to ("Watery Sphere" to "Esfera Aquática"),
    "supp-xge-whirlwind" to ("Whirlwind" to "Redemoinho"),
    "supp-xge-wordofradiance" to ("Word of Radiance" to "Palavra Radiante"),
    "supp-xge-wrathofnature" to ("Wrath of Nature" to "Ira da Natureza"),
    "supp-xge-zephyrstrike" to ("Zephyr Strike" to "Golpe de Zéfiro"),

    // Tasha, Fizban e suplementos adicionais — nomes originais pesquisáveis.
    "supp-tce-bladeofdisaster" to ("Blade of Disaster" to "Lâmina do Desastre"),
    "supp-tce-boomingblade" to ("Booming Blade" to "Lâmina Trovejante"),
    "supp-tce-dreamoftheblueveil" to ("Dream of the Blue Veil" to "Sonho do Véu Azul"),
    "supp-tce-greenflameblade" to ("Green-Flame Blade" to "Lâmina de Chama Verde"),
    "supp-tce-intellectfortress" to ("Intellect Fortress" to "Fortaleza Intelectual"),
    "supp-tce-lightninglure" to ("Lightning Lure" to "Isca Relampejante"),
    "supp-tce-mindsliver" to ("Mind Sliver" to "Farpas Mentais"),
    "supp-tce-spiritshroud" to ("Spirit Shroud" to "Sudário Espiritual"),
    "supp-tce-summonaberration" to ("Summon Aberration" to "Invocar Aberração"),
    "supp-tce-summonbeast" to ("Summon Beast" to "Invocar Fera"),
    "supp-tce-summoncelestial" to ("Summon Celestial" to "Invocar Celestial"),
    "supp-tce-summonconstruct" to ("Summon Construct" to "Invocar Construto"),
    "supp-tce-summonelemental" to ("Summon Elemental" to "Invocar Elemental"),
    "supp-tce-summonfey" to ("Summon Fey" to "Invocar Feérico"),
    "supp-tce-summonfiend" to ("Summon Fiend" to "Invocar Ínfero"),
    "supp-tce-summonshadowspawn" to ("Summon Shadowspawn" to "Invocar Criatura das Sombras"),
    "supp-tce-summonundead" to ("Summon Undead" to "Invocar Morto-Vivo"),
    "supp-tce-swordburst" to ("Sword Burst" to "Explosão de Espadas"),
    "supp-tce-tashascausticbrew" to ("Tasha's Caustic Brew" to "Mistura Cáustica de Tasha"),
    "supp-tce-tashasmindwhip" to ("Tasha's Mind Whip" to "Chicote Mental de Tasha"),
    "supp-tce-tashasotherworldlyguise" to ("Tasha's Otherworldly Guise" to "Disfarce Sobrenatural de Tasha"),
    "supp-ftd-ashardalonsstride" to ("Ashardalon's Stride" to "Passada de Ashardalon"),
    "supp-ftd-draconictransformation" to ("Draconic Transformation" to "Transformação Dracônica"),
    "supp-ftd-fizbansplatinumshield" to ("Fizban's Platinum Shield" to "Escudo de Platina de Fizban"),
    "supp-ftd-nathairsmischief" to ("Nathair's Mischief" to "Travessura de Nathair"),
    "supp-ftd-raulothimspsychiclance" to ("Raulothim's Psychic Lance" to "Lança Psíquica de Raulothim"),
    "supp-ftd-rimesbindingice" to ("Rime's Binding Ice" to "Gelo Restritivo de Rime"),
    "supp-ftd-summondraconicspirit" to ("Summon Draconic Spirit" to "Invocar Espírito Dracônico"),
    "supp-ggr-encodethoughts" to ("Encode Thoughts" to "Codificar Pensamentos"),
    "supp-ai-distortvalue" to ("Distort Value" to "Distorcer Valor"),
    "supp-ai-fastfriends" to ("Fast Friends" to "Amigos Rápidos"),
    "supp-ai-giftofgab" to ("Gift of Gab" to "Dom da Lábia"),
    "supp-ai-incitegreed" to ("Incite Greed" to "Incitar Ganância"),
    "supp-ai-jimsglowingcoin" to ("Jim's Glowing Coin" to "Moeda Brilhante de Jim"),
    "supp-ai-jimsmagicmissile" to ("Jim's Magic Missile" to "Míssil Mágico de Jim"),
    "supp-ai-motivationalspeech" to ("Motivational Speech" to "Discurso Motivacional"),
    "supp-aag-airbubble" to ("Air Bubble" to "Bolha de Ar"),
    "supp-aag-createspelljamminghelm" to ("Create Spelljamming Helm" to "Criar Leme de Navegação"),
    "supp-bmt-antagonize" to ("Antagonize" to "Antagonizar"),
    "supp-bmt-spiritofdeath" to ("Spirit of Death" to "Espírito da Morte"),
    "supp-bmt-sprayofcards" to ("Spray of Cards" to "Leque de Cartas"),
    "supp-scc-borrowedknowledge" to ("Borrowed Knowledge" to "Conhecimento Emprestado"),
    "supp-scc-kineticjaunt" to ("Kinetic Jaunt" to "Passo Cinético"),
    "supp-scc-silverybarbs" to ("Silvery Barbs" to "Farpas Prateadas"),
    "supp-scc-vortexwarp" to ("Vortex Warp" to "Distorção de Vórtice"),
    "supp-scc-witherandbloom" to ("Wither and Bloom" to "Murchar e Florescer"),
    "supp-idrotf-createmagen" to ("Create Magen" to "Criar Magen"),
    "supp-idrotf-frostfingers" to ("Frost Fingers" to "Dedos Gélidos"),
    "supp-llk-flockoffamiliars" to ("Flock of Familiars" to "Bando de Familiares"),
    "supp-llk-galdersspeedycourier" to ("Galder's Speedy Courier" to "Mensageiro Veloz de Galder"),
    "supp-llk-galderstower" to ("Galder's Tower" to "Torre de Galder"),
    "supp-sato-gateseal" to ("Gate Seal" to "Selo de Portal"),
    "supp-sato-warpsense" to ("Warp Sense" to "Sentir Portais"),
    "supp-efa-homunculusservant" to ("Homunculus Servant" to "Servo Homúnculo"),
    "5e-escudo" to ("Shield" to "Escudo"),
    "5e-toque-arrepiante" to ("Chill Touch" to "Toque Necrótico"),
    "5e-luzes-dancantes" to ("Dancing Lights" to "Luzes Dançantes"),
    "5e-prestidigitacao" to ("Prestidigitation" to "Prestidigitação Arcana"),
    "5e-retirada-expedita" to ("Expeditious Retreat" to "Retirada Acelerada"),
    "5e-vida-falsa" to ("False Life" to "Vitalidade Vazia"),
    "5e-aumentar-habilidade" to ("Enhance Ability" to "Aprimorar Atributo"),
    "5e-passo-longo" to ("Longstrider" to "Passos Largos"),
    "5e-sem-rastros" to ("Pass without Trace" to "Passo Sem Rastro"),
    "5e-pele-de-pedra" to ("Stoneskin" to "Pele-Rocha"),
    "5e-encontrar-montaria" to ("Find Steed" to "Convocar Montaria"),
    "5e-encontrar-familiar" to ("Find Familiar" to "Convocar Familiar"),
    "5e-raio-guiador" to ("Guiding Bolt" to "Raio Guia"),
    "5e-casca-arvore" to ("Barkskin" to "Pele-Casca"),
    "5e-truque-corda" to ("Rope Trick" to "Corda Extradimensional"),
    "5e-esfera-resiliente" to ("Otiluke's Resilient Sphere" to "Esfera Resiliente"),
    "5e-escudo-fogo" to ("Fire Shield" to "Escudo Ardente"),
    "5e-marca-incandescente" to ("Branding Smite" to "Marca da Punição"),
    "5e-glifo-protecao" to ("Glyph of Warding" to "Glifo de Proteção"),
    "5e-nao-deteccao" to ("Nondetection" to "Indetectável"),
    "5e-pequena-cabana" to ("Tiny Hut" to "Pequeno Refúgio"),
    "5e-idiomas" to ("Tongues" to "Línguas"),
    "5e-riso-horrivel-tasha" to ("Tasha's Hideous Laughter" to "Risada Terrível"),
    "5e-olhar-maligno" to ("Eyebite" to "Mau Olhado"),
    "5e-palavra-recordacao" to ("Word of Recall" to "Palavra de Regresso"),
    "5e-favor-divino" to ("Divine Favor" to "Favor Divino"),
    "5e-detectar-bem-mal" to ("Detect Evil and Good" to "Detectar o Bem e o Mal"),
    "5e-golpe-cauterizante" to ("Searing Smite" to "Destruição Cauterizante"),
    "5e-golpe-trovejante" to ("Thunderous Smite" to "Destruição Estrondosa"),
    "5e-golpe-colerico" to ("Wrathful Smite" to "Destruição Colérica"),
    "5e-aura-vitalidade" to ("Aura of Vitality" to "Aura de Vitalidade"),
    "5e-golpe-cegante" to ("Blinding Smite" to "Destruição Cegante"),
    "5e-manto-cruzado" to ("Crusader's Mantle" to "Manto do Cruzado"),
    "5e-arma-elemental" to ("Elemental Weapon" to "Arma Elemental"),
    "5e-aura-vida" to ("Aura of Life" to "Aura da Vida"),
    "5e-aura-pureza" to ("Aura of Purity" to "Aura de Pureza"),
    "5e-golpe-atordoante" to ("Staggering Smite" to "Destruição Atordoante"),
    "5e-golpe-banidor" to ("Banishing Smite" to "Destruição Banidora"),
    "5e-circulo-poder" to ("Circle of Power" to "Círculo de Poder"),
    "5e-onda-destrutiva" to ("Destructive Wave" to "Onda Destrutiva"),
    "5e-guardioes-protecao" to ("Guards and Wards" to "Proteger Fortaleza"),
    "5e-bau-secreto" to ("Secret Chest" to "Baú Secreto"),
    "5e-danca-irresistivel" to ("Otto's Irresistible Dance" to "Dança Irresistível"),
    "5e-reencarnacao" to ("Reincarnate" to "Reencarnar"),
    "5e-cao-fiel" to ("Mordenkainen's Faithful Hound" to "Cão Fiel"),
    "5e-guardiao-fe" to ("Guardian of Faith" to "Defensor da Fé"),
    "5e-poupar-moribundos" to ("Spare the Dying" to "Acudir os Moribundos"),
    "5e-druidismo" to ("Druidcraft" to "Arte Druídica"),
    "5e-tempestade-granizo" to ("Sleet Storm" to "Nevasca"),
    "5e-conjurar-celestial" to ("Conjure Celestial" to "Invocar Celestial"),
    "5e-conjurar-elementais-menores" to ("Conjure Minor Elementals" to "Invocar Elementais Menores"),
    "5e-conjurar-animais" to ("Conjure Animals" to "Invocar Animais"),
    "5e-conjurar-elemental" to ("Conjure Elemental" to "Invocar Elemental"),
    "5e-conjurar-fada" to ("Conjure Fey" to "Invocar Feérico"),
    "5e-telecinese" to ("Telekinesis" to "Telecinese"),
    "5e-transporte-plantas" to ("Transport via Plants" to "Transporte via Plantas"),
    "5e-sequestro" to ("Sequester" to "Refugiar"),
    "5e-ferir" to ("Harm" to "Moléstia"),
    "5e-aparencia" to ("Seeming" to "Similaridade"),
    "5e-teletransporte" to ("Teleport" to "Teleporte"),
    "5e-caminhar-aguas" to ("Water Walk" to "Caminhar Sobre as Águas"),
    "5e-vinculo-protetor" to ("Warding Bond" to "Vínculo de Proteção"),
    "5e-falar-mortos" to ("Speak with Dead" to "Falar com Mortos"),
    "5e-prece-cura" to ("Prayer of Healing" to "Oração de Cura"),
    "5e-repreensao-infernal" to ("Hellish Rebuke" to "Repreensão Diabólica"),
    "5e-circulo-morte" to ("Circle of Death" to "Círculo da Morte"),
    "5e-tempestade-fogo" to ("Fire Storm" to "Tempestade de Fogo"),
    "5e-nuvem-incendiaria" to ("Incendiary Cloud" to "Nuvem Incendiária"),
    "5e-chuva-meteoros" to ("Meteor Swarm" to "Chuva de Meteoros"),
    "5e-muralha-gelo" to ("Wall of Ice" to "Muralha de Gelo"),
    "5e-cura-massa" to ("Mass Heal" to "Cura Completa em Massa"),
    "5e-labia" to ("Glibness" to "Loquacidade"),
    "5e-medo" to ("Fear" to "Medo"),
    "5e-mensagem" to ("Message" to "Mensagem"),
    "5e-muralha-energia" to ("Wall of Force" to "Muralha de Energia"),
    "5e-jaula-forca" to ("Forcecage" to "Cárcere de Energia"),
    "5e-bordao-magico" to ("Shillelagh" to "Bordão Místico"),
    "5e-passagem-parede" to ("Passwall" to "Criar Passagem"),
    "5e-caminhar-vento" to ("Wind Walk" to "Caminhar no Vento"),
    "5e-tempestade-vinganca" to ("Storm of Vengeance" to "Tempestade da Vingança"),
    "5e-sopro-de-dragao" to ("Dragon's Breath" to "Sopro de Dragão"),
    "55-sopro" to ("Dragon's Breath" to "Sopro de Dragão"),
    "55-hex" to ("Hex" to "Danação"),
    "55-golpe-divino" to ("Divine Smite" to "Destruição Divina"),
    "55-escudo-de-fogo" to ("Fire Shield" to "Escudo Ardente"),
    "55-escudo-fogo" to ("Fire Shield" to "Escudo Ardente"),
    "55-imobilizar-pessoa" to ("Hold Person" to "Paralisar Pessoa"),
    "55-imobilizar-monstro" to ("Hold Monster" to "Paralisar Monstro"),
    "55-imagem-espelhada" to ("Mirror Image" to "Reflexos"),
    "55-sem-rastros" to ("Pass without Trace" to "Passo Sem Rastro"),
    "55-casca-arvore" to ("Barkskin" to "Pele-Casca"),
    "55-tempestade-granizo" to ("Sleet Storm" to "Nevasca"),
    "55-nuvem-incendiaria" to ("Incendiary Cloud" to "Nuvem Incendiária"),
    "55-golpe-brilhante" to ("Shining Smite" to "Destruição Radiante"),
    "55-conjurar-celestial" to ("Conjure Celestial" to "Invocar Celestial"),
    "55-conjurar-feerico" to ("Conjure Fey" to "Invocar Feérico"),
    "55-conjurar-fada" to ("Conjure Fey" to "Invocar Feérico"),
    "55-conjurar-elemental" to ("Conjure Elemental" to "Invocar Elemental"),
    "55-conjurar-seres-floresta" to ("Conjure Woodland Beings" to "Invocar Seres da Floresta"),
    "55-conjurar-elementais-menores" to ("Conjure Minor Elementals" to "Invocar Elementais Menores"),
    "55-conjurar-animais" to ("Conjure Animals" to "Invocar Animais"),
    "55-marca-incandescente" to ("Searing Smite" to "Destruição Cauterizante"),
    "55-olhar-maligno" to ("Eyebite" to "Mau Olhado"),
    "55-palavra-recordacao" to ("Word of Recall" to "Palavra de Regresso"),
    "55-danca-irresistivel" to ("Otto's Irresistible Dance" to "Dança Irresistível"),
    "55-cao-fiel" to ("Mordenkainen's Faithful Hound" to "Cão Fiel"),
    "55-raio-escaldante" to ("Scorching Ray" to "Raio Ardente"),
    "55-santuario-privado" to ("Mordenkainen's Private Sanctum" to "Santuário Particular"),
    "55-bau-secreto" to ("Secret Chest" to "Baú Secreto"),
    "55-druidismo" to ("Druidcraft" to "Arte Druídica"),
    "55-prece-cura" to ("Prayer of Healing" to "Oração de Cura"),
    "55-vinculo-protetor" to ("Warding Bond" to "Vínculo de Proteção"),
    "55-poupar-moribundos" to ("Spare the Dying" to "Acudir os Moribundos"),
    "55-toque-arrepiante" to ("Chill Touch" to "Toque Necrótico"),
    "55-raio-guiador" to ("Guiding Bolt" to "Raio Guia"),
    "55-truque-corda" to ("Rope Trick" to "Corda Extradimensional"),
    "55-guardiao-fe" to ("Guardian of Faith" to "Defensor da Fé"),
    "55-reencarnacao" to ("Reincarnate" to "Reencarnar"),
    "55-retirada-expedita" to ("Expeditious Retreat" to "Retirada Acelerada"),
    "55-vida-falsa" to ("False Life" to "Vitalidade Vazia"),
    "55-ataque-certeiro" to ("True Strike" to "Golpe Certeiro"),
    "55-sequestro" to ("Sequester" to "Refugiar"),
    "55-maldicao" to ("Bestow Curse" to "Rogar Maldição"),
    "55-guardioes-protecao" to ("Guards and Wards" to "Proteger Fortaleza"),
    "55-telecinese" to ("Telekinesis" to "Telecinese"),
    "55-caminhar-aguas" to ("Water Walk" to "Caminhar Sobre as Águas"),
    "55-transporte-plantas" to ("Transport via Plants" to "Transporte via Plantas"),
    "55-falar-mortos" to ("Speak with Dead" to "Falar com Mortos"),
    "55-passo-arvores" to ("Tree Stride" to "Passo Arbóreo"),
    "55-detectar-armadilhas" to ("Find Traps" to "Encontrar Armadilhas"),
    "55-muralha-forca" to ("Wall of Force" to "Muralha de Energia"),
    "55-jaula-forca" to ("Forcecage" to "Cárcere de Energia"),
    "55-cone-frio" to ("Cone of Cold" to "Cone de Frio"),
    "55-esfera-congelante" to ("Otiluke's Freezing Sphere" to "Esfera Congelante"),
    "55-teletransporte" to ("Teleport" to "Teleporte"),
    "55-arma-espiritual" to ("Spiritual Weapon" to "Arma Espiritual"),
    "55-previsao" to ("Foresight" to "Sexto Sentido"),
    "supp-ddb-astralflood" to ("Astral Flood" to "Inundação Astral"),
    "supp-ddb-buzzingbee" to ("Buzzing Bee" to "Abelha Zumbidora"),
    "supp-ddb-insidiousrhythm" to ("Insidious Rhythm" to "Ritmo Insidioso"),
    "supp-ddb-leomundsbelaborment" to ("Leomund's Lamentable Belaborment" to "Lamentável Labuta de Leomund"),
    "supp-ddb-stickstosnakes" to ("Sticks to Snakes" to "Galhos em Serpentes"),
    "supp-ddb-searingorb" to ("Searing Orb" to "Orbe Incandescente"),
    "supp-ddb-tortoiseshell" to ("Tortoise Shell" to "Casco de Tartaruga"),
    "supp-ddb-voidstar" to ("Void Star" to "Estrela do Vazio"),
    "supp-ddb-conjuretools" to ("Conjure Tools" to "Invocar Ferramentas"),
    "supp-ddb-feigninterest" to ("Feign Interest" to "Fingir Interesse"),
    "supp-ddb-pinkyswear" to ("Pinky Swear" to "Juramento de Mindinho"),
    "supp-ddb-quickclothier" to ("Quick Clothier" to "Alfaiate Veloz"),
    "supp-ddb-bolsterfromdeath" to ("Bolster from Death" to "Fortalecimento pela Morte"),
    "supp-ddb-chillingfog" to ("Chilling Fog" to "Névoa Gélida"),
    "supp-ddb-conjurevermin" to ("Conjure Vermin" to "Invocar Pragas"),
    "5e-aquecer-metal" to ("Heat Metal" to "Esquentar Metal"),
    "55-aquecer-metal" to ("Heat Metal" to "Esquentar Metal"),
    "5e-tempestade-gelo" to ("Ice Storm" to "Tempestade Glacial"),
    "5e-conhecimento-lendario" to ("Legend Lore" to "Lendas e Histórias"),
    "55-conhecimento-lendario" to ("Legend Lore" to "Lendas e Histórias"),
    "5e-identificacao" to ("Identify" to "Identificar"),
    "55-identificar" to ("Identify" to "Identificar"),
    "5e-nublar" to ("Blur" to "Turvar"),
    "55-nublar" to ("Blur" to "Turvar"),
    "5e-enviar-mensagem" to ("Sending" to "Remeter"),
    "5e-terreno-alucinogeno" to ("Hallucinatory Terrain" to "Terreno Alucinatório"),
    "55-terreno-alucinogeno" to ("Hallucinatory Terrain" to "Terreno Alucinatório"),
    "5e-aprimorar-habilidade" to ("Enhance Ability" to "Aprimorar Atributo"),
    "55-aprimorar-habilidade" to ("Enhance Ability" to "Aprimorar Atributo"),
    "55-ampliar-reduzir" to ("Enlarge/Reduce" to "Aumentar/Reduzir"),
    "55-banquete-herois" to ("Heroes' Feast" to "Banquete de Heróis"),
    "5e-vinculo-telepatico" to ("Telepathic Bond" to "Vínculo Telepático"),
    "5e-transformar-em-pedra" to ("Flesh to Stone" to "De Carne para Pedra"),
    "55-transformar-em-pedra" to ("Flesh to Stone" to "De Carne para Pedra"),
    "5e-detectar-armadilhas" to ("Find Traps" to "Encontrar Armadilhas"),
    "55-estilhacar" to ("Shatter" to "Despedaçar"),
    "55-embotamento" to ("Befuddlement" to "Suplício"),
    "55-ferir" to ("Harm" to "Moléstia"),
    "5e-dominar-besta" to ("Dominate Beast" to "Dominar Fera"),
    "55-dominar-besta" to ("Dominate Beast" to "Dominar Fera"),
    "5e-banquete-herois" to ("Heroes' Feast" to "Banquete de Heróis"),
    "55-animar-objetos" to ("Animate Objects" to "Animar Objetos"),
    "55-animar-mortos" to ("Animate Dead" to "Animar Mortos"),
    "55-encontrar-montaria" to ("Find Steed" to "Convocar Montaria"),
    "55-flecha-acida" to ("Acid Arrow" to "Flecha Ácida"),
    "55-mensageiro-animal" to ("Animal Messenger" to "Mensageiro Animal"),
    "55-escuridao" to ("Darkness" to "Escuridão"),
    "55-visao-no-escuro" to ("Darkvision" to "Visão no Escuro"),
    "55-luz-do-dia" to ("Daylight" to "Luz do Dia"),
    "55-luz-dia" to ("Daylight" to "Luz do Dia"),
    "55-porta-dimensional" to ("Dimension Door" to "Porta Dimensional"),
    "55-disfarcar-se" to ("Disguise Self" to "Disfarçar-se"),
    "55-emaranhar" to ("Entangle" to "Emaranhar"),
    "55-medo" to ("Fear" to "Medo"),
    "55-queda-suave" to ("Feather Fall" to "Queda Suave"),
    "55-encontrar-familiar" to ("Find Familiar" to "Convocar Familiar"),
    "55-raio-de-fogo" to ("Fire Bolt" to "Raio de Fogo"),
    "55-fogo-das-fadas" to ("Faerie Fire" to "Fogo das Fadas"),
    "55-fogo-fadas" to ("Faerie Fire" to "Fogo das Fadas"),
    "55-esfera-flamejante" to ("Flaming Sphere" to "Esfera Flamejante"),
    "55-nevoa" to ("Fog Cloud" to "Névoa Obscurecente"),
    "55-forma-gasosa" to ("Gaseous Form" to "Forma Gasosa"),
    "55-gordura" to ("Grease" to "Graxa"),
    "55-raio-guia" to ("Guiding Bolt" to "Raio Guia"),
    "55-palavra-curativa" to ("Healing Word" to "Palavra Curativa"),
    "55-retaliacao-infernal" to ("Hellish Rebuke" to "Repreensão Diabólica"),
    "55-marca-do-cacador" to ("Hunter's Mark" to "Marca do Caçador"),
    "55-padrao-hipnotico" to ("Hypnotic Pattern" to "Padrão Hipnótico"),
    "55-infligir-ferimentos" to ("Inflict Wounds" to "Infligir Ferimentos"),
    "55-levitacao" to ("Levitate" to "Levitação"),
    "55-relampago-linha" to ("Lightning Bolt" to "Relâmpago"),
    "55-raio-lunar" to ("Moonbeam" to "Raio Lunar"),
    "55-desfoque" to ("Blur" to "Turvar"),
    "5e-aceleracao" to ("Haste" to "Celeridade"),
    "5e-contramagica" to ("Counterspell" to "Contramagia"),
    "55-aceleracao" to ("Haste" to "Celeridade"),
    "55-contramagica" to ("Counterspell" to "Contramagia"),
    "5e-invocar-relampago" to ("Call Lightning" to "Convocar Relâmpagos"),
    "55-invocar-relampago" to ("Call Lightning" to "Convocar Relâmpagos"),
    "55-convocar-relampagos" to ("Call Lightning" to "Convocar Relâmpagos"),
    "5e-circulo-teletransporte" to ("Teleportation Circle" to "Círculo de Teleporte"),
    "55-circulo-teletransporte" to ("Teleportation Circle" to "Círculo de Teleporte"),
    "5e-vinculo-planar" to ("Planar Binding" to "Âncora Planar"),
    "55-vinculo-planar" to ("Planar Binding" to "Âncora Planar"),
    "5e-portao" to ("Gate" to "Portal"),
    "5e-portal" to ("Gate" to "Portal"),
    "55-portao" to ("Gate" to "Portal"),
    "55-portal" to ("Gate" to "Portal"),
    "5e-mudanca-plano" to ("Plane Shift" to "Transição Planar"),
    "55-mudanca-plano" to ("Plane Shift" to "Transição Planar"),
    "5e-eterealidade" to ("Etherealness" to "Forma Etérea"),
    "55-eterealidade" to ("Etherealness" to "Forma Etérea"),
    "5e-forma-eterea" to ("Etherealness" to "Forma Etérea"),
    "5e-esguicho-prismatico" to ("Prismatic Spray" to "Rajada Prismática"),
    "5e-jato-prismatico" to ("Prismatic Spray" to "Rajada Prismática"),
    "55-esguicho-prismatico" to ("Prismatic Spray" to "Rajada Prismática"),
    "5e-inverter-gravidade" to ("Reverse Gravity" to "Inverter a Gravidade"),
    "55-inverter-gravidade" to ("Reverse Gravity" to "Inverter a Gravidade"),
    "5e-respingos-acidos" to ("Acid Splash" to "Borrifo Ácido"),
    "55-respingos-acidos" to ("Acid Splash" to "Bolha Ácida"),
    "55-bolha-acida" to ("Acid Splash" to "Bolha Ácida"),
    "5e-leque-de-cores" to ("Color Spray" to "Leque Cromático"),
    "5e-leque-colorido" to ("Color Spray" to "Leque Cromático"),
    "55-leque-colorido" to ("Color Spray" to "Leque Cromático"),
    "55-leque-cromatico" to ("Color Spray" to "Leque Cromático"),
    "5e-enxame-meteoros" to ("Meteor Swarm" to "Chuva de Meteoros"),
    "55-chuva-meteoros" to ("Meteor Swarm" to "Chuva de Meteoros"),
    "55-chuva-de-meteoros" to ("Meteor Swarm" to "Chuva de Meteoros"),
    "5e-nuvem-mortifera" to ("Cloudkill" to "Névoa Mortal"),
    "55-nuvem-mortifera" to ("Cloudkill" to "Névoa Mortal"),
    "5e-nevoa-mortal" to ("Cloudkill" to "Névoa Mortal"),
    "55-nevoa-mortal" to ("Cloudkill" to "Névoa Mortal"),
    "5e-murchar" to ("Blight" to "Malogro"),
    "55-murchar" to ("Blight" to "Malogro"),
    "5e-malogro" to ("Blight" to "Malogro"),
    "55-malogro" to ("Blight" to "Malogro"),
    "5e-muralha-forca" to ("Wall of Force" to "Muralha de Energia"),
    "5e-reviver-mortos" to ("Raise Dead" to "Reviver os Mortos"),
    "5e-erguer-mortos" to ("Raise Dead" to "Reviver os Mortos"),
    "55-reviver-mortos" to ("Raise Dead" to "Reviver os Mortos"),
    "55-erguer-mortos" to ("Raise Dead" to "Reviver os Mortos"),
    "supp-au-auraofevasion" to ("Aura of Evasion" to "Aura de Evasão"),
    "supp-au-battlefamiliar" to ("Battle Familiar" to "Familiar de Batalha"),
    "supp-au-catnap" to ("Catnap" to "Sesta Mágica"),
    "supp-au-detonate" to ("Detonate" to "Detonar"),
    "supp-au-disruptivetune" to ("Disruptive Tune" to "Melodia Disruptiva"),
    "supp-au-distorteddistance" to ("Distorted Distance" to "Distância Distorcida"),
    "supp-au-duelingground" to ("Dueling Ground" to "Campo de Duelo"),
    "supp-au-enervation" to ("Enervation" to "Drenar Vitalidade"),
    "supp-au-entrancingmirrors" to ("Entrancing Mirrors" to "Espelhos Fascinantes"),
    "supp-au-festeringblast" to ("Festering Blast" to "Explosão Supurante"),
    "supp-au-fracturedawareness" to ("Fractured Awareness" to "Percepção Fraturada"),
    "supp-au-graveground" to ("Grave Ground" to "Solo Sepulcral"),
    "supp-au-hindsight" to ("Hindsight" to "Visão do Passado"),
    "supp-au-illusorydragon" to ("Illusory Dragon" to "Dragão Ilusório"),
    "supp-au-inflictdoubt" to ("Inflict Doubt" to "Instilar Dúvida"),
    "supp-au-invulnerability" to ("Invulnerability" to "Invulnerabilidade"),
    "supp-au-ironbody" to ("Iron Body" to "Corpo de Ferro"),
    "supp-au-lightningring" to ("Lightning Ring" to "Anel Relampejante"),
    "supp-au-momentofprescience" to ("Moment of Prescience" to "Momento de Presciência"),
    "supp-au-mordenkainenslucubration" to ("Mordenkainen's Lucubration" to "Lucubração de Mordenkainen"),
    "supp-au-negativeenergyflood" to ("Negative Energy Flood" to "Inundação de Energia Negativa"),
    "supp-au-powerwordpain" to ("Power Word Pain" to "Palavra de Poder: Dor"),
    "supp-au-reweavefate" to ("Reweave Fate" to "Recompor o Destino"),
    "supp-au-spiritlantern" to ("Spirit Lantern" to "Lanterna Espiritual"),
    "supp-au-summondinosaur" to ("Summon Dinosaur" to "Invocar Dinossauro"),
    "supp-au-summonplant" to ("Summon Plant" to "Invocar Planta"),
    "supp-au-transfix" to ("Transfix" to "Fixar"),
    "supp-au-uncertainfooting" to ("Uncertain Footing" to "Passos Incertos"),
    "supp-au-visionofelapsingeons" to ("Vision of Elapsing Eons" to "Visão das Eras Passageiras"),
    "supp-au-wailofthebanshee" to ("Wail of the Banshee" to "Lamento da Banshee"),
    "supp-au-wavesofexhaustion" to ("Waves of Exhaustion" to "Ondas de Exaustão"),
    "supp-au-witherandbloom" to ("Wither and Bloom" to "Murchar e Florescer"),
    "supp-au-zoneofamicability" to ("Zone of Amicability" to "Zona de Amabilidade"),
    "supp-frhof-alustrielsmooncloak" to ("Alustriel's Mooncloak" to "Manto Lunar de Alustriel"),
    "supp-frhof-backlash" to ("Backlash" to "Retaliação"),
    "supp-frhof-bladeofdisaster" to ("Blade of Disaster" to "Lâmina do Desastre"),
    "supp-frhof-cacophonicshield" to ("Cacophonic Shield" to "Escudo Cacofônico"),
    "supp-frhof-conjureconstructs" to ("Conjure Constructs" to "Conjurar Construtos"),
    "supp-frhof-deatharmor" to ("Death Armor" to "Armadura da Morte"),
    "supp-frhof-deryanshelpfulhomunculi" to ("Deryan's Helpful Homunculi" to "Homúnculos Prestativos de Deryan"),
    "supp-frhof-dirge" to ("Dirge" to "Canto Fúnebre"),
    "supp-frhof-doomtide" to ("Doomtide" to "Maré da Ruína"),
    "supp-frhof-elminsterseffulgentspheres" to ("Elminster's Effulgent Spheres" to "Esferas Radiantes de Elminster"),
    "supp-frhof-elminsterselusion" to ("Elminster's Elusion" to "Evasão de Elminster"),
    "supp-frhof-holystarofmystra" to ("Holy Star of Mystra" to "Estrela Sagrada de Mystra"),
    "supp-frhof-laeralssilverlance" to ("Laeral's Silver Lance" to "Lança Prateada de Laeral"),
    "supp-frhof-simbulssynostodweomer" to ("Simbul's Synostodweomer" to "Sinostodweômero de Simbul"),
    "supp-frhof-songalselementalsuffusion" to ("Songal's Elemental Suffusion" to "Infusão Elemental de Songal"),
    "supp-frhof-spellfireflare" to ("Spellfire Flare" to "Clarão de Fogo Mágico"),
    "supp-frhof-spellfirestorm" to ("Spellfire Storm" to "Tempestade de Fogo Mágico"),
    "supp-frhof-sylunesviper" to ("Sylune's Viper" to "Víbora de Syluné"),
    "supp-frhof-wardaway" to ("Wardaway" to "Afastamento"),
    // IDs alternativos mantidos por compatibilidade, mas pertencentes à mesma magia dentro da edição.
    "5e-detectar" to ("Detect Magic" to "Detectar Magia"),
    "5e-detectar-magia" to ("Detect Magic" to "Detectar Magia"),
    "5e-boca-encantada" to ("Magic Mouth" to "Boca Encantada"),
    "5e-boca-magica" to ("Magic Mouth" to "Boca Encantada"),
    "55-relampago" to ("Lightning Bolt" to "Relâmpago"),
    "55-desventura" to ("Bane" to "Perdição"),
    "55-perdicao" to ("Bane" to "Perdição"),
    "55-visao-noturna" to ("Darkvision" to "Visão no Escuro"),
    "5e-visao-no-escuro" to ("Darkvision" to "Visão no Escuro"),
    "5e-visao-noturna" to ("Darkvision" to "Visão no Escuro"),
    "55-circulo-da-morte" to ("Circle of Death" to "Círculo da Morte"),
    "55-circulo-morte" to ("Circle of Death" to "Círculo da Morte"),
    "5e-circulo-da-morte" to ("Circle of Death" to "Círculo da Morte"),
    "55-dedo-da-morte" to ("Finger of Death" to "Dedo da Morte"),
    "55-dedo-morte" to ("Finger of Death" to "Dedo da Morte"),
    "5e-dedo-da-morte" to ("Finger of Death" to "Dedo da Morte"),
    "5e-dedo-morte" to ("Finger of Death" to "Dedo da Morte"),
    "55-palavra-de-poder-atordoar" to ("Power Word Stun" to "Palavra de Poder: Atordoar"),
    "55-palavra-poder-atordoar" to ("Power Word Stun" to "Palavra de Poder: Atordoar"),
    "5e-palavra-poder-atordoar" to ("Power Word Stun" to "Palavra de Poder: Atordoar"),
    "5e-palavra-atordoar" to ("Power Word Stun" to "Palavra de Poder: Atordoar"),
    "55-palavra-de-poder-matar" to ("Power Word Kill" to "Palavra de Poder: Matar"),
    "55-palavra-poder-matar" to ("Power Word Kill" to "Palavra de Poder: Matar"),
    "5e-palavra-poder-matar" to ("Power Word Kill" to "Palavra de Poder: Matar"),
    "5e-palavra-matar" to ("Power Word Kill" to "Palavra de Poder: Matar"),
    "55-parar-o-tempo" to ("Time Stop" to "Parar o Tempo"),
    "55-parar-tempo" to ("Time Stop" to "Parar o Tempo"),
    "55-sinal-de-esperanca" to ("Beacon of Hope" to "Sinal de Esperança"),
    "55-farol-esperanca" to ("Beacon of Hope" to "Sinal de Esperança"),
    "5e-sinal-de-esperanca" to ("Beacon of Hope" to "Sinal de Esperança"),
    "5e-farol-esperanca" to ("Beacon of Hope" to "Sinal de Esperança"),
    "55-comunhao-com-natureza" to ("Commune with Nature" to "Comunhão com a Natureza"),
    "55-comunhao-natureza" to ("Commune with Nature" to "Comunhão com a Natureza"),
    "5e-comunhao-com-natureza" to ("Commune with Nature" to "Comunhão com a Natureza"),
    "5e-comunhao-natureza" to ("Commune with Nature" to "Comunhão com a Natureza"),
    "5e-clava-magica" to ("Shillelagh" to "Bordão Místico"),
    "55-sexto-sentido" to ("Foresight" to "Sexto Sentido"),

    // D&D: World of Warcraft Gameplay Expansion — edição 2024/5.5e.
    "supp-wow-arcanepulse" to ("Arcane Pulse" to "Pulso Arcano"),
    "supp-wow-wrath" to ("Wrath" to "Ira"),
    "supp-wow-azurestrike" to ("Azure Strike" to "Golpe Azul"),
    "supp-wow-chainsofice" to ("Chains of Ice" to "Correntes de Gelo"),
    "supp-wow-consumesoul" to ("Consume Soul" to "Consumir Alma"),
    "supp-wow-deathgrip" to ("Death Grip" to "Aperto da Morte"),
    "supp-wow-ebonmight" to ("Ebon Might" to "Poder do Ébano"),
    "supp-wow-entropicembrace" to ("Entropic Embrace" to "Abraço Entrópico"),
    "supp-wow-felrush" to ("Fel Rush" to "Investida Vil"),
    "supp-wow-freezingtrap" to ("Freezing Trap" to "Armadilha Congelante"),
    "supp-wow-frostnova" to ("Frost Nova" to "Nova Gélida"),
    "supp-wow-infernalstrike" to ("Infernal Strike" to "Investida Infernal"),
    "supp-wow-livingflame" to ("Living Flame" to "Chama Viva"),
    "supp-wow-moonfire" to ("Moonfire" to "Fogo Lunar"),
    "supp-wow-runestrike" to ("Rune Strike" to "Golpe Rúnico"),
    "supp-wow-scourgestrike" to ("Scourge Strike" to "Golpe do Flagelo"),
    "supp-wow-shadowwordpain" to ("Shadow Word: Pain" to "Palavra Sombria: Dor"),
    "supp-wow-throwglaive" to ("Throw Glaive" to "Arremesso de Glaive"),
    "supp-wow-vampiricblood" to ("Vampiric Blood" to "Sangue Vampírico"),
    "supp-wow-consecration" to ("Consecration" to "Consagração"),
    "supp-wow-curseofagony" to ("Curse of Agony" to "Maldição da Agonia"),
    "supp-wow-deathanddecay" to ("Death and Decay" to "Morte e Decomposição"),
    "supp-wow-dreambreath" to ("Dream Breath" to "Sopro Onírico"),
    "supp-wow-eruption" to ("Eruption" to "Erupção Ígnea"),
    "supp-wow-eyebeam" to ("Eye Beam" to "Raio Ocular"),
    "supp-wow-feralprowl" to ("Feral Prowl" to "Espreita Feral"),
    "supp-wow-fierybrand" to ("Fiery Brand" to "Marca Flamejante"),
    "supp-wow-frostscythe" to ("Frostscythe" to "Foice Gélida"),
    "supp-wow-roarofursoc" to ("Roar of Ursoc" to "Rugido de Ursoc"),
    "supp-wow-sigilofflame" to ("Sigil of Flame" to "Sigilo de Chamas"),
    "supp-wow-blisteringscales" to ("Blistering Scales" to "Escamas Abrasadoras"),
    "supp-wow-demonspikes" to ("Demon Spikes" to "Espinhos Demoníacos"),
    "supp-wow-emeraldblossom" to ("Emerald Blossom" to "Flor Esmeralda"),
    "supp-wow-flurry" to ("Flurry" to "Rajada Gélida"),
    "supp-wow-guidedprayer" to ("Guided Prayer" to "Prece Guiada"),
    "supp-wow-handofguldan" to ("Hand of Gul'dan" to "Mão de Gul'dan"),
    "supp-wow-leechingstrike" to ("Leeching Strike" to "Golpe Sifonante"),
    "supp-wow-metamorphosis" to ("Metamorphosis" to "Metamorfose Demoníaca"),
    "supp-wow-prayerofmending" to ("Prayer of Mending" to "Oração da Recomposição"),
    "supp-wow-rainoffire" to ("Rain of Fire" to "Chuva de Fogo"),
    "supp-wow-regrowth" to ("Regrowth" to "Rebrota"),
    "supp-wow-remorselesswinter" to ("Remorseless Winter" to "Inverno Implacável"),
    "supp-wow-serpentsting" to ("Serpent Sting" to "Picada de Serpente"),
    "supp-wow-soulreap" to ("Soul Reap" to "Ceifar Alma"),
    "supp-wow-breathofeons" to ("Breath of Eons" to "Sopro dos Éons"),
    "supp-wow-chaosnova" to ("Chaos Nova" to "Nova do Caos"),
    "supp-wow-collapsingstar" to ("Collapsing Star" to "Estrela Colapsante"),
    "supp-wow-divineshield" to ("Divine Shield" to "Escudo Divino"),
    "supp-wow-emberstorm" to ("Emberstorm" to "Tempestade de Brasas"),
    "supp-wow-holynova" to ("Holy Nova" to "Nova Sagrada"),
    "supp-wow-psychichorror" to ("Psychic Horror" to "Horror Psíquico"),
    "supp-wow-starfall" to ("Starfall" to "Chuva Estelar"),
    "supp-wow-timedilation" to ("Time Dilation" to "Dilatação Temporal"),
    "supp-wow-upheaval" to ("Upheaval" to "Abalo"),
    "supp-wow-bonestorm" to ("Bonestorm" to "Tempestade Óssea"),
    "supp-wow-dreamflight" to ("Dream Flight" to "Voo Onírico"),
    "supp-wow-explosivetrap" to ("Explosive Trap" to "Armadilha Explosiva"),
    "supp-wow-innervate" to ("Innervate" to "Estimular"),
    "supp-wow-rescue" to ("Rescue" to "Resgate"),
    "supp-wow-shatteringstar" to ("Shattering Star" to "Estrela Estilhaçante"),
    "supp-wow-sigilofchains" to ("Sigil of Chains" to "Sigilo das Correntes"),
    "supp-wow-voideruption" to ("Void Eruption" to "Erupção do Vazio"),
    "supp-wow-azuresweep" to ("Azure Sweep" to "Varredura Azul"),
    "supp-wow-combustion" to ("Combustion" to "Combustão"),
    "supp-wow-tranquility" to ("Tranquility" to "Tranquilidade"),
    "supp-wow-laywaste" to ("Lay Waste" to "Devastação"),
    "supp-wow-treeoflife" to ("Tree of Life" to "Árvore da Vida"),
    "supp-wow-apotheosis" to ("Apotheosis" to "Apoteose"),
    "supp-wow-masspolymorph" to ("Mass Polymorph" to "Metamorfose em Massa (WoW)"),
)

private val explicitRitualSpellIds = setOf(
    "5e-detectar",
    "supp-xge-ceremony",
    "supp-xge-skywrite",
    "supp-egw-wristpocket",
    "supp-au-duelingground",
    "supp-frhof-deryanshelpfulhomunculi",
    "supp-efa-homunculusservant"
)

private fun LibrarySpell.withRitualMetadata(): LibrarySpell {
    val markedAsRitual = ritual ||
        castingTime.contains("ritual", ignoreCase = true) ||
        id in explicitRitualSpellIds ||
        attack?.contains("pode ser conjurada como ritual", ignoreCase = true) == true ||
        mechanics?.contains("pode ser conjurada como ritual", ignoreCase = true) == true

    return copy(
        ritual = markedAsRitual,
        attack = if (id == "supp-egw-wristpocket" &&
            attack?.contains("pode ser conjurada como ritual", ignoreCase = true) == true
        ) null else attack
    )
}

private fun LibrarySpell.withCanonicalPtBrName(): LibrarySpell {
    val canonical = canonicalPtBrSpellNames[id] ?: return this
    return copy(englishName = canonical.first, name = canonical.second)
}

private fun LibrarySpell.withCompletedSpellRules(): LibrarySpell = when (id) {
    "5e-repreensao-infernal" -> copy(
        mechanics = "Você conjura esta magia como Reação quando uma criatura que você possa ver a até 18 m causa dano a você. A criatura que causou o dano faz um teste de Destreza; sofre 2d10 de dano de fogo em falha ou metade em sucesso."
    )
    "5e-circulo-morte" -> copy(
        mechanics = "Uma esfera de energia negativa de 18 m de raio se expande a partir de um ponto dentro do alcance. Cada criatura na área faz o teste de Constituição; sofre 8d6 de dano necrótico em falha ou metade em sucesso. A progressão de níveis superiores já registrada aumenta o dano em 2d6 por nível de espaço acima do 6º."
    )
    "5e-tempestade-fogo" -> copy(
        mechanics = "A área pode ser formada por até dez cubos de 3 m, organizados como você desejar, desde que cada cubo compartilhe ao menos uma face com outro. Cada criatura na área faz o teste de Destreza e sofre 7d10 de dano de fogo em falha ou metade em sucesso. A magia danifica objetos e incendeia objetos inflamáveis que não estejam sendo vestidos ou carregados; você pode escolher deixar a vida vegetal ilesa.",
        higherLevels = higherLevels ?: "+1d10 de dano por nível do espaço acima do 7º."
    )
    "5e-nuvem-incendiaria" -> copy(
        mechanics = "A nuvem se espalha ao redor de esquinas e deixa a área Pesadamente Obscurecida. Quando aparece, cada criatura nela faz o teste de Destreza; também faz o teste quando entra na área pela primeira vez em um turno ou termina o turno nela. Em falha, sofre 10d8 de dano de fogo; em sucesso, metade. Uma criatura só faz esse teste uma vez por turno. No início de cada um dos seus turnos, a nuvem se move 3 m em uma direção à sua escolha, afastando-se de você. Um vento moderado ou mais forte dispersa a nuvem."
    )
    "5e-chuva-meteoros" -> copy(
        mechanics = "Escolha quatro pontos que possa ver dentro do alcance. Cada criatura em uma esfera de 12 m de raio centrada em qualquer um desses pontos faz o teste de Destreza; sofre 20d6 de dano de fogo e 20d6 de dano de concussão em falha ou metade em sucesso. Uma criatura na área de mais de uma esfera é afetada apenas uma vez. Objetos não mágicos na área também sofrem o dano, e objetos inflamáveis que não estejam sendo vestidos ou carregados pegam fogo."
    )
    "55-porta-dimensional" -> copy(
        damageOrHealing = "4d6 de dano de força a cada criatura transportada se o destino estiver ocupado ou totalmente preenchido por objetos."
    )
    "55-sonho" -> copy(
        damageOrHealing = "3d6 de dano psíquico ao despertar, se falhar no teste de Sabedoria contra o mensageiro aterrorizante.",
        savingThrow = "Sabedoria; falha: o alvo não recebe benefício do descanso e sofre 3d6 de dano psíquico ao despertar.",
        mechanics = "Escolha uma criatura que você conheça e que esteja no mesmo plano. Você ou uma criatura voluntária tocada entra em transe, fica Incapacitada e tem deslocamento 0 para agir como mensageiro dos sonhos. Se o alvo estiver dormindo, o mensageiro aparece no sonho e pode conversar e moldar o cenário durante a duração; o alvo recorda o sonho ao acordar. Se estiver acordado quando a magia for conjurada, o mensageiro sabe disso e pode encerrar o transe e a magia ou esperar até o alvo dormir. O mensageiro pode sair do transe quando quiser, encerrando a magia. Se você tornar o mensageiro aterrorizante, ele pode transmitir uma mensagem de até dez palavras; então o alvo faz o teste de Sabedoria. Em falha, não recebe benefício do descanso e sofre 3d6 de dano psíquico ao despertar."
    )
    "55-maldicao" -> copy(
        damageOrHealing = "Opção da maldição: 1d8 de dano necrótico adicional sempre que você acerta o alvo com um ataque ou uma magia."
    )
    "55-conjurar-celestial" -> copy(
        higherLevels = "+1d12 para a cura e para o dano por nível do espaço acima do 7º.",
        mechanics = "O espírito se manifesta como um cilindro de luz de 3 m de raio e 12 m de altura, centrado em um ponto no alcance. Para cada criatura que você possa ver no cilindro quando ele surge, escolha Luz Curativa (recupera 4d12 + seu modificador de conjuração PV) ou Luz Solarizante (teste de Destreza; falha: 6d12 de dano radiante, sucesso: metade). O cilindro emite Luz Plena. Até a magia terminar, quando você se mover no seu turno, também pode mover o cilindro até 9 m. Sempre que o cilindro se mover para o espaço de uma criatura que você possa ver, ou quando uma criatura que você possa ver entrar no cilindro ou terminar o turno nele, você pode banhá-la em uma das luzes. Uma criatura só pode ser afetada por esta magia uma vez por turno."
    )
    "55-dedo-morte" -> copy(
        damageOrHealing = "7d8 + 30 de dano necrótico",
        savingThrow = "Constituição; falha: 7d8 + 30 de dano necrótico; sucesso: metade.",
        mechanics = "Uma criatura que você possa ver no alcance faz um teste de Constituição. Em falha, sofre 7d8 + 30 de dano necrótico; em sucesso, sofre metade. Se um Humanoide morrer por causa desta magia, ele se ergue como Zumbi no início do seu próximo turno e segue suas ordens verbais."
    )
    "55-jaula-forca" -> copy(
        duration = "Concentração, até 1 hora",
        savingThrow = "Carisma, somente quando uma criatura presa tenta escapar por teletransporte ou viagem planar.",
        mechanics = "Uma prisão imóvel e Invisível de força surge ao redor da área escolhida. Escolha jaula (cubo de até 6 m de lado, barras de 1,3 cm separadas por 1,3 cm) ou caixa sólida (cubo de até 3 m de lado). Criaturas completamente dentro ficam presas; as que estiverem parcialmente dentro ou não couberem são empurradas para fora. Na jaula, magias podem atravessar as barras; na caixa, matéria não atravessa e magias não podem ser conjuradas para dentro ou para fora. A criatura não pode sair por meios não mágicos. Para escapar por teletransporte ou viagem planar, faz teste de Carisma: sucesso permite sair; falha desperdiça a magia ou efeito. A prisão alcança o Plano Etéreo e bloqueia viagem etérea. Dissipar Magia não a encerra."
    )
    "55-palavra-divina" -> copy(
        savingThrow = "Carisma; falha aplica o efeito conforme os PV atuais. Celestiais, Elementais, Fadas e Corruptores que falhem também são enviados ao plano de origem.",
        mechanics = "Cada criatura escolhida a até 9 m faz um teste de Carisma. Em falha, se tiver 0–20 PV, morre; com 21–30 PV, fica Cega, Surda e Atordoada por 1 hora; com 31–40 PV, fica Cega e Surda por 10 minutos; com 41–50 PV, fica Surda por 1 minuto. Criaturas com mais de 50 PV não sofrem esses efeitos. Independentemente dos PV, um Celestial, Elemental, Feérico ou Corruptor que falhe é enviado ao plano de origem e não pode retornar ao plano atual por 24 horas, salvo por Desejo."
    )
    "55-simbolo" -> copy(
        mechanics = "Inscreva o glifo em uma superfície ou dentro de um objeto que possa ser fechado. Ele ocupa até 3 m de diâmetro; se estiver em um objeto, movê-lo mais de 3 m do local da conjuração quebra o glifo sem ativá-lo. O glifo é quase imperceptível e exige Percepção (Sabedoria) contra sua CD para ser notado. Defina o gatilho e as criaturas que o ativam ou ignoram (por exemplo, quem disser uma senha). Escolha um efeito: Morte (teste de Constituição; 10d10 necrótico, metade em sucesso); Discórdia (Sabedoria; em falha, discute por 1 minuto, sem comunicação significativa e com Desvantagem em ataques e testes de habilidade); Medo (Sabedoria; Amedrontado por 1 minuto e deve se afastar pelo menos 9 m em cada turno se puder); Dor (Constituição; Incapacitado por 1 minuto); Sono (Sabedoria; Inconsciente por 10 minutos, acorda se sofrer dano ou for sacudido com uma ação); ou Atordoamento (Sabedoria; Atordoado por 1 minuto). Quando ativado, o glifo brilha e preenche uma esfera de 18 m de raio com Penumbra por 10 minutos; afeta criaturas presentes, as que entram pela primeira vez em um turno e as que terminam o turno na área. Uma criatura só é afetada uma vez por turno. A magia termina depois desses 10 minutos."
    )
    "55-miragem-arcana" -> copy(
        description = "Você faz uma área de terreno de até 1 milha quadrada parecer, soar, cheirar e até ser sentida pelo tato como outro tipo de terreno.",
        areaOfEffect = "Área de até 1 milha quadrada (aproximadamente 2,59 km²)",
        mechanics = "Altere a aparência do terreno e de estruturas existentes ou acrescente estruturas ilusórias; a magia não disfarça, oculta nem cria criaturas. A ilusão inclui efeitos visuais, audíveis, táteis e olfativos, podendo transformar terreno normal em Terreno Difícil ou o contrário. Partes do terreno ilusório removidas da área desaparecem imediatamente. Visão da Verdade revela o terreno real, mas os outros elementos sensoriais da ilusão permanecem."
    )
    "55-eterealidade" -> copy(
        higherLevels = null
    )
    "55-teletransporte" -> copy(
        damageOrHealing = "Contratempo: 3d10 de dano de força para cada criatura transportada ou para o objeto-alvo.",
        mechanics = "Transporte você e até oito criaturas voluntárias que possa ver a até 3 m, ou um único objeto visível Grande ou menor que não esteja sendo vestido ou carregado por uma criatura não voluntária. O destino deve ser conhecido e estar no mesmo plano. O Mestre rola 1d100 conforme a familiaridade: círculo permanente conhecido ou objeto vinculado ao destino = chegada certa; muito familiar: 01–05 contratempo, 06–13 área semelhante, 14–24 fora do alvo, 25–00 no alvo; visto casualmente: 01–33 contratempo, 34–43 área semelhante, 44–53 fora do alvo, 54–00 no alvo; visto uma vez ou descrito: 01–43 contratempo, 44–53 área semelhante, 54–73 fora do alvo, 74–00 no alvo; destino falso: 01–50 contratempo, 51–00 área semelhante. Em contratempo, cada criatura transportada ou o objeto sofre 3d10 de dano de força e o Mestre rola novamente, podendo ocorrer mais de um contratempo. Em área semelhante, o grupo ou objeto surge no local mais próximo visualmente ou tematicamente parecido. Fora do alvo, surge a 2d12 milhas em direção aleatória (1 leste, 2 sudeste, 3 sul, 4 sudoeste, 5 oeste, 6 noroeste, 7 norte, 8 nordeste). No alvo, chega ao destino escolhido."
    )
    "55-bola-fogo-adiavel" -> copy(
        higherLevels = "O dano-base aumenta em 1d6 por nível do espaço acima do 7º.",
        mechanics = "Um raio amarelo se concentra em uma esfera luminosa no ponto escolhido. A esfera começa com 12d6 de dano de fogo e acumula +1d6 ao final de cada um dos seus turnos enquanto você mantiver a Concentração. Quando a magia termina, explode em uma esfera de 6 m de raio; cada criatura na área faz teste de Destreza e sofre o dano acumulado em falha ou metade em sucesso. Uma criatura que toque a esfera antes da explosão faz teste de Destreza: em falha, a magia termina e explode; em sucesso, pode arremessar a esfera até 12 m. Se a esfera arremessada entrar no espaço de uma criatura ou colidir com objeto sólido, explode. Objetos inflamáveis na explosão que não estejam sendo vestidos ou carregados começam a queimar."
    )
    "55-espada-arcana" -> copy(
        name = "Espada de Mordenkainen",
        englishName = "Mordenkainen's Sword",
        range = "27 m",
        components = "V, S, M (uma espada em miniatura no valor mínimo de 250 PO)",
        duration = "1 minuto",
        description = "Você cria uma espada espectral que flutua no alcance e ataca quando você a comanda.",
        damageOrHealing = "4d12 + seu modificador de conjuração de dano de força por acerto.",
        attack = "Ataque mágico corpo a corpo.",
        mechanics = "Quando a espada aparece, faça um ataque mágico corpo a corpo contra um alvo a até 1,5 m dela. Em acerto, causa 4d12 + seu modificador de conjuração de dano de força. Nos turnos seguintes, você pode usar uma Ação Bônus para mover a espada até 9 m para um espaço que possa ver e repetir o ataque contra o mesmo alvo ou outro. A magia não exige Concentração."
    )
    "55-encontrar-montaria" -> copy(
        attack = "Ataque corpo a corpo da Montaria Sobrenatural, usando seu bônus de ataque mágico.",
        damageOrHealing = "1d8 + nível do espaço usado; tipo Radiante (Celestial), Psíquico (Feérico) ou Necrótico (Corruptor)."
    )
    else -> this
}


private fun LibrarySpell.withCompletedSupplementMechanics(): LibrarySpell = when (id) {
    // Xanathar's Guide to Everything — fichas suplementares de 7º círculo.
    "supp-xge-crownofstars" -> copy(
        description = "Sete orbes estelares orbitam sua cabeça. Você pode lançar cada orbe contra um alvo à distância, causando dano radiante.",
        areaOfEffect = "Alvo: uma criatura ou objeto visível a até 36 m; luz emitida pelos orbes restantes",
        damageOrHealing = "4d12 de dano radiante por acerto",
        attack = "Ataque mágico à distância, usando uma Ação Bônus; o orbe é gasto mesmo se errar",
        mechanics = "Sete orbes luminosos aparecem e orbitam sua cabeça por até 1 hora. Como Ação Bônus, escolha uma criatura ou objeto a até 36 m e faça um ataque mágico à distância; em acerto, causa 4d12 de dano radiante. O orbe é gasto, independentemente de acertar. A magia termina antecipadamente quando o último orbe é gasto. Com quatro ou mais orbes restantes, eles emitem Luz Plena em 9 m e Penumbra por mais 9 m; com um a três orbes restantes, emitem apenas Penumbra em 9 m.",
        higherLevels = "Ao usar um espaço de 8º círculo ou superior, cria dois orbes adicionais por nível do espaço acima do 7º."
    )
    "supp-xge-powerwordpain" -> copy(
        description = "Uma palavra de poder inflige dor incapacitante a uma criatura enfraquecida, dificultando seus movimentos, ações e conjuração.",
        savingThrow = "Constituição: ao tentar conjurar uma magia e no fim de cada turno enquanto estiver sob o efeito.",
        mechanics = "Escolha uma criatura que possa ver no alcance. Se ela tiver 100 PV ou menos, fica sob dor incapacitante; uma criatura imune à condição Enfeitiçado não é afetada. Se tiver mais de 100 PV, nada acontece. Enquanto sofrer a dor, seu deslocamento máximo é 3 m e ela tem Desvantagem em jogadas de ataque, testes de atributo e salvaguardas, exceto salvaguardas de Constituição. Sempre que tentar conjurar uma magia, primeiro deve passar em um teste de resistência de Constituição; em falha, a conjuração falha e a magia é desperdiçada. No fim de cada um dos turnos dela, pode repetir o teste de Constituição; em sucesso, a dor termina."
    )
    "supp-xge-templeofthegods" -> copy(
        description = "Você ergue um templo mágico dedicado ao símbolo sagrado usado na conjuração, protegendo o interior e favorecendo a recuperação de quem estiver dentro.",
        areaOfEffect = "Cubo desocupado de até 36 m de lado",
        savingThrow = "Carisma para criaturas dos tipos escolhidos que tentem entrar no templo.",
        mechanics = "O templo surge no solo em um espaço desocupado que caiba em um cubo de até 36 m de lado e permanece por 24 horas. Você define a aparência; o interior é fechado por piso, paredes e teto, com uma porta e quantas janelas desejar. Apenas você e as criaturas designadas na conjuração podem abrir ou fechar a porta. Escolha um ou mais tipos entre Celestiais, Elementais, Fadas, Corruptores e Mortos-vivos. Uma criatura escolhida que tente entrar faz salvaguarda de Carisma; em falha, não pode entrar por 24 horas. Mesmo se entrar, subtrai 1d4 de suas jogadas de ataque, testes de atributo e salvaguardas enquanto estiver dentro. Sensores criados por magias de Adivinhação não podem aparecer no templo, e criaturas em seu interior não podem ser alvos de magias de Adivinhação. Sempre que uma criatura dentro recuperar PV por uma magia de 1º círculo ou superior, recupera PV adicionais iguais ao seu modificador de Sabedoria (mínimo 1). A estrutura é feita de força opaca que se estende ao Plano Etéreo: nada atravessa fisicamente o exterior, e viagem etérea não permite entrar. Dissipar Magia e Campo Antimagia não a afetam; Desintegrar a destrói instantaneamente. Conjurar o templo no mesmo local diariamente durante um ano torna o efeito permanente."
    )
    "supp-xge-whirlwind" -> copy(
        description = "Um redemoinho móvel suga objetos soltos, fere criaturas e pode prendê-las no ar enquanto atravessa o terreno.",
        components = "V, M (um pedaço de palha)",
        areaOfEffect = "Cilindro de 3 m de raio e 9 m de altura",
        damageOrHealing = "10d6 de dano contundente",
        savingThrow = "Destreza para evitar o dano; Força para evitar ficar Contido; teste de Força ou Destreza para escapar.",
        mechanics = "Um redemoinho surge em um ponto no solo que você possa ver no alcance. Ele forma um cilindro de 3 m de raio e 9 m de altura. Até a magia terminar, você pode usar sua ação para mover o redemoinho até 9 m pelo solo. Ele suga objetos Médios ou menores que não estejam presos a algo nem sejam vestidos ou carregados. Uma criatura faz salvaguarda de Destreza na primeira vez em cada turno que entrar no redemoinho ou quando ele entrar no espaço dela, inclusive quando surge; sofre 10d6 de dano contundente em falha ou metade em sucesso. Uma criatura Grande ou menor que falhar também faz salvaguarda de Força; em falha, fica Contida no redemoinho. No início de cada turno enquanto estiver Contida, sobe 1,5 m, até chegar ao topo, e acompanha o movimento do redemoinho. Quando a magia termina, cai, a menos que consiga permanecer no ar. Uma criatura Contida pode usar uma ação para fazer um teste de Força ou Destreza contra sua CD de magia; em sucesso, deixa de ficar Contida e é arremessada a 3d6 × 3 m em uma direção aleatória."
    )
    "supp-au-auraofevasion" -> copy(
        areaOfEffect = areaOfEffect ?: "Emanação de 9 m centrada em você",
        mechanics = mechanics ?: "Você e as criaturas aliadas escolhidas na emanação têm Vantagem em testes de resistência de Destreza. Quando uma criatura protegida é bem-sucedida no teste, não sofre dano; quando falha, sofre apenas metade do dano."
    )
    "supp-au-detonate" -> copy(
        damageOrHealing = damageOrHealing ?: "Dano de fogo na explosão inicial e na explosão secundária",
        savingThrow = savingThrow ?: "Constituição contra a explosão inicial; Destreza contra a explosão secundária",
        mechanics = mechanics ?: "Escolha uma criatura como alvo. Ela faz o teste de resistência contra a explosão inicial; em falha, sofre o dano inicial. Em seguida, a explosão secundária atinge a área ao redor do alvo, independentemente do resultado do primeiro teste. Cada criatura na área faz o teste de Destreza. Se o alvo morrer em consequência do dano inicial, as outras criaturas fazem o teste da explosão secundária com Desvantagem."
    )
    "supp-au-distorteddistance" -> copy(
        areaOfEffect = areaOfEffect ?: "Esfera de 18 m de raio",
        mechanics = mechanics ?: "Você distorce o espaço em uma esfera de 18 m de raio. Quando uma criatura entra na área ou termina o turno nela, você pode afetá-la. Contra uma criatura hostil, imponha um teste de resistência de Inteligência; em falha, ela sofre dano psíquico e a esfera funciona como terreno difícil para ela. Em vez disso, quando a criatura for aliada, você pode aumentar temporariamente o deslocamento dela em 6 m."
    )
    "supp-au-fracturedawareness" -> copy(
        mechanics = mechanics ?: "Uma criatura faz um teste de resistência de Inteligência. Em falha, sofre dano psíquico e fica com Desvantagem em todos os testes de d20 por 1 minuto. A criatura pode repetir o teste de resistência ao final de cada um dos turnos dela; enquanto estiver sob o efeito, faz essa tentativa com Desvantagem."
    )
    "supp-au-lightningring" -> copy(
        areaOfEffect = areaOfEffect ?: "Emanação de 3 m centrada em você",
        damageOrHealing = damageOrHealing ?: "3d6 elétrico + 3d6 trovejante; feixe: 6d6 elétrico",
        mechanics = mechanics ?: "Como Ação Bônus, você cria uma emanação de 3 m ao seu redor. Uma criatura hostil que entre na emanação, termine o turno nela ou seja alcançada quando você mover a emanação para o espaço dela faz um teste de resistência de Constituição; em falha, sofre 3d6 de dano elétrico e 3d6 de dano trovejante. Enquanto a magia durar, você também pode usar uma Ação Mágica para disparar um raio em uma linha de 18 m; cada criatura na linha faz um teste de resistência de Destreza, sofrendo 6d6 de dano elétrico em falha."
    )
    "supp-au-momentofprescience" -> copy(
        mechanics = mechanics ?: "A magia permite alterar um resultado decisivo: quando uma jogada de ataque de um inimigo acerta você, o resultado do inimigo pode ser tratado como 1; quando você falha em um teste de d20, pode tratar o resultado como 20. Aplique apenas uma dessas alterações por ativação, conforme o gatilho descrito na magia."
    )
    "supp-au-mordenkainenslucubration" -> copy(
        mechanics = mechanics ?: "Você gasta um espaço de magia de 5º círculo para recuperar até dois espaços de magia gastos de 2º círculo ou inferior. A soma dos níveis dos espaços recuperados não pode ultrapassar o limite estabelecido pela magia."
    )
    "supp-au-spiritlantern" -> copy(
        areaOfEffect = areaOfEffect ?: "Luz plena e penumbra em raio de 18 m",
        mechanics = mechanics ?: "Uma lanterna espectral flutua acima de sua cabeça e emite Penumbra em um raio de 18 m por 10 minutos. Quando uma criatura morre na área iluminada, um fragmento de sua alma é absorvido pela lanterna; ela comporta até seu modificador de habilidade de conjuração em fragmentos. Como Ação Bônus, gaste um fragmento para escolher um dos efeitos: uma criatura a até 18 m faz um teste de resistência de Constituição, sofrendo 4d8 + seu modificador de habilidade de conjuração de dano necrótico em falha ou metade em sucesso; um Morto-vivo a até 18 m recupera 4d8 + o modificador de habilidade de conjuração PV; ou uma criatura aliada a até 18 m fica protegida, impondo Desvantagem nas jogadas de ataque contra ela até o início do seu próximo turno."
    )
    "supp-au-summondinosaur" -> copy(
        mechanics = mechanics ?: "Você invoca um espírito dinossauro em um espaço desocupado visível no alcance e escolhe a forma de Anquilossauro, Tricerátopo ou Tiranossauro; a escolha determina os traços do bloco de estatísticas. O espírito é aliado seu e dos seus companheiros, compartilha sua Iniciativa e age imediatamente depois de você. Obedece a comandos verbais sem exigir ação; se não receber comando, usa a ação Esquivar e se desloca para evitar perigo. Desaparece ao chegar a 0 PV ou quando a magia termina. Ao usar um espaço superior, use o nível do espaço nos valores escaláveis do bloco de estatísticas."
    )
    "supp-au-wailofthebanshee" -> copy(
        mechanics = mechanics ?: "Você pode atingir até dez criaturas com um grito sobrenatural. Os alvos fazem o teste de resistência de Constituição indicado pela magia; o efeito causa dano e pode deixá-los Surdos. Uma criatura que tenha 50 pontos de vida ou menos é morta instantaneamente pelo efeito, conforme a regra específica da magia."
    )
    "supp-au-wavesofexhaustion" -> copy(
        areaOfEffect = areaOfEffect ?: "Cone de 18 m",
        savingThrow = "Constituição; falha: recebe 1 nível de Exaustão",
        mechanics = mechanics ?: "Você envolve o corpo em um halo de luz cinzenta. Enquanto mantiver a Concentração, pode usar uma Ação Mágica para emitir um cone de 18 m. Cada criatura na área faz um teste de resistência de Constituição; em falha, recebe 1 nível de Exaustão. A magia não pode elevar uma criatura acima do 4º nível de Exaustão. Os níveis de Exaustão concedidos por esta magia são removidos quando ela termina."
    )
    "supp-au-inflictdoubt" -> copy(
        mechanics = mechanics ?: "Uma criatura no alcance faz um teste de resistência de Sabedoria. Em falha, fica com Desvantagem em testes de d20 enquanto a magia durar. Diferentemente de Fractured Awareness, este efeito não causa dano."
    )
    "supp-au-catnap" -> copy(
        mechanics = mechanics ?: "Escolha até três criaturas voluntárias no alcance. Cada alvo fica Inconsciente por até 10 minutos. Uma criatura acorda se sofrer dano ou se alguém usar uma ação para sacudi-la ou esbofeteá-la. Um alvo que permaneça dormindo durante toda a duração conclui um Descanso Curto."
    )
    "supp-au-enervation" -> copy(
        damageOrHealing = "6d8 de dano necrótico inicial; 2d8 de dano necrótico em cada ativação posterior",
        savingThrow = "Destreza; sucesso: metade do dano inicial e a magia termina",
        mechanics = mechanics ?: "Uma criatura visível no alcance faz um teste de resistência de Destreza. Em falha, sofre 6d8 de dano necrótico; em sucesso, sofre metade do dano e a magia termina. Se falhar, enquanto mantiver a Concentração, você pode usar uma Ação Bônus em turnos posteriores para causar automaticamente mais 2d8 de dano necrótico ao alvo, sem novo teste. Sempre que a magia causa dano, você recupera PV iguais à metade do dano necrótico causado. A magia termina se o alvo sair do alcance, obtiver Cobertura Total ou a Concentração acabar."
    )
    "supp-au-illusorydragon" -> copy(
        areaOfEffect = "Dragão sombrio Enorme; cone de 18 m para o sopro",
        damageOrHealing = "6d6 de dano ácido, frio, fogo, elétrico, necrótico ou veneno",
        savingThrow = "Sabedoria para evitar Amedrontado e soltar objetos; Inteligência contra o sopro, metade do dano em sucesso",
        mechanics = "Você reúne sombras do Pendor das Sombras e cria um dragão sombrio Enorme em um espaço desocupado que possa ver no alcance. A ilusão ocupa seu espaço como uma criatura e é tangível, mas é Imune a todos os danos e condições. Quando surge, cada inimigo que possa vê-la faz um teste de resistência de Sabedoria; em falha, solta tudo o que estiver segurando e fica Amedrontado pela duração. Se uma criatura Amedrontada terminar o turno em um espaço sem linha de visão para o dragão, repete o teste, encerrando a condição em sucesso. Como Ação Bônus, você move a ilusão até 18 m; em qualquer ponto desse movimento, pode fazê-la exalar energia em um cone de 18 m. Cada criatura no cone faz um teste de resistência de Inteligência, sofrendo 6d6 de dano do tipo escolhido ao criar o dragão em falha ou metade em sucesso. Uma criatura pode usar a ação Estudar para examinar a ilusão e fazer um teste de Inteligência (Investigação) contra sua CD de magia. Em sucesso, enxerga através da imagem e tem Vantagem nas salvaguardas para encerrar o medo causado por ela e para resistir ao sopro."
    )
    "supp-au-powerwordpain" -> copy(
        damageOrHealing = "6d8 de dano de força",
        savingThrow = "Constituição para encerrar a condição Enfeitiçado ao fim do turno ou evitar a dissipação de uma magia conjurada",
        mechanics = mechanics ?: "Uma criatura visível no alcance sofre 6d8 de dano de força. Se tiver 100 PV ou menos, também fica Enfeitiçada por até 1 minuto; se tiver mais de 100 PV, sofre apenas o dano. Enquanto Enfeitiçada, seu deslocamento não pode exceder 3 m e ela tem Desvantagem em testes de d20, exceto salvaguardas de Constituição. Quando tenta conjurar uma magia, deve primeiro passar em um teste de resistência de Constituição; em falha, a magia se dissipa sem efeito e a ação, ação bônus ou Reação usada é desperdiçada, mas o espaço de magia não é gasto. No fim de cada turno, o alvo repete o teste de Constituição, encerrando o efeito em sucesso."
    )

    "supp-au-invulnerability" -> copy(
        mechanics = mechanics ?: "Enquanto mantiver a Concentração, você fica Imune a todo dano. A Imunidade termina imediatamente quando a magia acaba, seja ao atingir o limite de duração, perder a Concentração ou encerrá-la voluntariamente."
    )
    "supp-au-negativeenergyflood" -> copy(
        damageOrHealing = "3d10 + 25 de dano necrótico; 3d10 PV temporários se o alvo for Morto-vivo",
        savingThrow = "Constituição; metade do dano em sucesso",
        mechanics = mechanics ?: "Você lança fitas de energia negativa contra uma criatura visível no alcance. Se o alvo não for Morto-vivo, faz um teste de resistência de Constituição: sofre 3d10 + 25 de dano necrótico em falha ou metade em sucesso. Um Humanoide morto por esta magia ergue-se no início do seu próximo turno como um Zumbi que segue suas ordens verbais por 24 horas; depois disso, age segundo sua natureza. Se o alvo for Morto-vivo, não sofre dano e recebe 3d10 pontos de vida temporários."
    )
    "supp-au-witherandbloom" -> copy(
        areaOfEffect = areaOfEffect ?: "Esfera de 3 m de raio",
        damageOrHealing = "3d6 de dano necrótico; cura igual ao resultado de um Dado de Vida não gasto + modificador de conjuração",
        savingThrow = "Constituição; metade do dano em sucesso",
        mechanics = mechanics ?: "Escolha criaturas na esfera de 3 m de raio. Cada alvo faz um teste de resistência de Constituição; sofre 3d6 de dano necrótico em falha ou metade em sucesso. Plantas não mágicas na área murcham. Você também escolhe uma criatura na área para gastar um Dado de Vida não gasto; ela rola o dado e recupera PV iguais ao resultado + seu modificador de habilidade de conjuração. O modificador é adicionado apenas uma vez, mesmo quando a magia é aprimorada."
    )
    "supp-au-transfix" -> copy(
        savingThrow = "Carisma; falha: fica Enfeitiçado e Incapacitado",
        damageOrHealing = "4d8 de dano psíquico quando o alvo se aproxima a 1,5 m ou termina o turno nessa distância",
        mechanics = mechanics ?: "Escolha uma criatura visível no alcance. Ela faz um teste de resistência de Carisma; em falha, fica Enfeitiçada e Incapacitada pela sua presença sobrenatural. Enquanto estiver afetada, se entrar a até 1,5 m de você ou terminar o turno nessa distância, sofre 4d8 de dano psíquico. O efeito dura enquanto você mantiver a Concentração, até o limite indicado pela magia."
    )


    // Tasha's Cauldron of Everything — revisão individual das 21 entradas do catálogo.
    "supp-tce-bladeofdisaster" -> copy(
        areaOfEffect = "Fenda planar de cerca de 0,9 m em espaço desocupado visível a até 18 m",
        damageOrHealing = "4d12 de dano de força por acerto; 12d12 em acerto crítico",
        attack = "Até dois ataques mágicos corpo a corpo por ativação; crítico com resultado 18–20",
        mechanics = "Você cria uma fenda planar em forma de lâmina, com cerca de 0,9 m, em um espaço desocupado visível no alcance. Ao conjurar e, depois, como Ação Bônus após mover a lâmina até 9 m para outro espaço desocupado visível, faça até dois ataques mágicos corpo a corpo contra criaturas, objetos soltos ou estruturas a até 1,5 m dela. Cada acerto causa 4d12 de dano de força. Um resultado 18, 19 ou 20 no d20 é acerto crítico e causa 12d12 de dano de força no total. A lâmina atravessa barreiras sem danificá-las."
    )
    "supp-tce-boomingblade" -> copy(
        components = "S, M (uma arma corpo a corpo no valor de pelo menos 1 peça de prata)",
        areaOfEffect = "Alvo a até 1,5 m; energia trovejante acompanha o alvo",
        damageOrHealing = "Dano adicional de trovejante conforme o nível do personagem; veja a progressão",
        attack = "Ataque corpo a corpo com uma arma usada na conjuração",
        mechanics = "Você brandia a arma usada na conjuração e faz um ataque corpo a corpo com ela contra uma criatura a até 1,5 m. Em acerto, o alvo sofre os efeitos normais do ataque. Até o início do seu próximo turno, se o alvo se mover voluntariamente pelo menos 1,5 m, sofre dano trovejante adicional. O deslocamento involuntário não ativa esse dano."
        ,higherLevels = "No 5º nível: +1d8 trovejante no ataque e 2d8 se o alvo se mover; no 11º nível: 2d8 no ataque e 3d8 ao se mover; no 17º nível: 3d8 no ataque e 4d8 ao se mover."
    )
    "supp-tce-dreamoftheblueveil" -> copy(
        areaOfEffect = "Você e até oito criaturas voluntárias a até 6 m",
        components = "V, S, M (um item mágico originário do mundo de destino ou uma criatura voluntária nascida nele)",
        mechanics = "Você e até oito criaturas voluntárias no alcance ficam Inconscientes por até 6 horas e vivenciam visões de outro mundo do Plano Material. Se a magia completar toda a duração, cada participante atravessa uma cortina azul nas visões e é transportado física e mentalmente para esse mundo. Você precisa conhecer a existência do mundo de destino e possuir um item mágico originário dele; o destino será um local seguro a até 1,6 km de onde o item foi criado. Alternativamente, uma das criaturas afetadas pode ter nascido nesse mundo, e o destino será um local seguro a até 1,6 km do local de nascimento. Se um participante sofrer dano, a magia termina para ele e ele não é transportado. Se você sofrer dano, a magia termina para todos, sem transporte."
    )
    "supp-tce-greenflameblade" -> copy(
        components = "S, M (uma arma corpo a corpo no valor de pelo menos 1 peça de prata)",
        areaOfEffect = "Alvo principal a até 1,5 m; segundo alvo a até 1,5 m do primeiro",
        damageOrHealing = "Dano de fogo no segundo alvo igual ao modificador de conjuração; dano adicional no ataque principal a partir do 5º nível",
        attack = "Ataque corpo a corpo com uma arma usada na conjuração",
        mechanics = "Você brandia a arma usada na conjuração e faz um ataque corpo a corpo contra uma criatura a até 1,5 m. Em acerto, o alvo sofre os efeitos normais do ataque, e você pode fazer chamas verdes saltarem para outra criatura à sua escolha que possa ver a até 1,5 m do primeiro alvo. A segunda criatura sofre dano de fogo igual ao seu modificador de habilidade de conjuração (mínimo de 1)."
        ,higherLevels = "No 5º nível: o ataque principal causa +1d8 de fogo e o segundo alvo sofre 1d8 + modificador de conjuração; no 11º nível, os valores passam a 2d8 e 2d8 + modificador; no 17º nível, 3d8 e 3d8 + modificador."
    )
    "supp-tce-intellectfortress" -> copy(
        areaOfEffect = "Você ou uma criatura voluntária a até 9 m; alvos adicionais devem ficar a até 9 m uns dos outros",
        damageOrHealing = "Resistência a dano psíquico",
        savingThrow = "Vantagem em testes de resistência de Inteligência, Sabedoria e Carisma",
        mechanics = "Você protege a si mesmo ou uma criatura voluntária que possa ver no alcance. Enquanto mantiver a Concentração, o alvo tem Resistência a dano psíquico e Vantagem em testes de resistência de Inteligência, Sabedoria e Carisma.",
        higherLevels = "Com um espaço de 4º círculo ou superior, você pode escolher uma criatura adicional para cada nível do espaço acima do 3º. Todas as criaturas escolhidas devem ficar a até 9 m umas das outras."
    )
    "supp-tce-lightninglure" -> copy(
        areaOfEffect = "Uma criatura visível a até 4,5 m",
        damageOrHealing = "1d8 de dano elétrico se o alvo terminar a puxada a até 1,5 m; aumenta por nível do personagem",
        savingThrow = "Força; em falha, o alvo é puxado até 3 m em linha reta",
        mechanics = "Você cria um chicote de energia elétrica contra uma criatura que possa ver a até 4,5 m. O alvo faz um teste de resistência de Força. Em falha, é puxado até 3 m em linha reta na sua direção; se terminar a puxada a até 1,5 m de você, sofre dano elétrico. Em sucesso, não é puxado nem sofre dano."
        ,higherLevels = "O dano aumenta para 2d8 no 5º nível, 3d8 no 11º nível e 4d8 no 17º nível do personagem."
    )
    "supp-tce-mindsliver" -> copy(
        damageOrHealing = "1d6 de dano psíquico; aumenta por nível do personagem",
        savingThrow = "Inteligência; em falha, sofre dano e subtrai 1d4 do próximo teste de resistência",
        mechanics = "Você lança uma farpa de energia psíquica contra uma criatura que possa ver no alcance. O alvo faz um teste de resistência de Inteligência. Em falha, sofre dano psíquico e subtrai 1d4 do próximo teste de resistência que fizer antes do fim do seu próximo turno. Em sucesso, não sofre dano nem penalidade."
        ,higherLevels = "O dano aumenta para 2d6 no 5º nível, 3d6 no 11º nível e 4d6 no 17º nível do personagem."
    )
    "supp-tce-spiritshroud" -> copy(
        areaOfEffect = "Efeitos contra criaturas a até 3 m de você",
        damageOrHealing = "1d8 de dano radiante, necrótico ou frio adicional por acerto; aumenta com espaços superiores",
        mechanics = "Espíritos intangíveis e invulneráveis flutuam ao seu redor. Enquanto mantiver a Concentração, seus ataques causam 1d8 de dano adicional quando acertam uma criatura a até 3 m de você; ao conjurar, escolha dano radiante, necrótico ou frio. Uma criatura que sofra esse dano não pode recuperar pontos de vida até o início do seu próximo turno. Além disso, uma criatura à sua escolha que você possa ver e que comece o turno a até 3 m de você tem seu deslocamento reduzido em 3 m até o início do próximo turno dela.",
        higherLevels = "Ao conjurar com espaço de 4º círculo ou superior, o dano adicional aumenta em 1d8 para cada dois níveis do espaço acima do 3º."
    )
    "supp-tce-summonaberration" -> copy(
        areaOfEffect = "Um espírito aberrante em espaço desocupado visível a até 27 m",
        components = "V, S, M (um tentáculo em conserva e um globo ocular em frasco incrustado de platina, no valor mínimo de 400 PO)",
        mechanics = "Você invoca um espírito aberrante corpóreo em um espaço desocupado visível no alcance. Escolha a forma Observador, Slaad ou Criatura Estelar; a forma determina características do bloco de estatísticas. O espírito é aliado seu e dos seus companheiros, compartilha sua iniciativa e age imediatamente depois de você. Ele obedece a comandos verbais sem exigir ação; sem comando, usa Esquivar e se move para evitar perigo. Desaparece ao chegar a 0 PV ou quando a magia termina.",
        higherLevels = "Com um espaço de 5º círculo ou superior, use o nível do espaço nos valores correspondentes do bloco de estatísticas."
    )
    "supp-tce-summonbeast" -> copy(
        areaOfEffect = "Um espírito bestial em espaço desocupado visível a até 27 m",
        components = "V, S, M (uma pena, um tufo de pelo e uma cauda de peixe dentro de uma bolota dourada de no mínimo 200 PO)",
        mechanics = "Você invoca um espírito bestial corpóreo em um espaço desocupado visível no alcance. Escolha um ambiente: Ar, Terra ou Água; ele determina características do bloco de estatísticas e a aparência animal do espírito. A criatura é aliada sua e dos seus companheiros, compartilha sua iniciativa e age imediatamente depois de você. Obedece a comandos verbais sem exigir ação; sem comando, usa Esquivar e se move para evitar perigo. Desaparece ao chegar a 0 PV ou quando a magia termina.",
        higherLevels = "Com um espaço de 3º círculo ou superior, use o nível do espaço nos valores correspondentes do bloco de estatísticas."
    )
    "supp-tce-summoncelestial" -> copy(
        areaOfEffect = "Um espírito celestial em forma angelical em espaço desocupado visível a até 27 m",
        components = "V, S, M (um relicário dourado no valor mínimo de 500 PO)",
        mechanics = "Você invoca um espírito celestial corpóreo em forma angelical em um espaço desocupado visível no alcance. Escolha a forma Vingador ou Defensor; a escolha determina o ataque do espírito no bloco de estatísticas. A criatura é aliada sua e dos seus companheiros, compartilha sua iniciativa e age imediatamente depois de você. Obedece a comandos verbais sem exigir ação; sem comando, usa Esquivar e se move para evitar perigo. Desaparece ao chegar a 0 PV ou quando a magia termina.",
        higherLevels = "Com um espaço de 6º círculo ou superior, use o nível do espaço nos valores correspondentes do bloco de estatísticas."
    )
    "supp-tce-summonconstruct" -> copy(
        areaOfEffect = "Um espírito construto em espaço desocupado visível a até 27 m",
        components = "V, S, M (uma caixa ornamentada de pedra e metal no valor mínimo de 400 PO)",
        mechanics = "Você invoca o espírito de um construto corpóreo em um espaço desocupado visível no alcance. Escolha o material: Argila, Metal ou Pedra; ele determina características do bloco de estatísticas. A aparência pode ser a de um golem ou modron, à sua escolha. O construto é aliado seu e dos seus companheiros, compartilha sua iniciativa e age imediatamente depois de você. Obedece a comandos verbais sem exigir ação; sem comando, usa Esquivar e se move para evitar perigo. Desaparece ao chegar a 0 PV ou quando a magia termina.",
        higherLevels = "Com um espaço de 4º círculo ou superior, use o nível do espaço nos valores correspondentes do bloco de estatísticas."
    )
    "supp-tce-summonelemental" -> copy(
        areaOfEffect = "Um espírito elemental em espaço desocupado visível a até 27 m",
        components = "V, S, M (ar, uma pedrinha, cinzas e água dentro de frasco com detalhes dourados no valor mínimo de 400 PO)",
        mechanics = "Você invoca um espírito elemental corpóreo em um espaço desocupado visível no alcance. Escolha Ar, Terra, Fogo ou Água; a escolha determina características do bloco de estatísticas. O espírito é aliado seu e dos seus companheiros, compartilha sua iniciativa e age imediatamente depois de você. Obedece a comandos verbais sem exigir ação; sem comando, usa Esquivar e se move para evitar perigo. Desaparece ao chegar a 0 PV ou quando a magia termina.",
        higherLevels = "Com um espaço de 5º círculo ou superior, use o nível do espaço nos valores correspondentes do bloco de estatísticas."
    )
    "supp-tce-summonfey" -> copy(
        areaOfEffect = "Um espírito feérico em espaço desocupado visível a até 27 m",
        components = "V, S, M (uma flor dourada no valor mínimo de 300 PO)",
        mechanics = "Você invoca um espírito feérico corpóreo em um espaço desocupado visível no alcance. Escolha um estado de espírito: Furioso, Alegre ou Travesso; ele determina uma das características do bloco de estatísticas. A criatura é aliada sua e dos seus companheiros, compartilha sua iniciativa e age imediatamente depois de você. Obedece a comandos verbais sem exigir ação; sem comando, usa Esquivar e se move para evitar perigo. Desaparece ao chegar a 0 PV ou quando a magia termina.",
        higherLevels = "Com um espaço de 4º círculo ou superior, use o nível do espaço nos valores correspondentes do bloco de estatísticas."
    )
    "supp-tce-summonfiend" -> copy(
        areaOfEffect = "Um espírito ínfero em espaço desocupado visível a até 27 m",
        components = "V, S, M (sangue de humanoide dentro de frasco de rubi no valor mínimo de 600 PO)",
        mechanics = "Você invoca um espírito ínfero corpóreo em um espaço desocupado visível no alcance. Escolha Demônio, Diabo ou Iugolote; a escolha determina características do bloco de estatísticas. A criatura é aliada sua e dos seus companheiros, compartilha sua iniciativa e age imediatamente depois de você. Obedece a comandos verbais sem exigir ação; sem comando, usa Esquivar e se move para evitar perigo. Desaparece ao chegar a 0 PV ou quando a magia termina.",
        higherLevels = "Com um espaço de 7º círculo ou superior, use o nível do espaço nos valores correspondentes do bloco de estatísticas."
    )
    "supp-tce-summonshadowspawn" -> copy(
        areaOfEffect = "Um espírito das sombras em espaço desocupado visível a até 27 m",
        components = "V, S, M (lágrimas dentro de frasco de cristal no valor mínimo de 300 PO)",
        mechanics = "Você invoca um espírito sombrio corpóreo em um espaço desocupado visível no alcance. Escolha uma emoção: Fúria, Desespero ou Medo; ela determina características do bloco de estatísticas. A criatura é aliada sua e dos seus companheiros, compartilha sua iniciativa e age imediatamente depois de você. Obedece a comandos verbais sem exigir ação; sem comando, usa Esquivar e se move para evitar perigo. Desaparece ao chegar a 0 PV ou quando a magia termina.",
        higherLevels = "Com um espaço de 4º círculo ou superior, use o nível do espaço nos valores correspondentes do bloco de estatísticas."
    )
    "supp-tce-summonundead" -> copy(
        areaOfEffect = "Um espírito morto-vivo em espaço desocupado visível a até 27 m",
        components = "V, S, M (um crânio dourado no valor mínimo de 300 PO)",
        mechanics = "Você invoca um espírito morto-vivo corpóreo em um espaço desocupado visível no alcance. Escolha a forma Fantasmagórica, Pútrida ou Esquelética; ela determina características do bloco de estatísticas. A criatura é aliada sua e dos seus companheiros, compartilha sua iniciativa e age imediatamente depois de você. Obedece a comandos verbais sem exigir ação; sem comando, usa Esquivar e se move para evitar perigo. Desaparece ao chegar a 0 PV ou quando a magia termina.",
        higherLevels = "Com um espaço de 4º círculo ou superior, use o nível do espaço nos valores correspondentes do bloco de estatísticas."
    )
    "supp-tce-swordburst" -> copy(
        areaOfEffect = "Emanação de 1,5 m centrada em você",
        damageOrHealing = "1d6 de dano de força; aumenta por nível do personagem",
        savingThrow = "Destreza; falha: sofre o dano; sucesso: nenhum dano",
        mechanics = "Lâminas espectrais formam um círculo momentâneo ao seu redor. Cada outra criatura a até 1,5 m de você faz um teste de resistência de Destreza; em falha, sofre dano de força. Em sucesso, não sofre dano."
        ,higherLevels = "O dano aumenta para 2d6 no 5º nível, 3d6 no 11º nível e 4d6 no 17º nível do personagem."
    )
    "supp-tce-tashascausticbrew" -> copy(
        areaOfEffect = "Linha de 9 m de comprimento e 1,5 m de largura, emanando de você",
        components = "V, S, M (um pouco de alimento podre)",
        damageOrHealing = "2d4 de dano ácido no início de cada turno do alvo coberto; aumenta com espaço superior",
        savingThrow = "Destreza; falha: fica coberto de ácido",
        mechanics = "Um jato de ácido emana de você em uma linha de 9 m por 1,5 m. Cada criatura na linha faz um teste de resistência de Destreza. Em falha, fica coberta de ácido pela duração ou até que uma criatura use uma ação para raspar ou lavar o ácido dela ou de outra criatura. Uma criatura coberta sofre 2d4 de dano ácido no início de cada um dos seus turnos. Em sucesso, não fica coberta nem sofre dano.",
        higherLevels = "O dano aumenta em 2d4 por nível do espaço acima do 1º."
    )
    "supp-tce-tashasmindwhip" -> copy(
        damageOrHealing = "3d6 de dano psíquico; metade em sucesso na salvaguarda",
        savingThrow = "Inteligência; falha: perde a Reação e deve escolher entre movimento, ação ou Ação Bônus no próximo turno",
        mechanics = "Você ataca psiquicamente uma criatura que possa ver no alcance. O alvo faz um teste de resistência de Inteligência. Em falha, sofre 3d6 de dano psíquico, não pode realizar Reações até o fim do próximo turno dele e, no próximo turno, deve escolher entre realizar movimento, uma ação ou uma Ação Bônus, podendo fazer somente uma dessas opções. Em sucesso, sofre metade do dano e não sofre os demais efeitos.",
        higherLevels = "Com um espaço de 3º círculo ou superior, você pode escolher uma criatura adicional para cada nível do espaço acima do 2º. As criaturas escolhidas devem ficar a até 9 m umas das outras."
    )
    "supp-tce-tashasotherworldlyguise" -> copy(
        components = "V, S, M (um objeto gravado com o símbolo dos Planos Exteriores, no valor mínimo de 500 PO)",
        damageOrHealing = "Imunidade a dano de fogo e veneno (Planos Inferiores) ou radiante e necrótico (Planos Superiores)",
        mechanics = "Escolha a magia dos Planos Inferiores ou dos Planos Superiores e transforme-se. Enquanto durar, você recebe imunidade a dano de fogo e veneno e à condição Envenenado (Planos Inferiores), ou imunidade a dano radiante e necrótico e à condição Enfeitiçado (Planos Superiores). Asas espectrais concedem Deslocamento de Voo de 12 m. Você recebe +2 na CA; seus ataques com armas são mágicos e podem usar seu modificador de habilidade de conjuração no lugar de Força ou Destreza nas jogadas de ataque e dano. Ao realizar a ação Atacar, pode fazer dois ataques em vez de um, salvo se já tiver um recurso como Ataque Extra que permita mais de um ataque."
    )


    // Explorer's Guide to Wildemount — revisão individual das 15 entradas do catálogo.
    "supp-egw-darkstar" -> copy(
        areaOfEffect = "Esfera de até 12 m de raio centrada em um ponto no alcance",
        components = "V, S, M (fragmento de ônix e uma gota do sangue do conjurador; ambos consumidos)",
        damageOrHealing = "8d10 de dano de força",
        savingThrow = "Constituição; metade do dano em sucesso",
        mechanics = "Você cria uma esfera de até 12 m de raio centrada em um ponto no alcance. A área é Escuridão Mágica e terreno difícil; Visão no Escuro não a atravessa e luz não mágica não a ilumina. Nenhum som pode ser criado ou atravessar a esfera; criaturas e objetos inteiramente dentro dela são imunes a dano trovejante, criaturas ficam Surdas e não podem conjurar magias com componente verbal. Uma criatura que entre na área pela primeira vez em um turno ou comece o turno nela faz um teste de resistência de Constituição, sofrendo 8d10 de dano de força em falha ou metade em sucesso. Uma criatura reduzida a 0 PV por esse dano é desintegrada: ela e tudo que estiver vestindo ou carregando, exceto itens mágicos, são reduzidos a um monte de pó cinzento fino."
    )
    "supp-egw-fortunesfavor" -> copy(
        components = "V, S, M (uma pérola branca no valor mínimo de 100 PO; consumida)",
        mechanics = "Você concede sorte latente a si mesmo ou a uma criatura voluntária que possa ver no alcance. Antes do fim da magia, quando o alvo fizer uma jogada de ataque, teste de atributo ou teste de resistência, ele pode encerrar a magia sobre si e rolar um d20 adicional, escolhendo qual resultado usar. Alternativamente, quando uma jogada de ataque for feita contra o alvo, ele pode encerrar a magia sobre si e rolar um d20, escolhendo entre o resultado dele e o resultado do atacante. Se a rolagem original tiver Vantagem ou Desvantagem, o d20 adicional é rolado depois de aplicar esse benefício ou penalidade.",
        higherLevels = "Com um espaço de 3º círculo ou superior, você pode escolher uma criatura adicional para cada nível do espaço acima do 2º."
    )
    "supp-egw-giftofalacrity" -> copy(
        damageOrHealing = "1d8 adicional às rolagens de iniciativa",
        mechanics = "Você toca uma criatura voluntária. Pela duração, ela pode adicionar 1d8 às próprias rolagens de iniciativa."
    )
    "supp-egw-gravityfissure" -> copy(
        range = "Pessoal (linha de 30 m)",
        areaOfEffect = "Linha de 30 m de comprimento e 1,5 m de largura; faixa adicional de 3 m em cada lado",
        components = "V, S, M (um punhado de limalha de ferro)",
        damageOrHealing = "8d8 de dano de força; aumenta com espaços superiores",
        savingThrow = "Constituição; criaturas na linha sofrem metade em sucesso; criaturas próximas sofrem dano e são puxadas em falha",
        mechanics = "Você manifesta uma ravina de energia gravitacional em uma linha de 30 m de comprimento por 1,5 m de largura. Cada criatura na linha faz um teste de resistência de Constituição, sofrendo 8d8 de dano de força em falha ou metade em sucesso. Cada criatura que esteja a até 3 m da linha, mas fora dela, também faz o teste; em falha, sofre 8d8 de dano de força e é puxada em direção à linha até entrar na área. Em sucesso, não sofre esse dano nem é puxada.",
        higherLevels = "Com um espaço de 7º círculo ou superior, o dano aumenta em 1d8 para cada nível do espaço acima do 6º."
    )
    "supp-egw-gravitysinkhole" -> copy(
        areaOfEffect = "Esfera de 6 m de raio centrada em um ponto visível no alcance",
        damageOrHealing = "5d10 de dano de força; aumenta com espaços superiores",
        savingThrow = "Constituição; metade do dano em sucesso; falha também puxa o alvo ao centro",
        mechanics = "Uma esfera de força esmagadora de 6 m de raio surge em um ponto que você possa ver no alcance e atrai as criaturas dentro dela. Cada criatura na esfera faz um teste de resistência de Constituição. Em falha, sofre 5d10 de dano de força e é puxada em linha reta para o centro, terminando no espaço desocupado mais próximo possível, mesmo que esteja no ar. Em sucesso, sofre metade do dano e não é puxada.",
        higherLevels = "Com um espaço de 5º círculo ou superior, o dano aumenta em 1d10 para cada nível do espaço acima do 4º."
    )
    "supp-egw-immovableobject" -> copy(
        components = "V, S, M (pó de ouro no valor mínimo de 25 PO; consumido)",
        damageOrHealing = "Objeto de até 4,5 kg fixado no espaço; capacidade de carga conforme o nível do espaço",
        savingThrow = "Teste de Força contra a CD da magia para mover o objeto; a CD aumenta com espaços superiores",
        mechanics = "Você toca um objeto que pese no máximo 4,5 kg e o fixa magicamente no lugar. Você e as criaturas designadas durante a conjuração ainda podem movê-lo normalmente. Você também pode definir uma senha que, quando dita a até 1,5 m do objeto, suprime a magia por 1 minuto. Se estiver fixado no ar, o objeto pode sustentar até aproximadamente 1.814 kg; peso maior faz com que caia. Caso contrário, uma criatura pode usar uma ação para fazer um teste de Força contra sua CD de magia; em sucesso, move o objeto até 3 m.",
        higherLevels = "Com espaço de 4º ou 5º círculo, a CD para mover o objeto aumenta em 5, ele pode sustentar até aproximadamente 3.629 kg e a duração passa a 24 horas. Com espaço de 6º círculo ou superior, a CD aumenta em 10, ele pode sustentar até aproximadamente 9.072 kg e o efeito torna-se permanente até ser dissipado."
    )
    "supp-egw-magnifygravity" -> copy(
        areaOfEffect = "Esfera de 3 m de raio centrada em um ponto visível no alcance",
        damageOrHealing = "2d8 de dano de força; aumenta com espaços superiores",
        savingThrow = "Constituição; metade do dano em sucesso; falha também reduz o deslocamento à metade",
        mechanics = "A gravidade aumenta momentaneamente em uma esfera de 3 m de raio centrada em um ponto que você possa ver no alcance. Cada criatura na esfera quando a magia é conjurada faz um teste de resistência de Constituição. Em falha, sofre 2d8 de dano de força e tem o deslocamento reduzido à metade até o fim do próximo turno dela. Em sucesso, sofre metade do dano e não tem o deslocamento reduzido. Até o início do seu próximo turno, um objeto na área que não esteja vestido ou carregado exige um teste de Força bem-sucedido contra sua CD de magia para ser erguido ou movido.",
        higherLevels = "Com um espaço de 2º círculo ou superior, o dano aumenta em 1d8 para cada nível do espaço acima do 1º."
    )
    "supp-egw-pulsewave" -> copy(
        range = "Pessoal (cone de 9 m)",
        areaOfEffect = "Cone de 9 m",
        damageOrHealing = "6d6 de dano de força; aumenta com espaços superiores",
        savingThrow = "Constituição; metade do dano em sucesso; falha também desloca o alvo",
        mechanics = "Você cria uma pressão intensa em um cone de 9 m e escolhe se ela puxa ou empurra. Cada criatura no cone faz um teste de resistência de Constituição. Em falha, sofre 6d6 de dano de força e é puxada até 4,5 m em sua direção ou empurrada até 4,5 m para longe de você, conforme a escolha feita ao conjurar. Em sucesso, sofre metade do dano e não é deslocada. Objetos soltos que estejam inteiramente no cone também são puxados ou empurrados até 4,5 m.",
        higherLevels = "Com um espaço de 4º círculo ou superior, o dano aumenta em 1d6 e a distância de puxar ou empurrar aumenta em 1,5 m para cada nível do espaço acima do 3º."
    )
    "supp-egw-ravenousvoid" -> copy(
        areaOfEffect = "Esfera de 6 m de raio; terreno difícil na esfera e até 30 m ao redor",
        components = "V, S, M (uma pequena estrela de ferro com nove pontas)",
        damageOrHealing = "5d10 de dano de força ao entrar na esfera ou começar o turno nela",
        savingThrow = "Força para resistir à atração; o dano e a condição Contido na esfera não concedem salvaguarda",
        mechanics = "Você cria uma esfera de gravidade destrutiva de 6 m de raio em um ponto visível no alcance. A esfera e o espaço a até 30 m dela são terreno difícil. Objetos não mágicos inteiramente dentro da esfera são destruídos se não estiverem sendo vestidos ou carregados. Quando a esfera surge e no início de cada um dos seus turnos, objetos soltos a até 30 m são puxados para o centro. Uma criatura que comece o turno a até 30 m faz um teste de Força; em falha, é puxada em linha reta para o centro, terminando no espaço desocupado mais próximo. Uma criatura que entre na esfera pela primeira vez em um turno ou comece o turno nela sofre 5d10 de dano de força e fica Contida enquanto permanecer na esfera. Uma criatura Contida pode usar uma ação para fazer um teste de Força contra sua CD de magia e encerrar a condição nela ou em outra criatura ao alcance dentro da esfera. Uma criatura reduzida a 0 PV é aniquilada junto com seus itens não mágicos vestidos ou carregados."
    )
    "supp-egw-realitybreak" -> copy(
        components = "V, S, M (um prisma de cristal)",
        damageOrHealing = "Tabela variável: 6d12 psíquico, 8d12 ou 10d12 de força, ou 10d12 de frio",
        savingThrow = "Sabedoria para resistir ao efeito; Destreza contra a Fenda Rasgante (resultado 3–5)",
        mechanics = "Você rompe as barreiras entre realidades e linhas temporais. O alvo faz um teste de resistência de Sabedoria. Em falha, não pode realizar Reações enquanto a magia durar e, no início de cada um dos turnos dele, rola 1d10 na tabela de efeitos: 1–2, Visão do Reino Distante: sofre 6d12 de dano psíquico e fica Atordoado até o fim do turno; 3–5, Fenda Rasgante: faz um teste de Destreza, sofrendo 8d12 de dano de força em falha ou metade em sucesso; 6–8, Buraco de Minhoca: é teleportado com o que veste e carrega até 9 m para um espaço desocupado visível à sua escolha, sofre 10d12 de dano de força e fica Caído; 9–10, Frio do Vazio Sombrio: sofre 10d12 de dano de frio e fica Cego até o fim do turno. Ao final de cada turno, o alvo pode repetir a salvaguarda de Sabedoria, encerrando a magia sobre si em sucesso."
    )
    "supp-egw-sappingsting" -> copy(
        damageOrHealing = "1d4 de dano necrótico; aumenta por nível do personagem",
        savingThrow = "Constituição; falha: sofre dano e fica Caído",
        mechanics = "Você drena a vitalidade de uma criatura que possa ver no alcance. O alvo faz um teste de resistência de Constituição. Em falha, sofre 1d4 de dano necrótico e fica Caído. Em sucesso, não sofre dano nem fica Caído.",
        higherLevels = "O dano aumenta para 2d4 no 5º nível, 3d4 no 11º nível e 4d4 no 17º nível do personagem."
    )
    "supp-egw-temporalshunt" -> copy(
        mechanics = "Você conjura esta magia como Reação quando uma criatura que possa ver faz uma jogada de ataque ou começa a conjurar uma magia. O alvo faz um teste de resistência de Sabedoria. Em falha, desaparece para outro ponto no tempo, fazendo o ataque errar ou a magia ser desperdiçada. No início do próximo turno dele, reaparece onde estava ou no espaço desocupado mais próximo. O alvo não se lembra de você ter conjurado a magia nem de ter sido afetado.",
        higherLevels = "Com um espaço de 6º círculo ou superior, você pode escolher uma criatura adicional para cada nível do espaço acima do 5º. Todas as criaturas escolhidas devem ficar a até 9 m umas das outras."
    )
    "supp-egw-tetheressence" -> copy(
        components = "V, S, M (um carretel de cordão de platina no valor mínimo de 250 PO; consumido)",
        savingThrow = "Constituição; Desvantagem se as duas criaturas estiverem a até 9 m uma da outra; ambas precisam falhar",
        mechanics = "Escolha duas criaturas que possa ver no alcance. Cada uma faz um teste de resistência de Constituição; se estiverem a até 9 m uma da outra, fazem o teste com Desvantagem. Qualquer uma pode falhar voluntariamente. Se qualquer uma tiver sucesso, a magia não produz efeito. Se ambas falharem, ficam magicamente ligadas pela duração, independentemente da distância entre elas. Sempre que uma sofrer dano, a outra sofre a mesma quantidade; sempre que uma recuperar pontos de vida, a outra recupera a mesma quantidade. Se qualquer uma chegar a 0 PV, a magia termina para ambas; se terminar para uma, também termina para a outra."
    )
    "supp-egw-timeravage" -> copy(
        components = "V, S, M (uma ampulheta cheia de pó de diamante no valor mínimo de 5.000 PO; consumida)",
        damageOrHealing = "10d12 de dano necrótico; metade em sucesso",
        savingThrow = "Constituição; sucesso: metade do dano e sem envelhecimento acelerado",
        mechanics = "Você força o corpo de uma criatura visível no alcance a sofrer envelhecimento acelerado. O alvo faz um teste de resistência de Constituição; sofre 10d12 de dano necrótico em falha ou metade em sucesso. Em falha, também envelhece até lhe restarem apenas 30 dias antes de morrer de velhice; nesse estado, tem Desvantagem em jogadas de ataque, testes de atributo e testes de resistência, e seu deslocamento de caminhada é reduzido à metade. A magia Desejo ou Restauração Maior conjurada com espaço de 9º círculo pode encerrar esses efeitos e restaurar a idade anterior do alvo."
    )
    "supp-egw-wristpocket" -> copy(
        areaOfEffect = "Um objeto em sua mão, com peso máximo de 2,3 kg",
        attack = "Pode ser conjurada como Ritual",
        mechanics = "Com um movimento do pulso, você faz desaparecer um objeto que esteja em sua mão. Somente você pode estar segurando o objeto, que não pode pesar mais de 2,3 kg; ele é transportado para um espaço extradimensional durante a duração. Enquanto a magia durar, você pode usar uma ação para trazer o objeto de volta à sua mão livre ou para devolvê-lo ao espaço extradimensional. Se ainda estiver guardado quando a magia terminar, o objeto aparece no seu espaço, aos seus pés."
    )


    // Fizban's Treasury of Dragons — revisão individual das sete entradas do catálogo.
    "supp-ftd-ashardalonsstride" -> copy(
        damageOrHealing = "1d6 de dano de fogo ao passar a até 1,5 m de criatura ou objeto não vestido/carregado; +1d6 por nível de espaço acima do 3º",
        mechanics = "Chamas dracônicas irrompem de seus pés. Pela duração, seu deslocamento aumenta em 6 m e seu movimento não provoca Ataques de Oportunidade. Sempre que você passar a até 1,5 m de uma criatura ou objeto que não esteja sendo vestido ou carregado, o alvo sofre 1d6 de dano de fogo. Uma criatura ou objeto só pode sofrer esse dano uma vez por turno.",
        higherLevels = "Ao conjurar com espaço de 4º círculo ou superior, seu deslocamento aumenta mais 1,5 m e o dano de fogo aumenta em 1d6 para cada nível do espaço acima do 3º."
    )
    "supp-ftd-draconictransformation" -> copy(
        components = "V, S, M (uma estatueta de dragão no valor mínimo de 500 PO)",
        areaOfEffect = "Cone de 18 m para o sopro de energia",
        damageOrHealing = "6d8 de dano de força",
        savingThrow = "Destreza; metade do dano em sucesso",
        mechanics = "Você se transforma e recebe três benefícios enquanto mantiver a Concentração: Visão às Cegas de 9 m, que permite perceber criaturas invisíveis que não estejam escondidas e enxergar mesmo cego ou no escuro, desde que não haja Cobertura Total; Asas incorpóreas, que concedem Deslocamento de Voo de 18 m; e Arma de Sopro. Ao conjurar a magia e, depois, como Ação Bônus em turnos posteriores, você expele energia cintilante em um cone de 18 m. Cada criatura na área faz um teste de resistência de Destreza, sofrendo 6d8 de dano de força em falha ou metade em sucesso."
    )
    "supp-ftd-fizbansplatinumshield" -> copy(
        components = "V, S, M (uma escama de dragão revestida de platina no valor mínimo de 500 PO)",
        areaOfEffect = "Uma criatura a até 18 m; luz fraca em raio de 1,5 m",
        damageOrHealing = "Resistência a ácido, frio, fogo, elétrico e veneno",
        savingThrow = "Evasão: teste de Destreza que normalmente causa metade do dano em sucesso passa a não causar dano; em falha, causa metade",
        mechanics = "Um campo de luz prateada envolve uma criatura à sua escolha no alcance, inclusive você, emitindo Luz Fraca em um raio de 1,5 m. Enquanto estiver protegida, a criatura recebe Meia Cobertura, Resistência a dano ácido, frio, fogo, elétrico e veneno, e Evasão: quando um efeito permitir teste de resistência de Destreza para sofrer metade do dano, a criatura não sofre dano em sucesso e sofre apenas metade em falha. Como Ação Bônus em turnos posteriores, você pode mover o campo para outra criatura a até 18 m dele."
    )
    "supp-ftd-nathairsmischief" -> copy(
        areaOfEffect = "Cubo de 6 m de lado, movido até 3 m antes de cada rolagem",
        components = "S, M (um pedaço de crosta de torta de maçã)",
        savingThrow = "Tabela variável: Sabedoria, Destreza ou nenhum teste, conforme o resultado de 1d4",
        mechanics = "Você preenche um cubo de 6 m de lado que possa ver no alcance com magia feérica e dracônica. Ao conjurar e no início de cada um dos seus turnos, role 1d4 para determinar o efeito; antes de rolar, você pode mover o cubo até 3 m. 1: cheiro de torta de maçã; cada criatura no cubo faz um teste de Sabedoria ou fica Enfeitiçada por você até o início do seu próximo turno. 2: buquês surgem e borrifam água; cada criatura faz um teste de Destreza ou fica Cega até o início do seu próximo turno. 3: risadas mágicas; cada criatura faz um teste de Sabedoria ou fica Incapacitada e usa todo o deslocamento para mover-se em direção aleatória até o início do seu próximo turno. 4: gotas de melaço tornam o cubo Terreno Difícil até o início do seu próximo turno."
    )
    "supp-ftd-raulothimspsychiclance" -> copy(
        areaOfEffect = "Uma criatura visível ou nomeada a até 36 m",
        damageOrHealing = "7d6 de dano psíquico; +1d6 por nível de espaço acima do 4º",
        savingThrow = "Inteligência; sucesso: metade do dano e não fica Incapacitado",
        mechanics = "Você lança uma lança cintilante de energia psíquica contra uma criatura que possa ver no alcance. Alternativamente, diga o nome de uma criatura; se ela estiver no alcance, torna-se o alvo mesmo que você não possa vê-la. Se o alvo nomeado estiver fora do alcance, a magia se dissipa sem efeito. O alvo faz um teste de resistência de Inteligência; em falha, sofre 7d6 de dano psíquico e fica Incapacitado até o início do seu próximo turno. Em sucesso, sofre metade do dano e não fica Incapacitado.",
        higherLevels = "Ao conjurar com espaço de 5º círculo ou superior, o dano aumenta em 1d6 para cada nível do espaço acima do 4º."
    )
    "supp-ftd-rimesbindingice" -> copy(
        areaOfEffect = "Cone de 9 m",
        components = "S, M (um frasco de água derretida)",
        damageOrHealing = "3d8 de dano de frio; +1d8 por nível de espaço acima do 2º",
        savingThrow = "Constituição; sucesso: metade do dano e não tem o deslocamento reduzido a 0",
        mechanics = "Uma explosão de energia fria emana de você em um cone de 9 m. Cada criatura na área faz um teste de resistência de Constituição. Em falha, sofre 3d8 de dano de frio e fica presa por formações de gelo por 1 minuto, ou até ela ou outra criatura ao alcance usar uma ação para quebrar o gelo. Enquanto estiver presa, seu deslocamento é 0. Em sucesso, sofre metade do dano e não fica presa.",
        higherLevels = "Ao conjurar com espaço de 3º círculo ou superior, o dano de frio aumenta em 1d8 para cada nível do espaço acima do 2º."
    )
    "supp-ftd-summondraconicspirit" -> copy(
        components = "V, S, M (um objeto com a imagem de um dragão gravada, no valor mínimo de 500 PO)",
        areaOfEffect = "Um espírito dracônico Grande em espaço desocupado visível a até 18 m",
        damageOrHealing = "PV do espírito: 50 + 10 para cada nível do espaço acima do 5º; ataque Rend: 1d6 + 4 + nível do espaço perfurante; sopro: 2d6",
        savingThrow = "Destreza contra o sopro do espírito; metade do dano em sucesso",
        mechanics = "Você invoca um espírito dracônico corpóreo em espaço desocupado visível no alcance. Escolha uma família: Cromática, Gema ou Metálica; ela determina resistências do bloco de estatísticas. O espírito é seu aliado e dos seus companheiros, compartilha sua iniciativa e age imediatamente depois de você. Obedece a comandos verbais sem exigir ação; sem comando, usa Esquivar e se move para evitar perigo. Desaparece ao chegar a 0 PV ou quando a magia termina. Você escolhe uma resistência do espírito e também recebe Resistência a esse tipo de dano enquanto a magia durar.\n\n**Bloco de Estatísticas — Espírito Dracônico:** Dragão Grande e Neutro; CA 14 + nível do espaço (armadura natural); PV 50 + 10 para cada nível do espaço acima do 5º; Dados de Vida em d10 em quantidade igual ao nível do espaço; Deslocamento 9 m, Voo 18 m, Natação 9 m. FOR 19 (+4), DES 14 (+2), CON 17 (+3), INT 10 (+0), SAB 14 (+2), CAR 14 (+2). Resistências: Cromático/Metálico, ácido, frio, fogo, elétrico e veneno; Gema, força, necrótico, psíquico, radiante e trovejante. Imunidade às condições Enfeitiçado, Amedrontado e Envenenado. Sentidos: Visão às Cegas 9 m, Visão no Escuro 18 m, Percepção Passiva 12. Idiomas: Dracônico e compreende os idiomas que você fala. Proficiência igual ao seu bônus de proficiência. **Multiataque:** faz uma quantidade de ataques Rend igual à metade do nível do espaço, arredondada para baixo, e usa Sopro. **Rend:** ataque corpo a corpo usando seu modificador de ataque mágico, alcance 3 m, um alvo; acerto causa 1d6 + 4 + nível do espaço de dano perfurante. **Sopro:** cone de 9 m; cada criatura faz teste de Destreza contra sua CD de magia, sofrendo 2d6 de um tipo de dano ao qual o dragão tenha Resistência à escolha do conjurador em falha ou metade em sucesso.",
        higherLevels = "Ao conjurar com espaço de 6º círculo ou superior, use o nível do espaço em todos os lugares em que o nível da magia aparece no bloco de estatísticas."
    )


    // Acquisitions Incorporated — revisão individual das sete entradas do catálogo.
    "supp-ai-distortvalue" -> copy(
        areaOfEffect = "Um objeto de até 30 cm de lado tocado",
        mechanics = "Você altera a aparência de um objeto que não tenha mais de 30 cm de lado, fazendo seu valor percebido dobrar por meio de adornos e polimento ilusórios, ou cair à metade por meio de arranhões, amassados e outros defeitos ilusórios. Uma criatura que examine o objeto pode discernir seu valor verdadeiro com um teste de Inteligência (Investigação) contra sua CD para evitar suas magias.",
        higherLevels = "Ao conjurar com espaço de 2º círculo ou superior, o tamanho máximo do objeto aumenta em 30 cm para cada nível do espaço acima do 1º."
    )
    "supp-ai-fastfriends" -> copy(
        areaOfEffect = "Um Humanoide que possa ver, ouvir e compreender você a até 9 m; alvos adicionais por espaço superior",
        savingThrow = "Sabedoria; repetição se a tarefa puder causar dano ou contrariar atividades/desejos normais",
        mechanics = "Escolha um Humanoide no alcance que possa ver e ouvir você e que possa compreendê-lo. O alvo faz um teste de resistência de Sabedoria; em falha, fica Enfeitiçado por você e passa a realizar, de maneira amigável e da melhor forma possível, os serviços ou atividades que solicitar. Quando uma tarefa termina ou você encerra a tarefa atual, pode definir outra. Se a atividade puder causar dano ao alvo ou contrariar suas atividades e desejos normais, ele pode repetir o teste de Sabedoria para encerrar o efeito; faz esse teste com Vantagem se você ou seus companheiros estiverem lutando contra ele. Se a atividade resultar em morte certa, a magia termina. Quando a magia acaba, o alvo sabe que foi Enfeitiçado por você.",
        higherLevels = "Ao conjurar com espaço de 4º círculo ou superior, escolha uma criatura adicional para cada nível do espaço acima do 3º."
    )
    "supp-ai-giftofgab" -> copy(
        components = "V, S, R (taxa de 2 PO)",
        areaOfEffect = "Criaturas escolhidas a até 1,5 m de você",
        mechanics = "Você conjura esta magia como Reação quando fala com outra criatura. Escolha qualquer número de criaturas a até 1,5 m de você. Cada alvo esquece tudo o que você disse nos últimos 6 segundos e passa a lembrar que você disse exatamente as palavras pronunciadas como componente verbal da magia. Não há teste de resistência. A taxa de realeza de 2 PO deve estar com você para conjurar a magia; a regra geral de componentes de realeza aplica-se."
    )
    "supp-ai-incitegreed" -> copy(
        components = "V, S, M (uma gema no valor mínimo de 50 PO)",
        areaOfEffect = "Qualquer número de criaturas que possam ver você a até 9 m",
        savingThrow = "Sabedoria; repetição ao final de cada turno do alvo",
        mechanics = "Ao conjurar, apresente a gema usada como componente material e escolha qualquer número de criaturas no alcance que possam ver você. Cada alvo faz um teste de resistência de Sabedoria; em falha, fica Enfeitiçado por você até a magia terminar ou até você ou seus companheiros fazerem algo nocivo contra ele. Enquanto Enfeitiçado, o alvo só pode usar seu deslocamento para se aproximar de você por um caminho seguro. Quando estiver a até 1,5 m de você, não pode se mover e apenas encara avidamente a gema. No final de cada um dos turnos do alvo, ele pode repetir o teste de Sabedoria, encerrando o efeito em sucesso."
    )
    "supp-ai-jimsglowingcoin" -> copy(
        components = "S, M (uma moeda), R (taxa de 2 PO)",
        areaOfEffect = "Criaturas escolhidas que você possa ver a até 9 m da moeda",
        savingThrow = "Sabedoria; sucesso evita a distração",
        mechanics = "Você arremessa a moeda usada como componente material para um ponto no alcance. A moeda brilha como se estivesse sob o efeito da magia Luz. Cada criatura à sua escolha que você possa ver a até 9 m da moeda faz um teste de resistência de Sabedoria; em falha, fica Distraída pela duração, sofrendo Desvantagem em testes de Sabedoria (Percepção) e em rolagens de Iniciativa. A taxa de realeza de 2 PO deve estar com você para conjurar a magia; a regra geral de componentes de realeza aplica-se."
    )
    "supp-ai-jimsmagicmissile" -> copy(
        components = "V, S, R (taxa de 1 PO por nível do espaço)",
        damageOrHealing = "Cada dardo causa 2d4 de dano de força; acerto crítico causa 5d4; resultado 1 em qualquer ataque causa 1 de dano de força por dardo ao conjurador",
        attack = "Três ataques mágicos à distância separados, cada um contra uma criatura visível a até 36 m",
        mechanics = "Você cria três dardos mágicos retorcidos e faz um ataque mágico à distância para cada dardo contra uma criatura que possa ver no alcance. Cada acerto causa 2d4 de dano de força. Em acerto crítico, o dardo causa 5d4 de dano de força, em vez de dobrar os dados normalmente. Se qualquer ataque dos dardos resultar em 1 no d20, todos os dardos erram seus alvos e explodem diante de você, causando 1 de dano de força por dardo a você. A taxa de realeza é de 1 PO por nível do espaço usado; você precisa ter o valor em mãos para conjurar a magia.",
        higherLevels = "Ao conjurar com espaço de 2º círculo ou superior, cria um dardo adicional e a taxa de realeza aumenta em 1 PO para cada nível do espaço acima do 1º. A quantidade de dardos no total é igual ao nível do espaço + 2."
    )
    "supp-ai-motivationalspeech" -> copy(
        areaOfEffect = "Até cinco criaturas que possam ouvir você a até 18 m",
        damageOrHealing = "5 PV temporários por criatura; +5 PV temporários por nível de espaço acima do 3º",
        mechanics = "Você dirige um discurso inspirador a até cinco criaturas no alcance que possam ouvi-lo. Cada criatura escolhida recebe 5 PV temporários e tem Vantagem em testes de resistência de Sabedoria enquanto a magia durar. Além disso, quando uma criatura afetada é atingida por um ataque, ela tem Vantagem na próxima jogada de ataque que fizer. Para cada criatura, a magia termina assim que ela perde os PV temporários concedidos por esta magia.",
        higherLevels = "Ao conjurar com espaço de 4º círculo ou superior, os PV temporários concedidos aumentam em 5 para cada nível do espaço acima do 3º."
    )


    // Strixhaven: A Curriculum of Chaos — revisão individual das cinco magias do catálogo.
    "supp-scc-borrowedknowledge" -> copy(
        components = "V, S, M (um livro no valor mínimo de 25 PO)",
        mechanics = "Você invoca conhecimentos de espíritos do passado. Escolha uma perícia na qual não tenha proficiência; pela duração, você passa a ter proficiência nela. A magia termina antecipadamente se você a conjurar novamente."
    )
    "supp-scc-kineticjaunt" -> copy(
        damageOrHealing = "1d8 de dano de força se terminar o turno no espaço de outra criatura",
        mechanics = "Você fortalece seu movimento com passos semelhantes a uma dança. Pela duração, seu deslocamento de caminhada aumenta em 3 m, seu movimento não provoca Ataques de Oportunidade e você pode atravessar o espaço de outras criaturas, que não conta como Terreno Difícil para você. Se terminar seu turno no espaço de outra criatura, você é deslocado para o último espaço desocupado que ocupou e sofre 1d8 de dano de força."
    )
    "supp-scc-silverybarbs" -> copy(
        areaOfEffect = "Uma criatura que você possa ver a até 18 m e uma segunda criatura diferente que também possa ver no alcance",
        mechanics = "Você conjura esta magia como Reação quando uma criatura que possa ver a até 18 m obtém sucesso em uma jogada de ataque, teste de atributo ou teste de resistência. A criatura desencadeadora deve repetir a jogada de d20 e usar o menor resultado. Em seguida, escolha uma criatura diferente que possa ver no alcance, inclusive você; ela tem Vantagem na próxima jogada de ataque, teste de atributo ou teste de resistência que fizer dentro de 1 minuto. Uma criatura só pode estar sob o benefício de uma única conjuração desta magia por vez."
    )
    "supp-scc-vortexwarp" -> copy(
        areaOfEffect = "Uma criatura que você possa ver a até 27 m; destino desocupado e visível no alcance",
        savingThrow = "Constituição; o alvo pode escolher falhar",
        mechanics = "Você dobra o espaço ao redor de outra criatura que possa ver no alcance. O alvo faz um teste de resistência de Constituição, mas pode escolher falhar. Em falha, você o teleporta para um espaço desocupado à sua escolha que possa ver dentro do alcance. O espaço de destino deve estar sobre uma superfície ou em um líquido capaz de sustentar o alvo, sem que ele precise se espremer.",
        higherLevels = "Ao conjurar com espaço de 3º círculo ou superior, o alcance aumenta em 9 m para cada nível do espaço acima do 2º."
    )
    "supp-scc-witherandbloom" -> copy(
        areaOfEffect = "Esfera de 3 m de raio centrada em um ponto no alcance",
        components = "V, S, M (uma videira ressequida torcida em forma de laço)",
        damageOrHealing = "2d6 de dano necrótico; uma criatura pode gastar e rolar Dados de Vida para recuperar PV iguais ao total rolado + seu modificador de habilidade de conjuração",
        savingThrow = "Constituição; metade do dano necrótico em sucesso",
        mechanics = "Você invoca morte e vida em uma esfera de 3 m de raio centrada em um ponto no alcance. Cada criatura à sua escolha na área faz um teste de resistência de Constituição, sofrendo 2d6 de dano necrótico em falha ou metade em sucesso. Vegetação não mágica na área murcha. Além disso, uma criatura à sua escolha na área pode gastar e rolar um de seus Dados de Vida não gastos para recuperar pontos de vida iguais ao resultado + seu modificador de habilidade de conjuração.",
        higherLevels = "Ao conjurar com espaço de 3º círculo ou superior, o dano aumenta em 1d6 e a quantidade de Dados de Vida que a criatura pode gastar e rolar para a cura aumenta em um para cada nível do espaço acima do 2º."
    )


    // The Book of Many Things — revisão individual das três magias do catálogo.
    "supp-bmt-antagonize" -> copy(
        components = "V, S, M (uma carta de baralho que represente um ladino)",
        damageOrHealing = "4d4 de dano psíquico; +1d4 por nível de espaço acima do 3º",
        savingThrow = "Sabedoria; em sucesso, metade do dano e nenhum ataque forçado",
        mechanics = "Você sussurra palavras mágicas que provocam uma criatura à sua escolha no alcance. O alvo faz um teste de resistência de Sabedoria. Em falha, sofre 4d4 de dano psíquico e deve usar imediatamente sua Reação, se disponível, para realizar um ataque corpo a corpo contra outra criatura à sua escolha que você possa ver. Se não puder realizar esse ataque, por exemplo por não haver alvo ao alcance ou por não ter Reação disponível, em vez disso sofre Desvantagem na próxima jogada de ataque que fizer antes do início do seu próximo turno. Em sucesso, sofre apenas metade do dano.",
        higherLevels = "Ao conjurar com espaço de 4º círculo ou superior, o dano aumenta em 1d4 para cada nível do espaço acima do 3º."
    )
    "supp-bmt-spiritofdeath" -> copy(
        components = "V, S, M (uma carta de baralho dourada que represente um avatar da morte, no valor mínimo de 400 PO)",
        areaOfEffect = "Um espírito ceifador em espaço desocupado visível a até 18 m; assombra uma criatura a até 3 m dele",
        damageOrHealing = "PV do espírito: 40 + 10 para cada nível do espaço acima do 4º; foice: 1d8 + 3 + nível do espaço de dano necrótico",
        savingThrow = "Sabedoria contra assombração: falha causa Amedrontado até o início do próximo turno da criatura",
        mechanics = "Você invoca um espírito que personifica a morte em um espaço desocupado visível no alcance. Ele usa o bloco de estatísticas do Espírito Ceifador, desaparecendo quando chega a 0 PV ou quando a magia termina. É aliado seu e dos seus companheiros, compartilha sua iniciativa e age imediatamente depois de você. Obedece aos seus comandos verbais sem exigir ação; sem comando, usa Esquivar e se move para evitar perigo.\n\n**Bloco de Estatísticas — Espírito Ceifador:** Morto-Vivo Médio e Neutro; CA 11 + nível do espaço (armadura natural); PV 40 + 10 para cada nível do espaço acima do 4º; Deslocamento 9 m, Voo 9 m (pairar). FOR 16 (+3), DES 16 (+3), CON 16 (+3), INT 16 (+3), SAB 16 (+3), CAR 16 (+3). Imunidades a dano necrótico e veneno; Imunidades às condições Enfeitiçado, Exaustão, Amedrontado, Paralisado e Envenenado. Sentidos: Visão no Escuro 18 m, Percepção Passiva 13. Idiomas: compreende os idiomas que você fala. Bônus de Proficiência igual ao seu. **Movimento Incorpóreo:** atravessa criaturas e objetos como se fossem Terreno Difícil; se terminar o turno dentro de um objeto, é deslocado ao espaço desocupado mais próximo e sofre 1d10 de dano de força para cada 1,5 m percorrido no deslocamento. **Multiataque:** realiza uma quantidade de ataques de Foice Ceifadora igual à metade do nível do espaço, arredondada para baixo. **Foice Ceifadora:** ataque corpo a corpo com seu modificador de ataque mágico e Vantagem, alcance 1,5 m, contra a criatura que estiver assombrada; acerto causa 1d8 + 3 + nível do espaço de dano necrótico. **Assombrar Criatura (Ação Bônus):** o espírito escolhe uma criatura que possa ver a até 3 m e começa a assombrá-la. Enquanto a criatura estiver assombrada, você e o espírito sentem sua direção e distância desde que esteja no mesmo plano. Se ela começar o turno a até 3 m do espírito, faz um teste de resistência de Sabedoria contra sua CD; em falha, fica Amedrontada até o início do próprio próximo turno. O alvo permanece assombrado até morrer, o espírito desaparecer ou o espírito usar esta ação novamente.",
        higherLevels = "Ao conjurar com espaço de 5º círculo ou superior, use o nível do espaço em todos os lugares em que o nível da magia aparece no bloco de estatísticas do Espírito Ceifador."
    )
    "supp-bmt-sprayofcards" -> copy(
        areaOfEffect = "Cone de 4,5 m",
        components = "V, S, M (um baralho de cartas)",
        damageOrHealing = "2d10 de dano de força; +1d10 por nível de espaço acima do 2º",
        savingThrow = "Destreza; sucesso: metade do dano e não fica Cego",
        mechanics = "Você lança um cone de 4,5 m de cartas espectrais. Cada criatura na área faz um teste de resistência de Destreza. Em falha, sofre 2d10 de dano de força e fica Cega até o final do próximo turno dela. Em sucesso, sofre apenas metade do dano.",
        higherLevels = "Ao conjurar com espaço de 3º círculo ou superior, o dano aumenta em 1d10 para cada nível do espaço acima do 2º."
    )


    // Guildmasters' Guide to Ravnica — Codificar Pensamentos.
    "supp-ggr-encodethoughts" -> copy(
        areaOfEffect = "Um fio de pensamento Minúsculo, sem peso e semissólido, criado em espaço desocupado a até 1,5 m",
        mechanics = "Você extrai uma memória, ideia ou mensagem da própria mente e a transforma em um fio de pensamento luminoso. O fio surge em um espaço desocupado a até 1,5 m, como um objeto Minúsculo, sem peso e semissólido que pode ser segurado e carregado como uma fita, mas permanece imóvel se não for transportado. Se conjurar esta magia enquanto mantiver Concentração em uma magia ou habilidade que permita ler ou manipular pensamentos de outras criaturas, pode transformar os pensamentos ou memórias que estiver lendo, em vez dos seus próprios, em um fio. Se conjurar a magia enquanto segura um fio de pensamento, recebe imediatamente a memória, ideia ou mensagem nele contida. O fio persiste por até 8 horas ou até você conjurar esta magia novamente."
    )

    // Astral Adventurer's Guide — Bolha de Ar e Criar Leme de Navegação.
    "supp-aag-airbubble" -> copy(
        range = "18 m",
        areaOfEffect = "Uma criatura voluntária que você possa ver no alcance; bolha espectral ao redor de uma cabeça",
        mechanics = "Você cria um globo espectral de ar fresco ao redor da cabeça de uma criatura voluntária que possa ver no alcance. O ar dura até a magia terminar e permite que a criatura respire em ambientes sem ar. Se a criatura tiver mais de uma cabeça, o globo envolve apenas uma delas, o que é suficiente para evitar asfixia desde que todas compartilhem o mesmo sistema respiratório.",
        higherLevels = "Ao conjurar com espaço de 3º círculo ou superior, cria dois globos adicionais para cada nível do espaço acima do 2º."
    )
    "supp-aag-createspelljamminghelm" -> copy(
        components = "V, S, M (uma haste de cristal no valor mínimo de 5.000 PO; consumida)",
        areaOfEffect = "Uma cadeira desocupada de tamanho Grande ou menor tocada",
        mechanics = "Segurando a haste de cristal usada na conjuração, você toca uma cadeira desocupada de tamanho Grande ou menor. A haste desaparece, e a cadeira é transformada em um Leme de Spelljamming."
    )

    // Icewind Dale: Rime of the Frostmaiden — Criar Magen e Dedos Gélidos.
    "supp-idrotf-createmagen" -> copy(
        classes = "Mago",
        components = "V, S, M (um frasco de mercúrio no valor de 500 PO e uma boneca humana em tamanho real recheada com cinzas ou pó; ambos consumidos; uma haste de cristal intrincada no valor mínimo de 1.500 PO, não consumida)",
        mechanics = "Durante a conjuração, coloque o frasco de mercúrio no peito da boneca humana em tamanho real, costure-a e pingue seu próprio sangue sobre ela. Ao final da conjuração, toque a boneca com a haste de cristal; ela se transforma em um Magen vestido com as roupas que a boneca usava. Escolha um Demos Magen, Galvan Magen ou Hypnos Magen. O Magen obedece aos seus comandos sem questionar. Quando ele aparece, seu máximo de pontos de vida é reduzido em uma quantidade igual ao ND do Magen, com redução mínima de 1 PV. Essa redução só pode ser revertida pela magia Desejo."
    )
    "supp-idrotf-frostfingers" -> copy(
        range = "Pessoal (cone de 4,5 m)",
        areaOfEffect = "Cone de 4,5 m",
        damageOrHealing = "2d8 de dano de frio; +1d8 por nível do espaço acima do 1º",
        savingThrow = "Constituição; metade do dano em sucesso",
        mechanics = "Uma rajada de frio congelante irrompe de seus dedos em um cone de 4,5 m. Cada criatura na área faz um teste de resistência de Constituição, sofrendo 2d8 de dano de frio em falha ou metade em sucesso. Líquidos não mágicos na área que não estejam sendo vestidos ou carregados congelam.",
        higherLevels = "Ao conjurar com espaço de 2º círculo ou superior, o dano aumenta em 1d8 para cada nível do espaço acima do 1º."
    )

    // Lost Laboratory of Kwalish — Bando de Familiares, Mensageiro Veloz e Torre de Galder.
    "supp-llk-flockoffamiliars" -> copy(
        areaOfEffect = "Três familiares espirituais; cada um usa as regras de Convocar Familiar",
        mechanics = "Você invoca temporariamente três familiares espirituais em formas animais à sua escolha. Cada familiar usa as mesmas regras e opções de Convocar Familiar. Todos os familiares conjurados por esta magia devem ser do mesmo tipo: Celestial, Feérico ou Corruptor, à sua escolha. Se já possuir um familiar conjurado por Convocar Familiar ou por meio semelhante, esta magia invoca um familiar a menos. Os familiares podem comunicar-se telepaticamente com você e compartilhar seus sentidos visuais ou auditivos enquanto estiverem a até 1,6 km de você. Quando conjurar uma magia com alcance Toque, um dos familiares pode entregá-la como de costume; porém, você só pode conjurar uma magia de Toque através de um familiar por turno.",
        higherLevels = "Ao conjurar com espaço de 3º círculo ou superior, invoca um familiar adicional para cada nível do espaço acima do 2º."
    )
    "supp-llk-galdersspeedycourier" -> copy(
        range = "3 m",
        areaOfEffect = "Um elemental do ar Pequeno e um baú aberto com interior de 0,9 m de cada lado",
        components = "V, S, M (25 PO em moedas ou bens minerais de valor equivalente; consumidos)",
        mechanics = "Você invoca um Elemental do Ar Pequeno em um espaço no alcance. Ele é amorfo, quase transparente, imune a todo dano e incapaz de interagir com outras criaturas ou objetos. O elemental carrega um baú aberto e vazio, com interior de 0,9 m de cada lado. Enquanto a magia durar, você pode depositar no baú quantos objetos couberem e nomear uma criatura viva que já tenha encontrado e visto ao menos uma vez, ou da qual possua uma parte do corpo. Assim que a tampa é fechada, o elemental e o baú desaparecem e reaparecem adjacentes ao destinatário. Se o alvo estiver em outro plano ou protegido contra detecção ou localização mágica, o conteúdo reaparece no chão aos seus pés. O destinatário conhece o conteúdo e o tempo restante e decide se abre o baú; nenhuma outra criatura pode retirar os itens. Quando a duração acaba ou todos os itens são retirados, baú e elemental desaparecem. O elemental também desaparece se o destinatário ordenar que devolva os itens; qualquer item ainda no baú reaparece no chão aos seus pés.",
        higherLevels = "Ao conjurar com um espaço de 8º círculo, pode enviar o baú a uma criatura em um plano de existência diferente do seu."
    )
    "supp-llk-galderstower" -> copy(
        range = "9 m",
        areaOfEffect = "Torre de dois andares; cada andar tem 3 m de altura e até 9,3 m²",
        components = "V, S, M (um fragmento de pedra, madeira ou outro material de construção)",
        mechanics = "Você conjura uma torre de dois andares feita de pedra, madeira ou material igualmente resistente. Ela pode ser redonda ou quadrada; cada andar tem 3 m de altura e até 9,3 m². O acesso entre os andares é feito por uma escada simples e uma escotilha. Ao conjurar, escolha para cada andar uma das formas: quarto com cama, cadeiras, baú e lareira mágica; estudo com mesas, livros, estantes, pergaminhos, tinta e penas; sala de jantar com mesa, cadeiras, lareira mágica, recipientes e utensílios; salão com sofás, poltronas, mesas laterais e escabelos; banheiro com privadas, banheiras, braseiro mágico e bancos de sauna; observatório com telescópio e mapas do céu; ou sala vazia. O interior permanece aquecido e seco independentemente das condições externas. Móveis e equipamentos criados pela magia se dissipam em fumaça se forem retirados da torre. Quando a duração termina, criaturas e objetos que não foram criados pela magia aparecem em segurança no chão do lado de fora, e a torre e seus móveis desaparecem. Você pode conjurar a magia novamente enquanto ela estiver ativa para manter a torre por mais 24 horas. Se conjurá-la diariamente durante um ano no mesmo local e com a mesma configuração, a torre torna-se permanente.",
        higherLevels = "Ao conjurar com espaço de 4º círculo ou superior, a torre recebe um andar adicional para cada nível do espaço acima do 3º."
    )

    // Planescape: Sigil and the Outlands — Selo de Portal e Sentir Portais.
    "supp-sato-gateseal" -> copy(
        areaOfEffect = "Cubo de 9 m de lado, em ponto visível a até 18 m",
        components = "V, S, M (uma chave de portal quebrada; consumida)",
        mechanics = "Você reforça a estrutura planar em um cubo de 9 m de lado que possa ver no alcance. Os portais dentro da área se fecham e não podem ser abertos enquanto a magia durar. Magias e outros efeitos que permitam viagem planar ou abram portais, como Portal ou Transição Planar, falham quando usados para entrar na área protegida ou sair dela. O cubo permanece imóvel.",
        higherLevels = "Ao conjurar com espaço de 6º círculo ou superior, a proteção dura até ser dissipada."
    )
    "supp-sato-warpsense" -> copy(
        areaOfEffect = "Detecção de portais a até 9 m de você, inclusive portais inativos",
        components = "V, S, M (uma folha de vinha-espinhosa, razorvine)",
        savingThrow = "Teste de habilidade usando sua habilidade de conjuração, CD 15, para identificar o portal",
        mechanics = "Pela duração, você sente a presença de portais planares a até 9 m de si, mesmo que estejam inativos. Se detectar um portal, pode usar uma ação para estudá-lo e fazer um teste de habilidade usando sua habilidade de conjuração, CD 15. Em sucesso, descobre o plano de destino do portal e a chave necessária para atravessá-lo; a magia termina. Em falha, não aprende nada e não pode estudar novamente aquele mesmo portal com esta conjuração. A magia atravessa a maioria das barreiras, mas é bloqueada por 30 cm de pedra, 2,5 cm de metal comum, uma folha fina de chumbo ou 0,9 m de madeira ou terra."
    )


    // Arcana Unleashed — fechamento das 13 magias restantes do suplemento.
    "supp-au-battlefamiliar" -> copy(
        components = "V, S, M (um diamante no valor mínimo de 25 PO)",
        areaOfEffect = "Um familiar de batalha em espaço desocupado visível a até 3 m",
        damageOrHealing = "PV do familiar: 30 (Brutamontes) ou 20 (Voador/Rastreador), +5 por nível do espaço acima do 2º; Rend: 1d8 + 3 + nível do espaço de dano de força",
        mechanics = "Você invoca um familiar de batalha em um espaço desocupado visível no alcance. Escolha o tipo Celestial, Feérico ou Corruptor e a forma Brutamontes, Voador ou Rastreador; a forma determina os traços do bloco de estatísticas. O familiar é aliado seu e dos seus companheiros, rola sua própria Iniciativa e age no próprio turno. Desaparece quando a magia termina, chega a 0 PV ou você morre; ao desaparecer, deixa no espaço qualquer coisa que estivesse vestindo ou carregando. Você só pode ter um Familiar de Batalha por vez; conjurar novamente substitui o anterior. Se já possuir um familiar de Convocar Familiar, você o fortalece em vez de criar outro: ele mantém tipo de criatura, tendência, PV, Dados de Vida e características concedidas por Convocar Familiar, mas suas demais estatísticas são substituídas pelo bloco de Familiar de Batalha. Ele recebe PV temporários iguais aos PV do familiar de batalha; a magia termina para ele quando esses PV temporários acabam e os PV temporários restantes desaparecem quando a magia termina.\n\n**Bloco de Estatísticas — Familiar de Batalha:** Celestial, Feérico ou Corruptor Médio e Neutro; CA 11 + nível do espaço (+2 adicional se Brutamontes); Iniciativa +3; PV 30 se Brutamontes ou 20 se Voador/Rastreador, +5 para cada nível do espaço acima do 2º; Deslocamento 12 m, Natação 9 m, Voo 9 m e pairar (Voador). FOR 16 (+3), DES 16 (+3), CON 12 (+1), INT 8 (−1), SAB 13 (+1), CAR 10 (+0). Imunidades às condições Enfeitiçado e Amedrontado. Percepção Passiva 11. Compreende os idiomas que você conhece. **Talento:** adiciona metade do nível do espaço, arredondada para baixo, a testes de atributo e salvaguardas. **Sobrevoo (Voador):** não provoca Ataques de Oportunidade ao voar para fora do alcance de um inimigo. **Multiataque:** realiza um número de ataques Rend igual à metade do nível do espaço, arredondada para baixo; pode substituir um ataque por Espreitar (Rastreador). **Rend:** ataque corpo a corpo com seu modificador de ataque mágico, alcance 1,5 m; acerto causa 1d8 + 3 + nível do espaço de dano de força. **Espreitar (Rastreador):** move-se até metade do deslocamento sem provocar Ataques de Oportunidade e pode Esconder-se ao final do movimento.",
        higherLevels = "Use o nível do espaço no lugar do nível da magia nos valores do bloco de estatísticas. Os PV aumentam em 5 para cada nível do espaço acima do 2º."
    )
    "supp-au-disruptivetune" -> copy(
        areaOfEffect = "Esfera de 6 m de raio centrada em um ponto visível a até 36 m",
        savingThrow = "Constituição; falha: perde imediatamente a Concentração e tem Desvantagem em salvaguardas de Constituição para mantê-la enquanto a magia durar",
        mechanics = "Uma melodia perturbadora preenche uma esfera de 6 m de raio centrada em um ponto à sua escolha no alcance. Cada criatura na esfera faz um teste de resistência de Constituição. Em falha, perde imediatamente a Concentração e tem Desvantagem em testes de resistência de Constituição para manter a Concentração enquanto a magia durar. Em sucesso, não sofre efeito."
    )
    "supp-au-duelingground" -> copy(
        castingTime = "10 minutos ou Ritual",
        range = "Toque",
        areaOfEffect = "Esfera de 4,5 m de raio centrada em um ponto no chão que você toca",
        components = "V, S, M (uma bandeira de seda no valor mínimo de 100 PO)",
        mechanics = "Você cria um campo de duelo mágico delimitado por um círculo luminoso coberto de runas, em uma esfera de 4,5 m de raio centrada em um ponto do chão que você toca. Como parte da criação, designa duas criaturas voluntárias dentro da esfera como participantes. A magia termina antes da duração se qualquer criatura que não seja uma das participantes entrar na esfera. Se uma participante chegar a 0 PV enquanto estiver no campo, fica Estável e é teleportada para o espaço desocupado mais próximo fora dele. Se uma participante for alvo de um efeito que a mataria instantaneamente sem causar dano, ela não morre: fica com 0 PV, Inconsciente e Estável, e é teleportada para o espaço desocupado mais próximo fora do campo. Quando resta apenas uma participante no campo, runas correspondentes às do círculo brilham brevemente ao redor da cabeça dela como uma coroa.",
        higherLevels = "Ao conjurar com espaço de 3º círculo ou superior, você pode designar uma criatura voluntária adicional para cada nível do espaço acima do 2º."
    )
    "supp-au-entrancingmirrors" -> copy(
        areaOfEffect = "Até três criaturas que você possa ver a até 27 m",
        damageOrHealing = "7d6 de dano psíquico; metade em sucesso",
        savingThrow = "Inteligência; falha: sofre dano e fica Atordoado; sucesso: sofre apenas metade do dano",
        mechanics = "Você cria dezenas de espelhos ilusórios para confundir até três criaturas à sua escolha que possa ver no alcance. Cada alvo faz um teste de resistência de Inteligência. Em falha, sofre 7d6 de dano psíquico e fica Atordoado; enquanto estiver Atordoado por esta magia, seu deslocamento também é reduzido à metade. Em sucesso, sofre apenas metade do dano. Um alvo Atordoado repete o teste de Inteligência ao final de cada um dos próprios turnos, encerrando a magia sobre si em sucesso."
    )
    "supp-au-festeringblast" -> copy(
        range = "Pessoal (linha de 18 m por 3 m)",
        areaOfEffect = "Linha de 18 m de comprimento e 3 m de largura",
        damageOrHealing = "4d10 de dano necrótico inicial; 2d10 de dano venenoso no início de cada turno enquanto estiver Envenenado",
        savingThrow = "Constituição; falha: sofre dano necrótico e fica Envenenado; sucesso: nenhum efeito",
        mechanics = "Um jato de miasma irrompe de você em uma linha de 18 m por 3 m. Cada criatura na linha faz um teste de resistência de Constituição. Em falha, sofre 4d10 de dano necrótico e fica Envenenada pela duração. Uma criatura Envenenada por esta magia sofre 2d10 de dano venenoso no início de cada um dos próprios turnos. Ao final de cada um dos turnos dela, repete o teste de Constituição, encerrando a magia sobre si em sucesso.",
        higherLevels = "Ao conjurar com espaço de 5º círculo ou superior, o dano necrótico inicial aumenta em 1d10 para cada nível do espaço acima do 4º; o dano venenoso recorrente não aumenta."
    )
    "supp-au-graveground" -> copy(
        areaOfEffect = "Até quatro quadrados contíguos de 3 m de lado, organizados como você desejar",
        damageOrHealing = "6d6 de dano necrótico; em falha, subtrai 1d6 de todas as rolagens de dano do alvo até o fim do próximo turno dele",
        savingThrow = "Força; falha: dano e penalidade às rolagens de dano",
        mechanics = "Mãos esqueléticas irrompem do chão em até quatro quadrados de 3 m de lado, organizados como você desejar; cada quadrado deve compartilhar pelo menos um lado com outro. A área torna-se Terreno Difícil para seus inimigos. Cada inimigo que estiver na área quando as mãos surgirem faz um teste de resistência de Força. Em falha, sofre 6d6 de dano necrótico e subtrai 1d6 de todas as próprias rolagens de dano até o fim do próximo turno. Um inimigo também faz esse teste quando entra na área ou termina o turno nela. Uma criatura só faz esse teste uma vez por turno.",
        higherLevels = "Ao conjurar com espaço de 6º círculo ou superior, o dano necrótico aumenta em 1d6 para cada nível do espaço acima do 5º."
    )
    "supp-au-hindsight" -> copy(
        castingTime = "10 minutos",
        range = "150 m",
        components = "V, S, M (uma ampulheta minúscula no valor mínimo de 500 PO; consumida)",
        mechanics = "Você observa visões de acontecimentos ocorridos em qualquer ponto dentro do alcance durante os últimos dez anos. As visões passam inicialmente a uma velocidade aproximada de um dia por segundo. Enquanto mantiver a Concentração, você pode desacelerar, pausar, retroceder ou acelerar livremente as visões. A magia não altera o passado; ela permite observá-lo."
    )
    "supp-au-ironbody" -> copy(
        components = "V, S, M (pó de diamante no valor mínimo de 250 PO; consumido)",
        damageOrHealing = "Resistência a dano contundente, ígneo, perfurante e cortante; Imunidade a dano venenoso",
        mechanics = "Uma criatura voluntária que você toca transforma-se em metal vivo. Enquanto a magia durar, o nível de Exaustão do alvo não pode aumentar; ele recebe Resistência a dano contundente, ígneo, perfurante e cortante, além de Imunidade a dano venenoso e às condições Paralisado, Petrificado e Envenenado. Se o alvo já estiver Paralisado, Petrificado ou Envenenado quando a magia for conjurada, essas condições terminam imediatamente."
    )
    "supp-au-reweavefate" -> copy(
        range = "18 m",
        damageOrHealing = "6d10 pontos de vida temporários se a nova rolagem for bem-sucedida",
        attack = null,
        mechanics = "Você conjura esta magia como Reação quando uma criatura que possa ver a até 18 m falha em um Teste de d20. Você desfaz um fio do destino para oferecer outro resultado: a criatura repete o Teste de d20 com Vantagem e deve usar a nova rolagem. Se a nova rolagem for bem-sucedida, a criatura também recebe 6d10 pontos de vida temporários."
    )
    "supp-au-summonplant" -> copy(
        range = "27 m",
        components = "V, S, M (ervas no valor mínimo de 500 PO)",
        areaOfEffect = "Um Espírito Vegetal Grande em espaço desocupado visível a até 27 m",
        damageOrHealing = "PV do espírito: 50 + 10 para cada nível do espaço acima do 5º; Pancada: 1d10 + 3 + nível do espaço contundente; Nuvem de Esporos: 1d4 + nível do espaço venenoso",
        mechanics = "Você invoca o espírito de uma planta animada em um espaço desocupado visível no alcance. Escolha Fungo, Árvore ou Trepadeira; a escolha determina características do bloco de estatísticas. O espírito é seu aliado e dos seus companheiros, compartilha sua Iniciativa e age imediatamente depois de você. Obedece a comandos verbais sem exigir ação; sem comando, usa Esquivar e se move para evitar perigo. Desaparece ao chegar a 0 PV ou quando a magia termina.\n\n**Bloco de Estatísticas — Espírito Vegetal:** Planta Grande e Neutra; CA 11 + nível do espaço (+2 adicional se Árvore); Iniciativa +1; PV 50 + 10 para cada nível do espaço acima do 5º; Deslocamento 12 m, Escalada 12 m (Trepadeira). FOR 17 (+3), DES 13 (+1), CON 14 (+2), INT 10 (+0), SAB 13 (+1), CAR 10 (+0). Vulnerabilidade a fogo (Árvore) ou cortante (Fungo/Trepadeira). Percepção Passiva 11. Compreende os idiomas que você conhece. **Monstro de Cerco (Árvore):** causa dano dobrado a objetos e estruturas. **Multiataque:** realiza um número de ataques igual à metade do nível do espaço, arredondada para baixo. **Pancada (Árvore/Trepadeira):** ataque corpo a corpo com seu modificador de ataque mágico, alcance 1,5 m; acerto causa 1d10 + 3 + nível do espaço de dano contundente. **Nuvem de Esporos (Fungo):** ataque corpo a corpo ou à distância com seu modificador de ataque mágico, alcance 1,5 m ou 9 m; acerto causa 1d4 + nível do espaço de dano venenoso e o alvo fica Envenenado até o fim do próximo turno dele. Se o alvo já estiver Envenenado, sofre 3d4 de dano venenoso adicional. **Desviar-se (Trepadeira, Ação Bônus):** o espírito realiza a ação Disparada ou Desengajar.",
        higherLevels = "Use o nível do espaço no lugar do nível da magia nos valores do bloco de estatísticas do Espírito Vegetal."
    )
    "supp-au-uncertainfooting" -> copy(
        areaOfEffect = "Até três criaturas visíveis a até 36 m",
        components = "V, S, M (uma lente distorcida)",
        savingThrow = "Inteligência; falha: deslocamento reduzido à metade e não pode realizar a ação Disparada",
        mechanics = "Você cria obstáculos ilusórios, como pedras ou espinhos, para confundir até três criaturas que possa ver no alcance e atrapalhar seu movimento. Cada alvo faz um teste de resistência de Inteligência. Em falha, seu deslocamento é reduzido à metade e ele não pode realizar a ação Disparada enquanto a magia durar. Um alvo afetado repete o teste de Inteligência ao final de cada um dos próprios turnos, encerrando a magia sobre si em sucesso."
    )
    "supp-au-visionofelapsingeons" -> copy(
        damageOrHealing = "10d12 de dano psíquico; cada falha em salvaguarda posterior também concede 1 nível de Exaustão",
        savingThrow = "Inteligência; falha: sofre dano e fica Paralisado; repete no fim de cada turno",
        mechanics = "Você engana uma criatura que possa ver no alcance, fazendo-a acreditar que está observando a si mesma e ao ambiente ao redor se desintegrando como se eras inteiras passassem em instantes. O alvo faz um teste de resistência de Inteligência. Em falha, sofre 10d12 de dano psíquico e fica Paralisado pela duração. Enquanto estiver Paralisado, repete o teste de Inteligência ao final de cada um dos próprios turnos; em falha, recebe 1 nível de Exaustão, e em sucesso a magia termina. A magia também termina antes se uma criatura a até 1,5 m do alvo usar uma ação para sacudi-lo e libertá-lo da ilusão."
    )
    "supp-au-zoneofamicability" -> copy(
        range = "Pessoal (emanação de 18 m)",
        areaOfEffect = "Emanação de 18 m centrada em você",
        mechanics = "Uma zona mágica de amabilidade irradia de você em uma emanação de 18 m pela duração. Sempre que fizer um teste de atributo para influenciar uma criatura dentro da área, pode tratar qualquer resultado de 9 ou menos no d20 como 10. A magia não altera testes feitos para outros fins."
    )


    // Forgotten Realms: Heroes of Faerûn — revisão individual das 19 entradas.
    "supp-frhof-alustrielsmooncloak" -> copy(
        range = "Pessoal (emanação de 6 m)",
        areaOfEffect = "Emanação de 6 m centrada em você",
        components = "V, S, M (uma pedra da lua no valor mínimo de 50 PO)",
        damageOrHealing = "Meia Cobertura e Resistência a dano de frio, elétrico e radiante",
        mechanics = "A luz do luar preenche uma emanação de 6 m centrada em você com Luz Fraca. Enquanto estiver na área, você e seus aliados recebem Meia Cobertura e Resistência a dano de frio, elétrico e radiante. Enquanto a magia durar, você pode usar uma das seguintes opções, encerrando a magia imediatamente: **Libertação:** quando falhar em uma salvaguarda para evitar ou encerrar as condições Amedrontado, Agarrado ou Contido, pode usar uma Reação para ser bem-sucedido em vez disso. **Trégua:** como Ação Mágica, você ou um aliado na área recupera pontos de vida iguais a 4d10 + seu modificador de habilidade de conjuração."
    )
    "supp-frhof-backlash" -> copy(
        castingTime = "1 reação, que você realiza quando sofre dano",
        range = "18 m",
        damageOrHealing = "Reduz o dano do gatilho em 4d6 + seu modificador de habilidade de conjuração; o agressor pode sofrer 4d6 de dano de força",
        savingThrow = "Constituição; metade do dano de força em sucesso",
        mechanics = "Você manifesta uma explosão de força defensiva quando sofre dano. Reduza o dano desencadeador em 4d6 + seu modificador de habilidade de conjuração. Se o dano tiver sido causado por uma criatura que você possa ver a até 18 m, pode forçá-la a fazer um teste de resistência de Constituição; em falha, sofre 4d6 de dano de força, ou metade em sucesso.",
        higherLevels = "Ao conjurar com espaço de 5º círculo ou superior, a redução do dano e o dano de força aumentam, cada um, em 1d6 para cada nível do espaço acima do 4º."
    )
    "supp-frhof-bladeofdisaster" -> copy(
        range = "18 m",
        areaOfEffect = "Fenda planar em forma de lâmina, com 0,9 m de comprimento, em espaço escolhido no alcance",
        damageOrHealing = "10d6 de dano de força por acerto",
        attack = "Até dois ataques mágicos corpo a corpo por ativação; acerto crítico com resultado 18–20 no d20",
        mechanics = "Você cria uma fenda planar em forma de lâmina com 0,9 m de comprimento em um espaço à sua escolha dentro do alcance. Imediatamente, pode realizar até dois ataques mágicos corpo a corpo com a fenda, cada um contra uma criatura ou objeto a até 1,5 m dela. Em um acerto, o alvo sofre 10d6 de dano de força. O ataque é um Acerto Crítico se o resultado do d20 for 18 ou superior. Como Ação Bônus nos turnos posteriores, pode mover a fenda até 18 m e repetir os dois ataques, contra o mesmo alvo ou alvos diferentes. A lâmina atravessa qualquer barreira sem causar dano, inclusive barreiras criadas por magias como Muralha de Energia."
    )
    "supp-frhof-cacophonicshield" -> copy(
        range = "Pessoal (emanação de 3 m)",
        areaOfEffect = "Emanação de 3 m centrada em você",
        damageOrHealing = "3d6 de dano trovejante; Resistência a dano trovejante para você",
        savingThrow = "Constituição; metade do dano em sucesso; falha também causa Surdez até o início do próximo turno do conjurador",
        mechanics = "Reverberações trovejantes formam uma emanação de 3 m centrada em você. Ao conjurar, escolha criaturas que não serão afetadas. Uma criatura hostil faz um teste de resistência de Constituição quando a emanação entra no espaço dela, quando ela entra na emanação ou quando termina o turno nela. Em falha, sofre 3d6 de dano trovejante e fica Surda até o início do seu próximo turno; em sucesso, sofre apenas metade do dano. Uma criatura só faz esse teste uma vez por turno. Enquanto a magia durar, você tem Resistência a dano trovejante, e as jogadas de ataque à distância contra você são feitas com Desvantagem.",
        higherLevels = "Ao conjurar com espaço de 4º círculo ou superior, o dano trovejante aumenta em 1d6 para cada nível do espaço acima do 3º."
    )
    "supp-frhof-conjureconstructs" -> copy(
        range = "18 m",
        components = "V, S, M (uma engrenagem de latão)",
        areaOfEffect = "Espíritos construtos em um espaço desocupado visível no alcance",
        damageOrHealing = "3d6 de dano de força ou 1d6 + modificador de conjuração em pontos de vida temporários",
        savingThrow = "Destreza; metade do dano de força em sucesso",
        mechanics = "Você invoca espíritos construtos organizados, que aparecem em um espaço desocupado visível no alcance. Ao conjurar e, depois, como Ação Mágica nos turnos posteriores, escolha uma criatura ou objeto a até 1,5 m dos espíritos e um dos efeitos: **Força Mecânica:** o alvo faz um teste de resistência de Destreza, sofrendo 3d6 de dano de força em falha ou metade em sucesso. **Proteção Ordenada:** o alvo recebe pontos de vida temporários iguais a 1d6 + seu modificador de habilidade de conjuração. Ao se mover no próprio turno, os espíritos podem ser deslocados até 9 m para um espaço desocupado visível."
        ,higherLevels = "Ao conjurar com espaço de 4º círculo ou superior, o dano de força e os pontos de vida temporários concedidos aumentam, cada um, em 1d6 para cada nível do espaço acima do 3º."
    )
    "supp-frhof-deatharmor" -> copy(
        components = "V, S, M (uma ônix no valor mínimo de 50 PO; consumida)",
        damageOrHealing = "2d4 de dano necrótico ao atacante corpo a corpo",
        mechanics = "Você toca uma criatura, envolvendo-a em uma aura sombria. Enquanto a magia durar, o alvo tem Vantagem em Testes de Morte. Além disso, uma vez por turno, quando uma criatura a até 1,5 m acertar o alvo com um ataque corpo a corpo, o atacante sofre 2d4 de dano necrótico."
    )
    "supp-frhof-deryanshelpfulhomunculi" -> copy(
        castingTime = "1 ação ou Ritual",
        range = "Pessoal",
        components = "V, S, M (gemas em pó no valor mínimo de 100 PO, consumidas, e um conjunto de Ferramentas de Artesão nas quais você tenha proficiência)",
        mechanics = "Você invoca um grupo de espíritos prestativos que permanecem pela duração. Eles aparecem como homúnculos ou como outro tipo de Construto à sua escolha; são incorpóreos, invulneráveis e têm proficiência em Arcanismo e no conjunto de Ferramentas de Artesão usado na conjuração. Se você estiver fabricando um item, os espíritos contam como um único assistente de fabricação e reduzem o tempo necessário à metade."
    )
    "supp-frhof-dirge" -> copy(
        range = "Pessoal (emanação de 18 m)",
        areaOfEffect = "Emanação de 18 m centrada em você",
        damageOrHealing = "3d10 de dano necrótico; falha também deixa Caído",
        savingThrow = "Constituição; metade do dano e deslocamento reduzido à metade em sucesso",
        mechanics = "Você emite uma canção fúnebre numa emanação de 18 m. Ao conjurar, escolha criaturas que não serão afetadas. As demais criaturas na área não podem recuperar pontos de vida. Uma criatura faz um teste de resistência de Constituição quando a emanação entra no espaço dela, quando ela entra na emanação ou quando termina o turno nela. Em falha, sofre 3d10 de dano necrótico e fica Caída; em sucesso, sofre metade do dano e tem o deslocamento reduzido à metade até o início do próximo turno. Uma criatura só faz esse teste uma vez por turno. **Magia de Círculo:** com pelo menos dois conjuradores auxiliares, o tempo de conjuração passa a 1 minuto e a duração passa a Concentração, até 10 minutos. Cada auxiliar escolhido para o ritual deve gastar um espaço de magia de 4º círculo ou superior. Em uma Magia de Círculo, uma criatura que falhar na salvaguarda também recebe 1 nível de Exaustão; enquanto tiver Exaustão concedida dessa forma, um Descanso Longo não restaura seus PV nem reduz sua Exaustão."
    )
    "supp-frhof-doomtide" -> copy(
        areaOfEffect = "Esfera de névoa de 6 m de raio centrada em um ponto visível no alcance",
        components = "V, S, M (fuligem e uma enguia seca; na versão Magia de Círculo, também um fio com três pérolas negras de Pandemônio, consumido)",
        damageOrHealing = "5d6 de dano psíquico; em falha, subtrai 1d6 das salvaguardas subsequentes até o fim do próximo turno",
        savingThrow = "Sabedoria; metade do dano em sucesso, sem a penalidade",
        mechanics = "Você cria uma esfera de névoa negra de 6 m de raio. A esfera é Escuridão Mágica. Cada criatura dentro dela quando surge faz um teste de resistência de Sabedoria, sofrendo 5d6 de dano psíquico em falha ou metade em sucesso; em falha, também subtrai 1d6 das próprias salvaguardas até o fim do próximo turno. Uma criatura faz esse teste novamente quando a esfera entra no espaço dela, quando entra na esfera ou quando termina o turno nela, mas só uma vez por turno. No início de cada um dos seus turnos, a esfera se move 3 m para longe de você. Um vento forte dispersa a névoa. **Magia de Círculo:** com pelo menos cinco conjuradores auxiliares, o alcance passa a 1 milha, a duração passa a Até ser Dissipada e a magia não exige Concentração. Cada auxiliar deve gastar um espaço de magia de 3º círculo ou superior; a versão de Círculo termina se qualquer participante auxiliar participar de outra Magia de Círculo de Maré da Ruína."
    )
    "supp-frhof-elminsterseffulgentspheres" -> copy(
        components = "V, S, M (uma opala no valor mínimo de 1.000 PO)",
        areaOfEffect = "Seis esferas cromáticas que orbitam você",
        damageOrHealing = "3d6 de dano ácido, frio, fogo, elétrico ou trovejante por esfera lançada",
        attack = "Ataque mágico à distância contra uma criatura a até 36 m",
        mechanics = "Seis esferas cromáticas orbitam você pela duração. Como Reação quando sofre dano ácido, frio, fogo, elétrico ou trovejante, pode gastar uma esfera para obter Resistência ao tipo de dano desencadeador até o início do próximo turno. Como Ação Bônus, pode lançar uma esfera contra uma criatura a até 36 m; faça um ataque mágico à distância. Em um acerto, o alvo sofre 3d6 de dano do tipo escolhido entre ácido, frio, fogo, elétrico ou trovejante. A esfera é gasta mesmo se o ataque errar. A magia termina quando não restar nenhuma esfera.",
        higherLevels = "Ao conjurar com espaço de 7º círculo ou superior, cria uma esfera adicional para cada nível do espaço acima do 6º."
    )
    "supp-frhof-elminsterselusion" -> copy(
        mechanics = "Você envolve a si mesmo em proteções arcanas. Enquanto a magia durar, tem Vantagem em testes de resistência contra magias e outros efeitos mágicos. Além disso, quando for bem-sucedido em uma salvaguarda contra uma magia ou efeito mágico que normalmente causaria metade do dano em sucesso, em vez disso não sofre dano."
    )
    "supp-frhof-holystarofmystra" -> copy(
        areaOfEffect = "Mote luminoso acima de você; ataque a até 36 m",
        damageOrHealing = "4d10 + modificador de habilidade de conjuração de dano de força ou radiante",
        attack = "Ataque mágico à distância como Ação Bônus",
        mechanics = "Um mote luminoso flutua acima de você, emitindo Luz Plena em um raio de 1,5 m e Luz Fraca por mais 1,5 m. Ao conjurar e, depois, como Ação Bônus nos turnos posteriores, pode lançar um raio brilhante contra uma criatura a até 36 m; faça um ataque mágico à distância. Em um acerto, o alvo sofre 4d10 + seu modificador de habilidade de conjuração de dano de força ou radiante, à sua escolha. Enquanto o mote existir, você recebe Cobertura de Três Quartos. Além disso, quando for bem-sucedido em um teste de resistência contra uma magia de 7º círculo ou inferior que tenha você como único alvo e não crie uma área de efeito, pode usar uma Reação para refletir a magia contra o conjurador original; o conjurador passa a ser o alvo e faz a salvaguarda contra a CD da magia dele."
    )
    "supp-frhof-laeralssilverlance" -> copy(
        range = "Pessoal (linha de 36 m por 1,5 m)",
        areaOfEffect = "Linha de 36 m de comprimento e 1,5 m de largura",
        components = "V, S, M (um broche de prata no valor mínimo de 250 PO)",
        damageOrHealing = "3d10 de dano de força",
        savingThrow = "Força; metade do dano em sucesso; falha também deixa Caído",
        mechanics = "Uma lança prateada de energia atravessa uma linha de 36 m de comprimento por 1,5 m de largura que parte de você. Cada criatura à sua escolha na linha faz um teste de resistência de Força. Em falha, sofre 3d10 de dano de força e fica Caída; em sucesso, sofre metade do dano.",
        higherLevels = "Ao conjurar com espaço de 4º círculo ou superior, o dano aumenta em 1d10 para cada nível do espaço acima do 3º."
    )
    "supp-frhof-simbulssynostodweomer" -> copy(
        mechanics = "Você imbui uma criatura tocada com energia curativa pela duração. Sempre que o alvo conjurar uma magia usando um espaço de magia, ele rola Dados de Vida não gastos em quantidade igual ao nível do espaço usado e recupera pontos de vida iguais ao total rolado + seu modificador de habilidade de conjuração. Os Dados de Vida rolados são gastos."
    )
    "supp-frhof-songalselementalsuffusion" -> copy(
        range = "Pessoal (emanação de 4,5 m)",
        areaOfEffect = "Emanação de 4,5 m centrada em você",
        components = "V, S, M (uma pérola no valor mínimo de 100 PO)",
        damageOrHealing = "2d6 de dano ácido, frio, fogo, elétrico ou trovejante; Resistência ao tipo escolhido",
        savingThrow = "Destreza; metade do dano em sucesso, sem a condição Caído",
        mechanics = "Você se imbui do poder elemental dos gênios. Ao conjurar, escolha um tipo de dano entre ácido, frio, fogo, elétrico ou trovejante; você recebe Resistência ao tipo escolhido. Ao conjurar e no início de cada um dos seus turnos subsequentes, libera um pulso elemental em uma emanação de 4,5 m centrada em você. Cada criatura à sua escolha na área faz um teste de resistência de Destreza; em falha, sofre 2d6 de dano do tipo escolhido e fica Caída. Em sucesso, sofre apenas metade do dano. Você também recebe Deslocamento de Voo de 9 m e pode pairar. **Magia de Círculo:** com conjuração de 1 minuto e Concentração até 10 minutos, cada conjurador auxiliar permite escolher uma criatura adicional que também recebe os benefícios, até o máximo de nove criaturas adicionais. Cada auxiliar deve gastar um espaço de magia de 2º círculo ou superior."
    )
    "supp-frhof-spellfireflare" -> copy(
        range = "18 m",
        damageOrHealing = "2d10 de dano radiante por clarão",
        attack = "Ataque mágico à distância; o alvo não recebe os benefícios de Meia Cobertura ou Cobertura de Três Quartos",
        mechanics = "Você dispara um clarão de Fogo Mágico contra uma criatura no alcance. Faça um ataque mágico à distância; o alvo não recebe os benefícios de Meia Cobertura nem de Cobertura de Três Quartos contra esse ataque. Em um acerto, sofre 2d10 de dano radiante.",
        higherLevels = "Ao conjurar com espaço de 2º círculo ou superior, dispara um clarão adicional para cada nível do espaço acima do 1º. Cada clarão exige uma jogada de ataque separada e pode atingir o mesmo alvo ou alvos diferentes."
    )
    "supp-frhof-spellfirestorm" -> copy(
        areaOfEffect = "Cilindro de 6 m de raio e 6 m de altura, centrado em um ponto no alcance",
        damageOrHealing = "4d10 de dano radiante",
        savingThrow = "Constituição; metade do dano em sucesso; falha também pode dissipar uma magia conjurada dentro da área",
        mechanics = "Você invoca uma coluna de Fogo Mágico em um cilindro de 6 m de raio e 6 m de altura, centrado em um ponto no alcance. O cilindro emite Luz Plena. Ao surgir, cada criatura à sua escolha na área faz um teste de resistência de Constituição, sofrendo 4d10 de dano radiante em falha ou metade em sucesso. Uma criatura também faz o teste quando entra no cilindro pela primeira vez em um turno ou termina o turno nele, mas só uma vez por turno. Enquanto estiver na área, sempre que uma criatura conjurar uma magia, deve passar em um teste de resistência de Constituição; em falha, a magia se dissipa sem efeito e a ação usada é desperdiçada, mas o espaço não é gasto. Ao conjurar, você pode designar criaturas que não serão afetadas. **Magia de Círculo:** um componente especial de safira-estrela azul no valor mínimo de 25.000 PO é consumido, o alcance passa a 1 milha e a magia deixa de exigir Concentração. Com 1–3 auxiliares, o cilindro tem 12 m de raio e altura e dura 1 hora; com 4–6 auxiliares, 18 m e 18 m por 8 horas; com 7 ou mais auxiliares, 30 m e 30 m por 24 horas. Cada auxiliar deve gastar um espaço de magia de 3º círculo ou superior. A versão de Círculo termina se um dos conjuradores auxiliares participar de outra Magia de Círculo de Tempestade de Fogo Mágico."
        ,higherLevels = "Ao conjurar com espaço de 5º círculo ou superior, o dano radiante aumenta em 1d10 para cada nível do espaço acima do 4º."
    )
    "supp-frhof-sylunesviper" -> copy(
        components = "V, S, M (uma presa de serpente)",
        damageOrHealing = "15 pontos de vida temporários; mordida causa 1d6 de dano de força e deixa Envenenado",
        attack = "Ataque mágico à distância por meio da víbora, contra criatura a até 15 m",
        mechanics = "Uma víbora espectral envolve você pela duração. Você recebe 15 pontos de vida temporários; a magia termina antecipadamente se perder todos esses PV temporários. Você também recebe Deslocamento de Escalada igual ao seu deslocamento normal. Como Ação Mágica, pode fazer a víbora atacar uma criatura a até 15 m; faça um ataque mágico à distância. Em um acerto, o alvo sofre 1d6 de dano de força e fica Envenenado até o início do seu próximo turno. Enquanto estiver Envenenado por este efeito, fica Incapacitado.",
        higherLevels = "Ao conjurar com espaço de 4º círculo ou superior, os PV temporários aumentam em 5 e o dano da mordida aumenta em 1d6 para cada nível do espaço acima do 3º."
    )
    "supp-frhof-wardaway" -> copy(
        components = "V, S, M (uma pequena mão de argila)",
        damageOrHealing = "2d4 de dano de força; +2d4 por nível de espaço acima do 1º",
        savingThrow = "Constituição; em sucesso, metade do dano e nenhum efeito adicional; Construtos e Mortos-vivos têm sucesso automaticamente",
        mechanics = "Você lança uma força arcana contra uma criatura no alcance. O alvo faz um teste de resistência de Constituição; Construtos e Mortos-vivos são bem-sucedidos automaticamente. Em falha, sofre 2d4 de dano de força, tem o deslocamento reduzido à metade até o início do seu próximo turno e, no próximo turno, pode realizar uma ação ou uma Ação Bônus, mas não ambas. Em sucesso, sofre apenas metade do dano.",
        higherLevels = "Ao conjurar com espaço de 2º círculo ou superior, o dano de força aumenta em 2d4 para cada nível do espaço acima do 1º."
    )

    // Eberron: Forge of the Artificer — Servo Homúnculo.
    "supp-efa-homunculusservant" -> copy(
        castingTime = "1 hora ou Ritual",
        range = "3 m",
        components = "V, S, M (uma gema no valor mínimo de 100 PO)",
        areaOfEffect = "Um Homúnculo Servo Minúsculo em espaço desocupado no alcance",
        damageOrHealing = "PV: 5 + 5 por nível do espaço; Ataque Força: 1d6 + nível do espaço de dano de força",
        attack = "Ataque Força corpo a corpo (alcance 1,5 m) ou à distância (alcance 9 m); bônus igual ao seu modificador de ataque mágico",
        mechanics = "Você invoca um Homúnculo Servo especial em um espaço desocupado no alcance. Se já tiver um homúnculo criado por esta magia, ele é substituído pelo novo. Você escolhe a aparência. Ele é um aliado seu e dos seus aliados, compartilha sua Iniciativa e age imediatamente depois de você. Obedece aos seus comandos sem exigir ação; sem comando, usa Esquivar e se move para evitar perigo.\n\n**Bloco de Estatísticas — Homúnculo Servo:** Construto Minúsculo e Neutro; CA 13; PV 5 + 5 por nível do espaço; Deslocamento 6 m, Voo 9 m. FOR 4 (−3), DES 15 (+2), CON 12 (+1), INT 10 (+0), SAB 10 (+0), CAR 7 (−2). Imunidade a dano venenoso e às condições Exaustão e Envenenado. Sentidos: Visão no Escuro 18 m; Percepção Passiva 10. Idiomas: telepatia 1,6 km, que funciona apenas com você. **Evasão:** quando for submetido a um efeito que permita salvaguarda de Destreza para sofrer metade do dano, não sofre dano em sucesso e sofre apenas metade em falha; não pode usar essa característica se estiver Incapacitado. **Vínculo Mágico:** adiciona o nível do espaço da magia a qualquer teste de atributo ou salvaguarda que fizer. **Golpe de Força:** ataque corpo a corpo ou à distância usando seu modificador de ataque mágico; alcance corpo a corpo 1,5 m ou distância 9 m; acerto causa 1d6 + nível do espaço de dano de força. **Canalizar Magia (Reação):** quando você conjurar uma magia com alcance Toque e o homúnculo estiver a até 36 m, ele pode entregar a magia por meio do próprio toque.",
        higherLevels = "Use o nível do espaço usado para a magia no lugar do nível da magia em todos os valores do bloco de estatísticas do Homúnculo Servo."
    )

    else -> this
}


private fun LibrarySpell.withTashaSummonStatBlocks(): LibrarySpell = when (id) {
    "supp-tce-summonaberration" -> copy(
        statBlock = """
            Bloco de Estatísticas — Espírito Aberrante
            Médio (aberração); CA 11 + nível do espaço (armadura natural); PV 40 + 10 por nível do espaço acima do 4º; deslocamento 9 m; voo 9 m (pairar, apenas Beholderkin).
            FOR 16 (+3) | DES 10 (+0) | CON 15 (+2) | INT 16 (+3) | SAB 10 (+0) | CAR 6 (−2).
            Imunidade a dano: psíquico. Sentidos: visão no escuro 18 m; Percepção passiva 10. Idiomas: Subcomum Profundo; compreende os idiomas falados por você. Desafio: —. Bônus de Proficiência: igual ao seu.
            Regeneração (apenas Slaad): recupera 5 PV no início do turno se tiver ao menos 1 PV.
            Aura Sussurrante (apenas Star Spawn): no início de cada turno do espírito, cada criatura a até 1,5 m faz salvaguarda de Sabedoria contra sua CD de magia; em falha sofre 2d6 de dano psíquico. Não funciona se o espírito estiver Incapacitado.
            Ações — Multiataque: realiza um número de ataques igual à metade do nível do espaço, arredondada para baixo.
            Garras (apenas Slaad): ataque corpo a corpo usando seu modificador de ataque mágico, alcance 1,5 m; acerto causa 1d10 + 3 + nível do espaço de dano cortante. Uma criatura atingida não recupera PV até o início do próximo turno do espírito.
            Raio Ocular (apenas Beholderkin): ataque mágico à distância usando seu modificador de ataque mágico, alcance 45 m; acerto causa 1d8 + 3 + nível do espaço de dano psíquico.
            Pancada Psíquica (apenas Star Spawn): ataque mágico corpo a corpo usando seu modificador de ataque mágico, alcance 1,5 m; acerto causa 1d8 + 3 + nível do espaço de dano psíquico.
        """.trimIndent()
    )
    "supp-tce-summonbeast" -> copy(
        statBlock = """
            Bloco de Estatísticas — Espírito Bestial
            Pequeno (besta); CA 11 + nível do espaço (armadura natural); PV 20 (Ar) ou 30 (Terra/Água) + 5 por nível do espaço acima do 2º; deslocamento 9 m; escalada 9 m (Terra), voo 18 m (Ar) ou natação 9 m (Água).
            FOR 18 (+4) | DES 11 (+0) | CON 16 (+3) | INT 4 (−3) | SAB 14 (+2) | CAR 5 (−3).
            Sentidos: visão no escuro 18 m; Percepção passiva 12. Idiomas: compreende os idiomas falados por você. Desafio: —. Bônus de Proficiência: igual ao seu.
            Sobrevoo (apenas Ar): não provoca ataques de oportunidade ao sair do alcance de uma criatura voando.
            Táticas de Matilha (Terra e Água): tem Vantagem no ataque contra uma criatura se ao menos um aliado do espírito estiver a até 1,5 m do alvo e não estiver Incapacitado.
            Respiração Aquática (apenas Água): só consegue respirar debaixo d'água.
            Ações — Multiataque: realiza um número de ataques igual à metade do nível do espaço, arredondada para baixo.
            Dilacerar: ataque corpo a corpo usando seu modificador de ataque mágico, alcance 1,5 m; acerto causa 1d8 + 4 + nível do espaço de dano perfurante.
        """.trimIndent()
    )
    "supp-tce-summoncelestial" -> copy(
        statBlock = """
            Bloco de Estatísticas — Espírito Celestial
            Grande (celestial); CA 11 + nível do espaço (armadura natural), ou +2 adicionais na forma Defensor; PV 40 + 10 por nível do espaço acima do 5º; deslocamento 9 m; voo 12 m.
            FOR 16 (+3) | DES 14 (+2) | CON 16 (+3) | INT 10 (+0) | SAB 14 (+2) | CAR 16 (+3).
            Resistência a dano: radiante. Imunidade a condições: Enfeitiçado e Amedrontado. Sentidos: visão no escuro 18 m; Percepção passiva 12. Idiomas: Celestial; compreende os idiomas falados por você. Desafio: —. Bônus de Proficiência: igual ao seu.
            Ações — Multiataque: realiza um número de ataques igual à metade do nível do espaço, arredondada para baixo.
            Arco Radiante (apenas Vingador): ataque à distância usando seu modificador de ataque mágico, alcance 45/180 m; acerto causa 2d6 + 2 + nível do espaço de dano radiante.
            Maça Radiante (apenas Defensor): ataque corpo a corpo usando seu modificador de ataque mágico, alcance 1,5 m; acerto causa 1d10 + 3 + nível do espaço de dano radiante. Depois, o celestial escolhe a si mesmo ou uma criatura que veja a até 3 m do alvo; o escolhido recebe 1d10 PV temporários.
            Toque Curativo (1/dia): toca outra criatura, que recupera magicamente 2d8 + nível do espaço PV.
        """.trimIndent()
    )
    "supp-tce-summonconstruct" -> copy(
        statBlock = """
            Bloco de Estatísticas — Espírito Construto
            Médio (construto); CA 13 + nível do espaço (armadura natural); PV 40 + 15 por nível do espaço acima do 4º; deslocamento 9 m.
            FOR 18 (+4) | DES 10 (+0) | CON 18 (+4) | INT 14 (+2) | SAB 11 (+0) | CAR 5 (−3).
            Resistência a dano: venenoso. Imunidade a condições: Enfeitiçado, Exaustão, Amedrontado, Incapacitado, Paralisado, Petrificado e Envenenado. Sentidos: visão no escuro 18 m; Percepção passiva 10. Idiomas: compreende os idiomas falados por você. Desafio: —. Bônus de Proficiência: igual ao seu.
            Corpo Aquecido (apenas Metal): uma criatura que toque o construto ou o acerte com ataque corpo a corpo a até 1,5 m sofre 1d10 de dano de fogo.
            Letargia Pétrea (apenas Pedra): quando uma criatura que o construto possa ver começa o turno a até 3 m dele, o construto pode forçá-la a fazer salvaguarda de Sabedoria contra sua CD de magia. Em falha, ela não pode usar Reações e tem o deslocamento reduzido à metade até o início do próximo turno.
            Ações — Multiataque: realiza um número de ataques igual à metade do nível do espaço, arredondada para baixo.
            Pancada: ataque corpo a corpo usando seu modificador de ataque mágico, alcance 1,5 m; acerto causa 1d8 + 4 + nível do espaço de dano contundente.
            Reação — Chicote Furioso (apenas Argila): quando sofre dano, faz um ataque de Pancada contra uma criatura aleatória a até 1,5 m. Se não houver criatura ao alcance, move-se até metade do deslocamento em direção a um inimigo que veja, sem provocar ataques de oportunidade.
        """.trimIndent()
    )
    "supp-tce-summonelemental" -> copy(
        statBlock = """
            Bloco de Estatísticas — Espírito Elemental
            Médio (elemental); CA 11 + nível do espaço (armadura natural); PV 50 + 10 por nível do espaço acima do 4º; deslocamento 12 m; escavação 12 m (Terra), voo 12 m com pairar (Ar) ou natação 12 m (Água).
            FOR 18 (+4) | DES 15 (+2) | CON 17 (+3) | INT 4 (−3) | SAB 10 (+0) | CAR 16 (+3).
            Resistências a dano: ácido (Água); elétrico e trovejante (Ar); perfurante e cortante (Terra). Imunidades a dano: venenoso; fogo (Fogo). Imunidade a condições: Exaustão, Amedrontado, Paralisado, Petrificado, Envenenado e Inconsciente. Sentidos: visão no escuro 18 m; Percepção passiva 10. Idiomas: Primordial; compreende os idiomas falados por você. Desafio: —. Bônus de Proficiência: igual ao seu.
            Forma Amorfa (Ar, Fogo e Água): consegue atravessar um espaço de até 2,5 cm de largura sem se espremer.
            Ações — Multiataque: realiza um número de ataques igual à metade do nível do espaço, arredondada para baixo.
            Pancada: ataque corpo a corpo usando seu modificador de ataque mágico, alcance 1,5 m; acerto causa 1d10 + 4 + nível do espaço de dano contundente (Ar, Terra e Água) ou de fogo (Fogo).
        """.trimIndent()
    )
    "supp-tce-summonfey" -> copy(
        statBlock = """
            Bloco de Estatísticas — Espírito Feérico
            Pequeno (feérico); CA 12 + nível do espaço (armadura natural); PV 30 + 10 por nível do espaço acima do 3º; deslocamento 12 m.
            FOR 13 (+1) | DES 16 (+3) | CON 14 (+2) | INT 14 (+2) | SAB 11 (+0) | CAR 16 (+3).
            Imunidade a condições: Enfeitiçado. Sentidos: visão no escuro 18 m; Percepção passiva 10. Idiomas: Silvestre; compreende os idiomas falados por você. Desafio: —. Bônus de Proficiência: igual ao seu.
            Ações — Multiataque: realiza um número de ataques igual à metade do nível do espaço, arredondada para baixo.
            Espada Curta: ataque corpo a corpo usando seu modificador de ataque mágico, alcance 1,5 m; acerto causa 1d6 + 3 + nível do espaço de dano perfurante e 1d6 de dano de força.
            Ação Bônus — Passo Feérico: teleporta-se magicamente até 9 m para um espaço desocupado que possa ver e aplica o efeito da emoção escolhida:
            Furioso: tem Vantagem na próxima jogada de ataque que fizer antes do fim do turno.
            Alegre: força uma criatura que veja a até 3 m a fazer salvaguarda de Sabedoria contra sua CD de magia; em falha, fica Enfeitiçada por você e pelo feérico por 1 minuto ou até sofrer dano.
            Travesso: cria escuridão mágica em um cubo de 1,5 m situado a até 1,5 m do feérico; ela dura até o fim do próximo turno dele.
        """.trimIndent()
    )
    "supp-tce-summonfiend" -> copy(
        statBlock = """
            Bloco de Estatísticas — Espírito Ínfero
            Grande (ínfero); CA 12 + nível do espaço (armadura natural); PV 50 (Demônio), 40 (Diabo) ou 60 (Yugoloth) + 15 por nível do espaço acima do 6º; deslocamento 12 m; escalada 12 m (Demônio) ou voo 18 m (Diabo).
            FOR 13 (+1) | DES 16 (+3) | CON 15 (+2) | INT 10 (+0) | SAB 10 (+0) | CAR 16 (+3).
            Resistência a dano: fogo. Imunidade a dano: venenoso. Imunidade a condições: Envenenado. Sentidos: visão no escuro 18 m; Percepção passiva 10. Idiomas: Abissal e Infernal; telepatia 18 m. Desafio: —. Bônus de Proficiência: igual ao seu.
            Morte Explosiva (apenas Demônio): quando o ínfero chega a 0 PV ou a magia termina, explode. Cada criatura a até 3 m faz salvaguarda de Destreza contra sua CD de magia; em falha sofre 2d10 + nível do espaço de dano de fogo, ou metade em sucesso.
            Visão Diabólica (apenas Diabo): escuridão mágica não prejudica sua visão no escuro.
            Resistência à Magia: tem Vantagem nas salvaguardas contra magias e outros efeitos mágicos.
            Ações — Multiataque: realiza um número de ataques igual à metade do nível do espaço, arredondada para baixo.
            Mordida (apenas Demônio): ataque corpo a corpo usando seu modificador de ataque mágico, alcance 1,5 m; acerto causa 1d12 + 3 + nível do espaço de dano necrótico.
            Garras (apenas Yugoloth): ataque corpo a corpo usando seu modificador de ataque mágico, alcance 1,5 m; acerto causa 1d8 + 3 + nível do espaço de dano cortante. Depois do ataque, acerte ou erre, teleporta-se até 9 m para um espaço desocupado que veja.
            Arremessar Chamas (apenas Diabo): ataque mágico à distância usando seu modificador de ataque mágico, alcance 45 m; acerto causa 2d6 + 3 + nível do espaço de dano de fogo. Um objeto inflamável que não esteja sendo vestido ou carregado também pega fogo.
        """.trimIndent()
    )
    "supp-tce-summonshadowspawn" -> copy(
        statBlock = """
            Bloco de Estatísticas — Espírito das Sombras
            Médio (monstruosidade); CA 11 + nível do espaço (armadura natural); PV 35 + 15 por nível do espaço acima do 3º; deslocamento 12 m.
            FOR 13 (+1) | DES 16 (+3) | CON 15 (+2) | INT 4 (−3) | SAB 10 (+0) | CAR 16 (+3).
            Resistência a dano: necrótico. Imunidade a condições: Amedrontado. Sentidos: visão no escuro 36 m; Percepção passiva 10. Idiomas: compreende os idiomas falados por você. Desafio: —. Bônus de Proficiência: igual ao seu.
            Frenesi do Terror (apenas Fúria): tem Vantagem nas jogadas de ataque contra criaturas Amedrontadas.
            Peso da Tristeza (apenas Desespero): uma criatura, exceto você, que comece o turno a até 1,5 m do espírito tem seu deslocamento reduzido em 6 m até o início do próximo turno dela.
            Ações — Multiataque: realiza um número de ataques igual à metade do nível do espaço, arredondada para baixo.
            Mão Gélida: ataque corpo a corpo usando seu modificador de ataque mágico, alcance 1,5 m; acerto causa 1d12 + 3 + nível do espaço de dano de frio.
            Grito Aterrador (1/dia): cada criatura a até 9 m faz salvaguarda de Sabedoria contra sua CD de magia; em falha, fica Amedrontada pelo espírito por 1 minuto. Pode repetir a salvaguarda ao fim de cada turno, encerrando o efeito em sucesso.
            Ação Bônus — Furtividade Sombria (apenas Medo): enquanto estiver em penumbra ou escuridão, realiza a ação Esconder-se.
        """.trimIndent()
    )
    "supp-tce-summonundead" -> copy(
        statBlock = """
            Bloco de Estatísticas — Espírito Morto-Vivo
            Médio (morto-vivo); CA 11 + nível do espaço (armadura natural); PV 30 (Fantasmagórico/Pútrido) ou 20 (Esquelético) + 10 por nível do espaço acima do 3º; deslocamento 9 m; voo 12 m com pairar (Fantasmagórico).
            FOR 12 (+1) | DES 16 (+3) | CON 15 (+2) | INT 4 (−3) | SAB 10 (+0) | CAR 9 (−1).
            Imunidades a dano: necrótico e venenoso. Imunidade a condições: Exaustão, Amedrontado, Paralisado e Envenenado. Sentidos: visão no escuro 18 m; Percepção passiva 10. Idiomas: compreende os idiomas falados por você. Desafio: —. Bônus de Proficiência: igual ao seu.
            Aura de Putrefação (apenas Pútrido): qualquer criatura, exceto você, que comece o turno a até 1,5 m do espírito faz salvaguarda de Constituição contra sua CD de magia; em falha, fica Envenenada até o início do próximo turno dela.
            Passagem Incorpórea (apenas Fantasmagórico): atravessa criaturas e objetos como se fossem terreno difícil. Se terminar o turno dentro de um objeto, é deslocado para o espaço desocupado mais próximo e sofre 1d10 de dano de força para cada 1,5 m percorrido.
            Ações — Multiataque: realiza um número de ataques igual à metade do nível do espaço, arredondada para baixo.
            Toque Mortal (apenas Fantasmagórico): ataque corpo a corpo usando seu modificador de ataque mágico, alcance 1,5 m; acerto causa 1d8 + 3 + nível do espaço de dano necrótico. O alvo faz salvaguarda de Sabedoria contra sua CD de magia; em falha, fica Amedrontado pelo morto-vivo até o fim do próximo turno dele.
            Raio Sepulcral (apenas Esquelético): ataque mágico à distância usando seu modificador de ataque mágico, alcance 45 m; acerto causa 2d4 + 3 + nível do espaço de dano necrótico.
            Garra Apodrecida (apenas Pútrido): ataque corpo a corpo usando seu modificador de ataque mágico, alcance 1,5 m; acerto causa 1d6 + 3 + nível do espaço de dano cortante. Se o alvo estiver Envenenado, faz salvaguarda de Constituição contra sua CD de magia; em falha, fica Paralisado até o fim do próximo turno dele.
        """.trimIndent()
    )
    else -> this
}




private fun LibrarySpell.withMagenCreatureStatBlocks(): LibrarySpell = when (id) {
    "supp-idrotf-createmagen" -> copy(
        statBlock = """
            Bloco de Estatísticas — Demos Magen
            Construto Médio; tendência: sem tendência; CA 16 (cota de malha); PV 51 (6d8 + 24); deslocamento 9 m.
            FOR 14 (+2) | DES 14 (+2) | CON 18 (+4) | INT 10 (+0) | SAB 10 (+0) | CAR 7 (−2).
            Imunidade a dano: venenoso. Imunidade a condições: Enfeitiçado, Exaustão, Amedrontado, Paralisado e Envenenado. Sentidos: Percepção passiva 10. Idiomas: compreende os idiomas do criador, mas não fala. Desafio 2 (450 XP); Bônus de Proficiência +2.
            CARACTERÍSTICAS
            Fim Ígneo: ao morrer, o corpo se desfaz em fogo e fumaça inofensivos, deixando no chão tudo o que vestia ou carregava.
            Resistência à Magia: tem Vantagem em testes de resistência contra magias e outros efeitos mágicos.
            Natureza Incomum: não precisa respirar, comer, beber ou dormir.
            AÇÕES
            Ataque Múltiplo: realiza dois ataques corpo a corpo.
            Espada Grande: ataque corpo a corpo com arma, +4 para acertar, alcance 1,5 m, um alvo; acerto causa 9 (2d6 + 2) de dano cortante.
            Besta Leve: ataque à distância com arma, +4 para acertar, alcance 24/96 m, um alvo; acerto causa 6 (1d8 + 2) de dano perfurante.

            Bloco de Estatísticas — Galvan Magen
            Construto Médio; tendência: sem tendência; CA 14; PV 68 (8d8 + 32); deslocamento 9 m, voo 9 m (pairar).
            FOR 10 (+0) | DES 18 (+4) | CON 18 (+4) | INT 12 (+1) | SAB 10 (+0) | CAR 7 (−2).
            Imunidade a dano: elétrico e venenoso. Imunidade a condições: Enfeitiçado, Exaustão, Amedrontado, Paralisado e Envenenado. Sentidos: Percepção passiva 10. Idiomas: compreende os idiomas do criador, mas não fala. Desafio 3 (700 XP); Bônus de Proficiência +2.
            CARACTERÍSTICAS
            Fim Ígneo: ao morrer, o corpo se desfaz em fogo e fumaça inofensivos, deixando no chão tudo o que vestia ou carregava.
            Resistência à Magia: tem Vantagem em testes de resistência contra magias e outros efeitos mágicos.
            Natureza Incomum: não precisa respirar, comer, beber ou dormir.
            AÇÕES
            Ataque Múltiplo: realiza dois ataques de Toque Eletrizante.
            Toque Eletrizante: ataque mágico corpo a corpo, +6 para acertar, alcance 1,5 m, um alvo; o ataque tem Vantagem se o alvo estiver usando armadura de metal; acerto causa 7 (1d6 + 4) de dano elétrico.
            Descarga Estática (Recarga 5–6): libera um relâmpago em uma linha de 18 m de comprimento e 1,5 m de largura. Cada criatura na linha faz um teste de resistência de Destreza CD 14, com Desvantagem se estiver usando armadura de metal. Falha: 22 (4d10) de dano elétrico; sucesso: metade do dano.

            Bloco de Estatísticas — Hypnos Magen
            Construto Médio; tendência: sem tendência; CA 12; PV 34 (4d8 + 16); deslocamento 9 m.
            FOR 10 (+0) | DES 14 (+2) | CON 18 (+4) | INT 14 (+2) | SAB 10 (+0) | CAR 7 (−2).
            Imunidade a dano: venenoso. Imunidade a condições: Enfeitiçado, Exaustão, Amedrontado, Paralisado e Envenenado. Sentidos: Percepção passiva 10. Idiomas: compreende os idiomas do criador, mas não fala; telepatia 9 m. Desafio 1 (200 XP); Bônus de Proficiência +2.
            CARACTERÍSTICAS
            Fim Ígneo: ao morrer, o corpo se desfaz em fogo e fumaça inofensivos, deixando no chão tudo o que vestia ou carregava.
            Resistência à Magia: tem Vantagem em testes de resistência contra magias e outros efeitos mágicos.
            Natureza Incomum: não precisa respirar, comer, beber ou dormir.
            AÇÕES
            Chicote Psíquico: escolhe uma criatura que possa ver a até 18 m. O alvo faz um teste de resistência de Sabedoria CD 12; em falha, sofre 11 (2d10) de dano psíquico.
            Sugestão: conjura a magia Sugestão (CD 12), sem componentes materiais. O alvo deve ser uma criatura com a qual consiga se comunicar por telepatia. Se o alvo for bem-sucedido no teste de resistência, fica imune à Sugestão deste Magen pelas próximas 24 horas. A habilidade de conjuração é Inteligência.
        """.trimIndent()
    )
    else -> this
}

private fun LibrarySpell.withVerifiedSupplementData(): LibrarySpell {
    val slug = id.removePrefix("supp-xge-")
    val verifiedClasses = when {
        id.startsWith("supp-xge-") -> xgeClassSpellSlugs
            .filterValues { slug in it }
            .keys
            .joinToString(", ")
            .ifBlank { classes }
        else -> supplementClassOverrides[id] ?: classes
    }

    var result = copy(classes = verifiedClasses)
    verifiedSupplementComponents[id]?.let { result = result.copy(components = it) }
    if (higherLevels == GENERIC_HIGHER_LEVELS_PLACEHOLDER) {
        result = result.copy(higherLevels = verifiedSupplementUpcasting[id])
    }

    result = when (id) {
        "supp-xge-healingspirit" -> result.copy(
            areaOfEffect = "Espaço do espírito; cubo de 1,5 m",
            damageOrHealing = "1d6 pontos de vida por ativação",
            mechanics = "Uma criatura que entre no espaço do espírito pela primeira vez em um turno ou comece o turno nele pode recuperar 1d6 PV (sem ação). O espírito pode curar um número de vezes igual a 1 + seu modificador de habilidade de conjuração (mínimo 2); depois desaparece. Como ação bônus, você pode mover o espírito até 9 m."
        )
        "supp-xge-holyweapon" -> result.copy(
            damageOrHealing = "Ataques com a arma: +2d8 radiante; explosão final: 4d8 radiante",
            savingThrow = "Constituição; sucesso reduz o dano da explosão à metade e evita a cegueira",
            mechanics = "A arma emite luz plena em um raio de 9 m e penumbra por mais 9 m, torna-se mágica se ainda não for e causa +2d8 radiante nos acertos. Como ação bônus, você pode encerrar a magia e fazer a arma emitir uma explosão: criaturas escolhidas que você veja a até 9 m da arma fazem teste de Constituição; falha causa 4d8 radiante e cegueira por 1 minuto. Uma criatura cega pode repetir o teste ao final de cada turno, encerrando a cegueira em sucesso."
        )
        "supp-egw-ravenousvoid" -> result.copy(
            areaOfEffect = "Esfera de 6 m de raio; terreno difícil na esfera e em até 30 m ao redor",
            damageOrHealing = "5d10 de dano de energia (força)",
            savingThrow = "Força",
            mechanics = "Criaturas que começam o turno a até 30 m da esfera fazem teste de Força ou são puxadas em linha reta para o centro. Criaturas que entram na esfera pela primeira vez no turno ou começam o turno nela sofrem o dano e ficam impedidas. Uma criatura impedida pode gastar uma ação para tentar escapar com um teste de Força contra a CD da magia. Objetos não mágicos soltos são puxados para o centro; objetos não mágicos desprotegidos totalmente dentro da esfera são destruídos. Uma criatura reduzida a 0 PV pela magia é aniquilada, junto com seus itens não mágicos."
        )
        "supp-xge-lifetransference" -> result.copy(
            classes = "Clérigo, Mago",
            description = "Você sofre 4d8 de dano necrótico, que não pode ser reduzido. Uma criatura que você possa ver no alcance recupera pontos de vida iguais ao dobro do dano necrótico que você sofreu.",
            damageOrHealing = "4d8 de dano necrótico ao conjurador; o alvo recupera o dobro do dano sofrido",
            mechanics = "O dano sofrido pelo conjurador não pode ser reduzido por nenhum meio."
        )
        "supp-llk-galderstower" -> result.copy(
            classes = "Mago",
            areaOfEffect = "Torre de dois andares; cada piso tem cerca de 9 m² e 3 m de altura",
            mechanics = "A torre é firme, seca e protegida das condições externas. O conjurador escolhe a disposição dos cômodos. Móveis e objetos criados pela magia desaparecem se forem retirados. Quando a magia termina, criaturas e objetos que não foram criados pela magia aparecem no espaço livre mais próximo. Se conjurada no mesmo local e com a mesma configuração diariamente por um ano, a torre torna-se permanente."
        )
        "supp-llk-galdersspeedycourier" -> result.copy(
            classes = "Bruxo, Mago",
            range = "3 m",
            components = "V, S, M (25 PO em moedas ou minerais equivalentes, consumidos)",
            mechanics = "Você invoca um elemental do ar Pequeno, sem forma definida, quase transparente, imune a todo dano e incapaz de interagir com criaturas ou objetos. Ele carrega um baú aberto e vazio, com interior de 90 cm por lado. Você deposita nele os itens que couberem e indica uma criatura viva que já tenha visto pessoalmente ou da qual possua parte do corpo. Ao fechar a tampa, baú e elemental reaparecem ao lado do destinatário. Se ele estiver em outro plano ou protegido contra detecção/localização mágica, o conteúdo reaparece no chão aos seus pés. O destinatário sabe o conteúdo e pode retirar os itens; somente ele pode abrir o baú. Quando o efeito termina, todo item não retirado reaparece aos seus pés. O elemental também desaparece se o destinatário ordenar que devolva os itens."
        )
        "supp-xge-abidalzimshorridwilting" -> result.copy(
            source = "Elemental Evil Player's Companion (EEPC)",
            areaOfEffect = "Cubo de 9 m de lado",
            damageOrHealing = "12d8 necrótico; metade do dano em sucesso",
            mechanics = "Todas as criaturas na área fazem um teste de Constituição. Construtos e mortos-vivos não são afetados; plantas e elementais da água fazem o teste com Desvantagem. Em falha, a criatura sofre 12d8 de dano necrótico; em sucesso, sofre metade. Plantas não mágicas comuns na área, como árvores e arbustos, murcham e morrem instantaneamente."
        )
        "supp-xge-beastbond" -> result.copy(
            source = "Elemental Evil Player's Companion (EEPC)",
            mechanics = "O alvo deve ser uma besta amigável a você ou enfeitiçada por você; a magia falha se a Inteligência da besta for 4 ou maior. O vínculo telepático permanece enquanto vocês puderem ver um ao outro: a besta compreende suas mensagens e transmite emoções e conceitos simples. Enquanto o vínculo estiver ativo, ela tem Vantagem nas jogadas de ataque contra criaturas que estejam a até 1,5 m de você e que você possa ver."
        )
        "supp-xge-controlflames" -> result.copy(
            source = "Elemental Evil Player's Companion (EEPC)",
            areaOfEffect = "Chama não mágica dentro de um cubo de 1,5 m",
            mechanics = "Escolha uma chama não mágica visível que caiba em um cubo de 1,5 m. Você pode estendê-la instantaneamente por 1,5 m em uma direção, desde que haja combustível no novo espaço; apagá-la; dobrar ou reduzir à metade as áreas de luz plena e penumbra; mudar sua cor; ou criar formas simples animadas dentro das chamas. Mudanças de luz e formas duram 1 hora. Você pode manter até três desses efeitos não instantâneos ativos ao mesmo tempo e encerrar qualquer um usando uma ação."
        )
        "supp-xge-controlwinds" -> result.copy(
            source = "Elemental Evil Player's Companion (EEPC)",
            areaOfEffect = "Cubo de 30 m de lado",
            mechanics = "Você controla o ar em um cubo de 30 m e escolhe um efeito: Rajadas, Corrente Descendente ou Corrente Ascendente. Rajadas: escolha a direção e intensidade calma, moderada ou forte; ataques com armas à distância que cruzem a área têm Desvantagem com vento moderado ou forte, e atravessar contra vento forte custa movimento adicional igual à distância percorrida. Corrente Descendente: ataques à distância na área têm Desvantagem; criaturas voadoras que entrem nela pela primeira vez no turno ou iniciem o turno voando fazem teste de Força ou ficam Caídas. Corrente Ascendente: criaturas sofrem apenas metade do dano de quedas encerradas na área e saltam até 3 m mais alto em saltos verticais. Com uma ação, você pode trocar o efeito, interrompê-lo ou reiniciá-lo."
        )
        "supp-xge-earthbind" -> result.copy(
            source = "Elemental Evil Player's Companion (EEPC)",
            mechanics = "Escolha uma criatura que você possa ver. Em falha no teste de Força, a velocidade de voo do alvo é reduzida a 0 enquanto a magia durar. Uma criatura que esteja no ar desce com segurança até 18 m por rodada, até alcançar o chão ou a magia terminar."
        )
        "supp-xge-investitureofice" -> result.copy(
            source = "Elemental Evil Player's Companion (EEPC)",
            areaOfEffect = "Cone de 4,5 m para o sopro congelante; aura de terreno gélido em 3 m",
            damageOrHealing = "4d6 de dano de frio; metade em sucesso",
            mechanics = "Você fica imune a dano de frio e resistente a dano de fogo, atravessa terreno difícil criado por gelo ou neve sem custo adicional e transforma o chão a até 3 m de você em terreno difícil para outras criaturas. Como ação, pode liberar um cone de vento congelante de 4,5 m. Criaturas na área fazem teste de Constituição; sofrem 4d6 de dano de frio em falha ou metade em sucesso. Quem falhar também tem o deslocamento reduzido à metade até o início do seu próximo turno."
        )
        "supp-xge-investitureofstone" -> result.copy(
            source = "Elemental Evil Player's Companion (EEPC)",
            areaOfEffect = "Raio de 4,5 m centrado em você para o tremor",
            mechanics = "Você recebe Resistência a dano contundente, cortante e perfurante de ataques não mágicos. Como ação, pode provocar um pequeno terremoto no chão em um raio de 4,5 m; outras criaturas sobre esse solo fazem teste de Destreza ou ficam Caídas. Você atravessa terreno difícil de terra ou pedra sem custo adicional e pode mover-se através de terra ou pedra sólida como se fosse ar, sem perturbá-la. Não pode terminar o movimento dentro da matéria: se isso ocorrer, é expelido para o espaço desocupado mais próximo, a magia termina e você fica Atordoado até o fim do seu próximo turno."
        )
        "supp-xge-investitureofwind" -> result.copy(
            source = "Elemental Evil Player's Companion (EEPC)",
            areaOfEffect = "Cubo de 4,5 m criado em um ponto visível a até 18 m",
            damageOrHealing = "2d10 contundente; metade em sucesso",
            mechanics = "Ataques com armas à distância contra você têm Desvantagem e você recebe deslocamento de voo de 18 m. Como ação, pode criar um cubo de vento giratório de 4,5 m em um ponto visível a até 18 m. Cada criatura na área faz teste de Constituição; sofre 2d10 de dano contundente em falha ou metade em sucesso. Uma criatura Grande ou menor que falhe também é empurrada até 3 m para longe do centro do cubo."
        )
        "supp-xge-maelstrom" -> result.copy(
            source = "Elemental Evil Player's Companion (EEPC)",
            areaOfEffect = "Raio de 9 m, com água de 1,5 m de profundidade",
            damageOrHealing = "6d6 contundente",
            mechanics = "Uma massa de água em redemoinho surge em uma área de raio de 9 m, centrada em um ponto visível no solo ou em um corpo d'água. A região torna-se terreno difícil. Toda criatura que iniciar seu turno na área faz um teste de Força; em falha, sofre 6d6 de dano contundente e é puxada 3 m em direção ao centro."
        )
        "supp-xge-magicstone" -> result.copy(
            source = "Elemental Evil Player's Companion (EEPC)",
            damageOrHealing = "1d6 + modificador de conjuração, contundente",
            attack = "Ataque mágico à distância",
            mechanics = "Você imbui de uma a três pedrinhas. Você ou outra criatura pode arremessar uma delas ou lançá-la com uma funda como ataque mágico à distância; uma pedra arremessada tem alcance de 18 m. Se outra pessoa fizer o ataque, ela usa seu modificador de atributo de conjuração no teste de ataque. Ao acertar, o alvo sofre 1d6 + esse modificador de dano contundente. A magia termina naquela pedra, acertando ou errando; conjurá-la novamente encerra os efeitos restantes."
        )
        "supp-xge-moldearth" -> result.copy(
            source = "Elemental Evil Player's Companion (EEPC)",
            areaOfEffect = "Cubo de 1,5 m de terra ou pedra visível",
            mechanics = "Escolha terra ou pedra visível que caiba em um cubo de 1,5 m. Você pode escavar terra solta, movê-la pelo chão e depositá-la a até 1,5 m, sem força para causar dano; criar formas, cores, palavras ou imagens que duram 1 hora; ou tornar o solo terreno difícil ou normal, conforme o estado anterior, por 1 hora. Você pode manter no máximo dois efeitos não instantâneos ativos e encerrá-los com uma ação."
        )
        "supp-xge-primordialward" -> result.copy(
            source = "Elemental Evil Player's Companion (EEPC)",
            mechanics = "Você recebe Resistência a dano ácido, frio, ígneo, elétrico e trovejante. Quando sofrer dano de um desses tipos, pode usar sua reação para ganhar Imunidade ao tipo que desencadeou a reação, inclusive contra o dano recebido naquele momento. Ao fazer isso, as Resistências concedidas pela magia terminam; a Imunidade dura até o fim do seu próximo turno, quando a magia também termina."
        )
        "supp-xge-pyrotechnics" -> result.copy(
            source = "Elemental Evil Player's Companion (EEPC)",
            areaOfEffect = "Chama não mágica em cubo de 1,5 m; fogos em raio de 3 m ou fumaça em raio de 6 m",
            mechanics = "Escolha uma chama não mágica visível que caiba em um cubo de 1,5 m dentro do alcance e apague-a, criando um dos efeitos. Fogos: cada criatura a até 3 m da chama faz teste de Constituição ou fica Cega até o fim do seu próximo turno. Fumaça: uma nuvem negra e espessa ocupa um raio de 6 m, torna a área Pesadamente Obscurecida e dura 1 minuto ou até ser dispersada por vento forte."
        )
        "supp-xge-shapewater" -> result.copy(
            source = "Elemental Evil Player's Companion (EEPC)",
            areaOfEffect = "Cubo de 1,5 m de água visível",
            mechanics = "Escolha água visível que caiba em um cubo de 1,5 m. Você pode movê-la ou alterar seu fluxo em até 1,5 m sem força para causar dano; formar e animar figuras simples por 1 hora; alterar uniformemente sua cor ou opacidade por 1 hora; ou congelá-la por 1 hora, desde que não haja criaturas nela. Você pode manter no máximo dois efeitos não instantâneos ativos e encerrá-los com uma ação."
        )
        "supp-xge-wardingwind" -> result.copy(
            source = "Elemental Evil Player's Companion (EEPC)",
            areaOfEffect = "Emanação de 3 m centrada em você",
            mechanics = "Um vento forte de cerca de 32 km/h sopra ao seu redor e acompanha você. Ele ensurdece as criaturas na área, apaga chamas desprotegidas do tamanho de uma tocha ou menores, dispersa vapor, gás e névoa que possam ser afastados por vento forte e torna a área terreno difícil para outras criaturas. Ataques com armas à distância que atravessem o vento, entrando ou saindo da área, têm Desvantagem."
        )
        "supp-xge-waterysphere" -> result.copy(
            source = "Elemental Evil Player's Companion (EEPC)",
            areaOfEffect = "Esfera de água de 1,5 m de raio; pode pairar até 3 m do chão",
            mechanics = "Criaturas no espaço da esfera fazem teste de Força. Em sucesso, são ejetadas para um espaço desocupado à sua escolha fora dela; criaturas Enormes ou maiores passam automaticamente, e criaturas Grandes ou menores podem escolher falhar. Em falha, ficam Contidas e submersas. A esfera pode conter até quatro criaturas Médias ou menores ou uma Grande; no fim de cada turno, uma criatura contida repete o teste para escapar. Como ação, você move a esfera até 9 m em linha reta, levando as criaturas contidas. Quando a magia termina, ela cai, apaga chamas comuns a até 9 m, derruba as criaturas contidas e a água desaparece."
        )
        "supp-xge-whirlwind" -> result.copy(
            source = "Elemental Evil Player's Companion (EEPC)",
            areaOfEffect = "Cilindro de 3 m de raio e 9 m de altura",
            damageOrHealing = "10d6 contundente; metade em sucesso",
            mechanics = "Um redemoinho forma um cilindro de 3 m de raio e 9 m de altura. Como ação, você o move até 9 m pelo solo; ele suga objetos Médios ou menores que estejam soltos e não sejam vestidos ou carregados. Uma criatura faz teste de Destreza na primeira vez em cada turno que entrar na área ou quando o redemoinho entrar no espaço dela; sofre 10d6 de dano contundente em falha ou metade em sucesso. Uma criatura Grande ou menor que falhe também faz teste de Força ou fica Contida. No início de cada turno, criaturas contidas sobem 1,5 m dentro do redemoinho; acompanham seu movimento e caem quando a magia termina, salvo se puderem permanecer no ar. A criatura pode usar uma ação para fazer teste de Força ou Destreza contra sua CD; em sucesso, escapa e é arremessada 3d6 × 3 m em direção aleatória."
        )
        "supp-xge-absorbelements" -> result.copy(
            source = "Elemental Evil Player's Companion (EEPC)",
            damageOrHealing = "O próximo ataque corpo a corpo causa 1d6 adicional do tipo elemental absorvido",
            mechanics = "Use sua reação quando sofrer dano ácido, frio, ígneo, elétrico ou trovejante. Você recebe Resistência ao tipo de dano que desencadeou a reação até o início do seu próximo turno. Na primeira vez em que acertar um ataque corpo a corpo nesse próximo turno, o alvo sofre 1d6 de dano adicional do tipo absorvido e a magia termina."
        )
        "supp-xge-createbonfire" -> result.copy(
            source = "Elemental Evil Player's Companion (EEPC)",
            areaOfEffect = "Cubo de 1,5 m em um espaço no chão",
            damageOrHealing = "1d8 de fogo; 2d8 no nível 5, 3d8 no nível 11 e 4d8 no nível 17",
            mechanics = "Você cria uma fogueira mágica no chão, ocupando um cubo de 1,5 m. Uma criatura no espaço quando a magia é conjurada faz um teste de Destreza; em falha, sofre 1d8 de dano de fogo. A criatura também repete o teste quando entra no espaço pela primeira vez em um turno ou termina o turno nele. A fogueira incendeia objetos inflamáveis na área que não estejam sendo vestidos ou carregados. O dano aumenta nos níveis de personagem 5, 11 e 17."
        )
        "supp-xge-frostbite" -> result.copy(
            source = "Elemental Evil Player's Companion (EEPC)",
            damageOrHealing = "1d6 de frio; 2d6 no nível 5, 3d6 no nível 11 e 4d6 no nível 17",
            mechanics = "Uma criatura visível faz um teste de resistência de Constituição. Em falha, sofre 1d6 de dano de frio e tem Desvantagem na próxima jogada de ataque com arma que realizar antes do fim do próximo turno dela. O dano aumenta nos níveis de personagem 5, 11 e 17."
        )
        "supp-xge-gust" -> result.copy(
            source = "Elemental Evil Player's Companion (EEPC)",
            mechanics = "Escolha um dos efeitos em um ponto visível dentro do alcance: uma criatura Média ou menor escolhida faz teste de Força ou é empurrada até 1,5 m para longe de você; um objeto solto que não esteja sendo segurado ou carregado e pese até 2,3 kg é empurrado até 3 m para longe de você, sem força para causar dano; ou você cria um efeito sensorial inofensivo com o ar, como farfalhar folhas, bater uma veneziana ou agitar roupas."
        )
        "supp-xge-tidalwave" -> result.copy(
            source = "Elemental Evil Player's Companion (EEPC)",
            areaOfEffect = "Área de até 9,14 m de comprimento, 3,05 m de largura e 3,05 m de altura",
            damageOrHealing = "4d8 contundente; metade em sucesso",
            mechanics = "Uma onda de água desaba sobre a área escolhida. Cada criatura nela faz teste de Destreza; em falha, sofre 4d8 de dano contundente e fica Caída; em sucesso, sofre metade do dano e não fica Caída. Depois, a água se espalha pelo chão em todas as direções, apagando chamas desprotegidas na área e a até 9 m dela, e desaparece."
        )
        "supp-xge-thunderclap" -> result.copy(
            source = "Elemental Evil Player's Companion (EEPC)",
            areaOfEffect = "Criaturas a até 1,5 m de você",
            damageOrHealing = "1d6 trovejante; 2d6 no nível 5, 3d6 no nível 11 e 4d6 no nível 17",
            mechanics = "Você cria uma explosão de som trovejante, audível a até 30 m. Cada criatura dentro do alcance, exceto você, faz um teste de resistência de Constituição; em falha, sofre 1d6 de dano trovejante. O dano aumenta nos níveis de personagem 5, 11 e 17."
        )
        "supp-xge-investitureofflame" -> result.copy(
            source = "Elemental Evil Player's Companion (EEPC)",
            areaOfEffect = "Emanação de luz de 9 m; linha de fogo de 4,57 m por 1,52 m",
            damageOrHealing = "1d10 de fogo por aproximação; linha de fogo causa 4d8",
            mechanics = "Chamas cobrem seu corpo sem feri-lo, emitindo Luz Plena em 9 m e Penumbra por mais 9 m. Você fica imune a dano de fogo e resistente a dano de frio. Uma criatura que se aproxime a até 1,5 m de você pela primeira vez em um turno ou termine o turno nessa distância sofre 1d10 de dano de fogo. Como ação, você pode projetar uma linha de fogo de 4,57 m de comprimento e 1,52 m de largura; criaturas nela fazem teste de Destreza, sofrendo 4d8 de dano de fogo em falha ou metade em sucesso."
        )
        "supp-xge-immolation" -> result.copy(
            source = "Elemental Evil Player's Companion (EEPC)",
            damageOrHealing = "8d6 de fogo inicial; 4d6 no fim dos turnos em que o alvo falhar no teste",
            mechanics = "Uma criatura visível faz teste de Destreza. Em falha, sofre 8d6 de dano de fogo e começa a queimar, emitindo Luz Plena em 9 m e Penumbra por mais 9 m. No fim de cada turno dela, repete o teste: em falha, sofre 4d6 de dano de fogo; em sucesso, as chamas se extinguem e a magia termina. As chamas mágicas não podem ser apagadas por meios não mágicos. Se o dano desta magia matar o alvo, ele é reduzido a cinzas."
        )
        "supp-xge-dawn" -> result.copy(
            areaOfEffect = "Raio de 18 m centrado em um ponto dentro do alcance",
            damageOrHealing = "12d6 radiante; metade em sucesso",
            mechanics = "Uma luz solar brilhante irrompe em um raio de 18 m. Cada criatura na área faz teste de Constituição; em falha, sofre 12d6 de dano radiante e fica Cega por 1 minuto; em sucesso, sofre metade do dano e não fica Cega. Mortos-vivos e gosmas fazem o teste com Desvantagem. Uma criatura Cega pela magia repete o teste no fim de cada turno, encerrando a cegueira em sucesso. A magia dissipa a escuridão mágica na área."
        )
        "supp-xge-farstep" -> result.copy(
            mechanics = "Até a magia terminar, você pode usar uma ação bônus em cada um dos seus turnos para se teleportar até 18 m para um espaço desocupado que possa ver."
        )
        "supp-xge-enemiesabound" -> result.copy(
            mechanics = "Uma criatura faz um teste de resistência de Inteligência. Em falha, ela perde a capacidade de distinguir amigos de inimigos e passa a considerar todas as criaturas como adversárias. Sempre que escolher outra criatura como alvo de um ataque, magia ou habilidade, deve selecionar aleatoriamente entre as criaturas que consegue ver dentro do alcance daquela ação. Se uma criatura provocar um ataque de oportunidade do alvo, ele deve realizá-lo se puder. No fim de cada turno do alvo, ele repete o teste de Inteligência, encerrando o efeito em sucesso."
        )
        "supp-xge-ceremony" -> result.copy(
            mechanics = "Ao conjurar, escolha um rito; o alvo deve permanecer a até 3 m de você durante toda a conjuração. Expiação: toque uma criatura voluntária cuja tendência mudou e faça um teste de Sabedoria (Intuição) CD 20; em sucesso, restaure a tendência original. Abençoar Água: transforme um frasco de água em água benta. Passagem à Maioridade: um humanoide jovem adulto recebe 1d4 para adicionar a um teste de atributo à escolha nas próximas 24 horas; só pode receber este benefício uma vez. Dedicação: um humanoide dedicado ao serviço de sua divindade recebe 1d4 para adicionar a um teste de resistência nas próximas 24 horas; só pode receber este benefício uma vez. Rito Fúnebre: um cadáver não pode tornar-se morto-vivo por 7 dias, exceto por Desejo. Casamento: os humanoides adultos unidos recebem +2 na CA por 7 dias enquanto estiverem a até 9 m um do outro; só podem receber o benefício novamente se ficarem viúvos."
        )
        "supp-xge-createhomunculus" -> result.copy(
            damageOrHealing = "O conjurador sofre 2d4 de dano perfurante que não pode ser reduzido; o homúnculo recebe PV adicionais conforme os Dados de Vida sacrificados",
            mechanics = "Durante a conjuração, você se corta com a adaga cravejada de joias e sofre 2d4 de dano perfurante que não pode ser reduzido por nenhum meio. Seu sangue transforma argila, cinzas e raiz de mandrágora em um homúnculo, usando as estatísticas do Livro dos Monstros. Ele é seu companheiro fiel e morre se você morrer. Ao terminar um Descanso Longo, se estiver no mesmo plano que o homúnculo, você pode gastar até metade de seus Dados de Vida: role cada dado e some seu modificador de Constituição. Seu máximo de PV é reduzido pelo total e o máximo e os PV atuais do homúnculo aumentam pelo mesmo total. Você não pode ser reduzido a menos de 1 PV. Essas alterações terminam no próximo Descanso Longo; a redução do seu máximo de PV só pode ser removida antes disso se o homúnculo morrer. Você só pode ter um homúnculo por vez; conjurar novamente enquanto ele viver falha."
        )
        "supp-xge-druidgrove" -> result.copy(
            areaOfEffect = "Cubo de 9 m a 27 m de lado em área externa ou subterrânea",
            mechanics = "A área não inclui edifícios ou outras estruturas. Você escolhe criaturas amigas e uma senha que as tornam imunes aos efeitos; a área inteira emana magia. Dissipar Magia remove apenas um efeito escolhido, e a magia termina quando todos forem removidos. Névoa Sólida: preencha qualquer número de quadrados de 1,5 m no chão com névoa que deixa a área Pesadamente Obscurecida; cada 1,5 m de movimento custa 4,5 m. Vegetação Agarradora: preencha quadrados livres de névoa com vinhas que funcionam como a magia Emaranhar. Guardiões do Bosque: anime até quatro árvores com as estatísticas de árvore desperta, sem fala; elas defendem a área, obedecem seus comandos e não podem sair dela. Efeito Adicional: escolha Rajada de Vento constante em dois locais, Crescimento de Espinhos em um local ou Muralha de Vento em dois locais. Conjurada na mesma área todos os dias por um ano, torna-se permanente até ser dissipada."
        )
        "supp-xge-findgreatersteed" -> result.copy(
            areaOfEffect = "Uma montaria Grande em espaço desocupado a até 9 m",
            mechanics = "Você invoca um espírito que assume a forma de grifo, pégaso, peryton, lobo atroz, rinoceronte ou tigre-dentes-de-sabre, usando as estatísticas da criatura escolhida. Escolha se o tipo do espírito será Celestial, Feérico ou Ínfero. Se a Inteligência da forma escolhida for 5 ou menor, ela passa a 6 e entende um idioma que você fala. Você controla a montaria em combate e pode comunicar-se telepaticamente com ela a até 1,6 km. Enquanto estiver montado, magias que tenham você como único alvo também podem afetá-la. Ela desaparece temporariamente se cair a 0 PV ou se você a dispensar com uma ação; conjurar a magia novamente a restaura com todos os PV e remove suas condições. Você não pode manter simultaneamente mais de uma montaria vinculada por esta magia ou Encontrar Montaria. Com uma ação, pode encerrar o vínculo permanentemente; quando desaparecer, a montaria deixa para trás o que estiver vestindo ou carregando."
        )
        "supp-xge-infestation" -> result.copy(
            damageOrHealing = "1d6 de veneno; 2d6 no nível 5, 3d6 no nível 11 e 4d6 no nível 17",
            mechanics = "Parasitas surgem momentaneamente sobre uma criatura visível, que faz um teste de resistência de Constituição. Em falha, sofre 1d6 de dano venenoso e, se puder se mover e tiver deslocamento de pelo menos 1,5 m, move-se 1,5 m em uma direção aleatória. Role 1d4 para determinar norte, sul, leste ou oeste. Esse movimento não provoca ataques de oportunidade; se a direção estiver bloqueada, a criatura não se move. O dano aumenta nos níveis de personagem 5, 11 e 17."
        )
        "supp-xge-maddeningdarkness" -> result.copy(
            areaOfEffect = "Esfera de escuridão mágica com raio de 18 m",
            damageOrHealing = "8d8 psíquico; metade em sucesso",
            mechanics = "A escuridão mágica se espalha de um ponto escolhido e contorna esquinas. Criaturas com Visão no Escuro não conseguem enxergar através dela; luz não mágica e luz de magias de 8º círculo ou inferior não iluminam a área. Gritos, balbucios e risadas enlouquecidas são ouvidos dentro da esfera. Sempre que uma criatura começar seu turno na área, faz um teste de Sabedoria: sofre 8d8 de dano psíquico em falha ou metade em sucesso."
        )
        "supp-xge-maximiliansearthengrasp" -> result.copy(
            source = "Elemental Evil Player's Companion (EEPC)",
            areaOfEffect = "Mão de terra Média que ocupa um quadrado de 1,5 m",
            damageOrHealing = "2d6 contundente na captura e 2d6 ao esmagar; metade do dano de esmagamento em sucesso",
            mechanics = "Escolha um espaço desocupado no chão que possa ver dentro do alcance. Uma mão Média de terra compactada ergue-se e tenta agarrar uma criatura que esteja a até 1,5 m dela. O alvo faz um teste de Força; em falha, sofre 2d6 de dano contundente e fica Contido. Como ação, você pode esmagar a criatura contida: ela faz outro teste de Força, sofrendo 2d6 de dano em falha ou metade em sucesso. A criatura pode usar uma ação para fazer um teste de Força contra sua CD de magia e escapar. Como ação, você também pode mover a mão para outro espaço desocupado dentro do alcance ou fazê-la agarrar outra criatura; qualquer uma dessas opções libera o alvo anterior."
        )
        "supp-xge-mentalprison" -> result.copy(
            damageOrHealing = "5d10 psíquico ao conjurar; 10d10 se o alvo romper a prisão ilusória",
            mechanics = "Uma criatura visível faz um teste de resistência de Inteligência; uma criatura imune à condição Enfeitiçado é bem-sucedida automaticamente. Em sucesso, sofre 5d10 de dano psíquico e a magia termina. Em falha, sofre 5d10 e percebe uma cela ilusória perigosa ao seu redor; não consegue ver nem ouvir além dela e fica Contida. Se for retirada da ilusão, tentar realizar um ataque corpo a corpo através dela ou estender qualquer parte do corpo para fora, sofre 10d10 de dano psíquico e a magia termina."
        )
        "supp-xge-tollthedead" -> result.copy(
            damageOrHealing = "1d8 necrótico; 1d12 se o alvo já estiver com PV abaixo do máximo; escala para 2, 3 e 4 dados nos níveis 5, 11 e 17",
            mechanics = "Você aponta para uma criatura visível no alcance e o som de um sino fúnebre ecoa ao redor dela. O alvo faz um teste de resistência de Sabedoria; em falha, sofre 1d8 de dano necrótico. Se estiver com qualquer quantidade de PV abaixo do máximo, sofre 1d12 em vez disso. O dano aumenta para 2 dados no nível de personagem 5, 3 dados no nível 11 e 4 dados no nível 17, mantendo o tipo de dado determinado pela condição do alvo."
        )
        "supp-xge-wordofradiance" -> result.copy(
            areaOfEffect = "Criaturas escolhidas que você possa ver a até 1,5 m",
            damageOrHealing = "1d6 radiante; 2d6 no nível 5, 3d6 no nível 11 e 4d6 no nível 17",
            mechanics = "Você profere uma palavra divina e libera luz ardente. Cada criatura à sua escolha que você possa ver a até 1,5 m faz um teste de resistência de Constituição; em falha, sofre 1d6 de dano radiante. O dano aumenta nos níveis de personagem 5, 11 e 17."
        )
        "supp-xge-guardianofnature" -> result.copy(
            areaOfEffect = "Transformação do conjurador",
            damageOrHealing = "Forma da Fera Primitiva: +1d6 de energia em ataques corpo a corpo com arma; Grande Árvore: 10 PV temporários",
            mechanics = "Escolha uma forma até a magia terminar. Fera Primitiva: seu deslocamento de caminhada aumenta em 3 m, você recebe Visão no Escuro de 36 m, tem Vantagem em jogadas de ataque baseadas em Força e seus ataques corpo a corpo com arma causam 1d6 adicional de dano de energia. Grande Árvore: recebe 10 PV temporários, tem Vantagem em testes de resistência de Constituição e em jogadas de ataque baseadas em Destreza e Sabedoria; enquanto estiver no chão, o terreno a até 4,5 m de você é difícil para seus inimigos."
        )
        "supp-xge-negativeenergyflood" -> result.copy(
            damageOrHealing = "5d12 necrótico; criatura morta pela magia ergue-se como zumbi; morto-vivo recebe metade da rolagem como PV temporários",
            mechanics = "Escolha uma criatura visível. Se não for morto-vivo, ela faz um teste de Constituição: sofre 5d12 de dano necrótico em falha ou metade em sucesso. Se morrer por esse dano, ergue-se como zumbi no início do seu próximo turno e persegue a criatura visível mais próxima. Se o alvo for morto-vivo, não faz teste; role 5d12 e ele recebe metade do total como PV temporários."
        )
        "supp-xge-psychicscream" -> result.copy(
            areaOfEffect = "Até 10 criaturas escolhidas a até 27 m",
            damageOrHealing = "14d6 psíquico; metade em sucesso",
            mechanics = "Você libera uma explosão mental contra até dez criaturas que possa ver no alcance. Criaturas com Inteligência 2 ou menor não são afetadas. Cada alvo faz um teste de resistência de Inteligência; em falha, sofre 14d6 de dano psíquico e fica Atordoado; em sucesso, sofre metade do dano e não fica Atordoado. Se o dano matar uma criatura, sua cabeça explode, caso tenha uma. Uma criatura Atordoada repete o teste de Inteligência no fim de cada turno, encerrando a condição em sucesso."
        )
        "supp-xge-shadowofmoil" -> result.copy(
            areaOfEffect = "Emanação de 3 m ao redor do conjurador",
            damageOrHealing = "2d8 necrótico contra criatura que acertar você com ataque a até 3 m",
            mechanics = "Sombras semelhantes a chamas envolvem seu corpo e deixam você Pesadamente Obscurecido para outras criaturas. As sombras transformam Penumbra a até 3 m em Escuridão e Luz Plena na mesma área em Penumbra. Você recebe Resistência a dano radiante. Sempre que uma criatura a até 3 m acertar você com um ataque, as sombras a atingem e causam 2d8 de dano necrótico."
        )
        "supp-xge-sickeningradiance" -> result.copy(
            areaOfEffect = "Esfera de 9 m de raio centrada em um ponto no alcance",
            damageOrHealing = "4d10 radiante e 1 nível de Exaustão em falha",
            mechanics = "Uma luz verde e tênue preenche uma esfera de 9 m de raio e contorna esquinas. Quando uma criatura entra na área pela primeira vez em um turno ou começa seu turno nela, faz um teste de resistência de Constituição. Em falha, sofre 4d10 de dano radiante, recebe 1 nível de Exaustão e emite luz esverdeada tênue em um raio de 1,5 m. Essa luz impede que a criatura se beneficie da condição Invisível. A luz emitida e os níveis de Exaustão causados por esta magia desaparecem quando a magia termina."
        )
        "supp-xge-skillempowerment" -> result.copy(
            mechanics = "Toque uma criatura voluntária e escolha uma perícia na qual ela seja proficiente. Enquanto a magia durar, o bônus de proficiência da criatura é dobrado em testes de atributo que usem essa perícia. A perícia escolhida não pode já estar recebendo um efeito que dobre o bônus de proficiência, como Especialização."
        )
        "supp-xge-snare" -> result.copy(
            areaOfEffect = "Círculo de 1,5 m de raio no chão ou piso",
            mechanics = "Durante a conjuração, você usa uma corda de 7,5 m para criar um círculo de 1,5 m de raio no chão ou piso. Ao terminar, a corda desaparece e o círculo se torna uma armadilha mágica quase invisível; encontrá-la exige um teste de Inteligência (Investigação) contra sua CD de magia. Quando uma criatura Pequena, Média ou Grande pisa na área, faz um teste de Destreza. Em falha, é suspensa magicamente de cabeça para baixo, a 0,9 m do chão, e fica Contida até o efeito terminar. No fim de cada turno, a criatura pode repetir o teste de Destreza, encerrando o efeito em sucesso. Outra criatura ao alcance pode usar uma ação para fazer um teste de Inteligência (Arcanismo) contra sua CD; em sucesso, encerra a condição Contido. Após ser ativada, a magia termina quando não houver criatura Contida pela armadilha."
        )
        "supp-xge-steelwindstrike" -> result.copy(
            areaOfEffect = "Até cinco criaturas visíveis a até 9 m",
            damageOrHealing = "6d10 de energia por acerto",
            mechanics = "Você faz um floreio com a arma usada como componente e desaparece para atacar como o vento. Escolha até cinco criaturas visíveis no alcance e faça uma jogada de ataque mágico corpo a corpo contra cada alvo. Cada alvo atingido sofre 6d10 de dano de energia. Depois dos ataques, você pode se teleportar para um espaço desocupado que possa ver a até 1,5 m de uma das criaturas escolhidas, tenha ela sido atingida ou não."
        )
        "supp-xge-synapticstatic" -> result.copy(
            areaOfEffect = "Esfera de 6 m de raio centrada em um ponto no alcance",
            damageOrHealing = "8d6 psíquico; metade em sucesso",
            mechanics = "Uma explosão de energia psíquica atinge cada criatura em uma esfera de 6 m de raio. Criaturas com Inteligência 2 ou menor não são afetadas. Cada alvo faz um teste de resistência de Inteligência; sofre 8d6 de dano psíquico em falha ou metade em sucesso. Quem falhar também fica com pensamentos confusos por 1 minuto: role 1d6 e subtraia o resultado de suas jogadas de ataque, testes de atributo e testes de Constituição para manter Concentração. No fim de cada turno, o alvo pode repetir o teste de Inteligência, encerrando o efeito em sucesso."
        )
        "supp-xge-zephyrstrike" -> result.copy(
            damageOrHealing = "+1d8 de energia no próximo acerto com arma",
            mechanics = "Até a magia terminar, seu movimento não provoca ataques de oportunidade. Uma vez antes de a magia acabar, você pode ter Vantagem em uma jogada de ataque com arma feita no seu turno. Se acertar, o ataque causa 1d8 adicional de dano de energia. Acerte ou erre, seu deslocamento de caminhada aumenta em 9 m até o fim desse turno."
        )
        "supp-xge-illusorydragon" -> result.copy(
            areaOfEffect = "Cone de 18 m projetado pelo dragão ilusório",
            damageOrHealing = "7d6 de ácido, frio, fogo, elétrico, necrótico ou veneno; metade em sucesso",
            mechanics = "Você cria um dragão sombrio Enorme em um espaço desocupado visível. Inimigos que o vejam quando ele aparece fazem um teste de Sabedoria ou ficam Amedrontados por 1 minuto; ao terminar o turno sem linha de visão do dragão, podem repetir o teste. Como ação bônus, mova o dragão até 18 m; durante o movimento, ele pode exalar energia em um cone de 18 m. Escolha o tipo de dano ao conjurar; cada criatura no cone faz teste de Inteligência, sofrendo 7d6 do tipo escolhido em falha ou metade em sucesso. O dragão ocupa espaço como uma criatura, mas ataques erram automaticamente; ele passa em todos os testes de resistência e é imune a dano e condições. Uma criatura pode usar uma ação para examinar a ilusão e fazer Inteligência (Investigação) contra sua CD; quem a identificar enxerga através dela e tem Vantagem contra o sopro."
        )
        "supp-xge-masspolymorph" -> result.copy(
            areaOfEffect = "Até 10 criaturas visíveis a até 36 m",
            mechanics = "Escolha até dez criaturas que possa ver no alcance. Um alvo involuntário faz teste de Sabedoria; metamorfos involuntários passam automaticamente. Cada alvo assume a forma de uma Besta que você já tenha visto, com ND igual ou inferior ao do alvo (ou metade do nível do alvo se não possuir ND). As estatísticas da criatura, inclusive atributos mentais, são substituídas pelas da forma escolhida, mas ela mantém seus PV, tendência e personalidade. Cada alvo recebe PV temporários iguais aos PV da nova forma; esses PV temporários não podem ser substituídos por outra fonte. O alvo retorna à forma normal quando perde todos esses PV temporários, morre ou a magia termina. Na nova forma, não pode falar, conjurar magias nem executar ações que exijam mãos ou fala; o equipamento funde-se à forma e não pode ser usado nem ativado."
        )
        "supp-xge-melfsminutemeteors" -> result.copy(
            source = "Elemental Evil Player's Companion (EEPC)",
            areaOfEffect = "Explosão de raio de 1,5 m em cada ponto escolhido",
            damageOrHealing = "2d6 de fogo por meteoro; seis meteoros iniciais",
            mechanics = "Seis pequenos meteoros orbitam você enquanto mantiver a Concentração. Ao conjurar e, depois, como ação bônus em cada turno, você pode gastar um ou dois meteoros e enviá-los a um ou dois pontos visíveis a até 36 m. Quando um meteoro chega ao destino ou atinge uma superfície sólida, explode. Cada criatura a até 1,5 m do ponto da explosão faz teste de Destreza, sofrendo 2d6 de dano de fogo em falha ou metade em sucesso. Cada meteoro é resolvido separadamente; meteoros usados são consumidos."
        )
        "supp-xge-primalsavagery" -> result.copy(
            damageOrHealing = "1d10 de ácido; 2d10 no nível 5, 3d10 no nível 11 e 4d10 no nível 17",
            attack = "Ataque mágico corpo a corpo",
            mechanics = "Seus dentes ou unhas se tornam temporariamente uma arma corrosiva. Faça um ataque mágico corpo a corpo contra uma criatura a até 1,5 m. Em um acerto, o alvo sofre 1d10 de dano ácido; depois do ataque, seus dentes ou unhas voltam ao normal. O dano aumenta para 2d10 no nível de personagem 5, 3d10 no nível 11 e 4d10 no nível 17."
        )
        "supp-xge-soulcage" -> result.copy(
            components = "V, S, M (gaiola minúscula de prata no valor de 100 PO)",
            damageOrHealing = "Roubar Vida: recupera 2d8 PV",
            mechanics = "Use sua reação quando um humanoide que você possa ver a até 18 m morrer. A alma é aprisionada na gaiola de prata por até 8 horas; enquanto estiver presa, o humanoide não pode ser revivido. Você pode explorar a alma até seis vezes; após o sexto uso, ela é libertada e a magia termina. Roubar Vida: como ação bônus, recupere 2d8 PV. Consultar Alma: sem ação, faça uma pergunta e receba resposta telepática breve e verdadeira, limitada ao que a alma sabia em vida. Tomar Experiência: como ação bônus, obtenha Vantagem no próximo ataque, teste de atributo ou teste de resistência antes do início do seu próximo turno. Olhos dos Mortos: como ação, nomeie um local que o humanoide tenha visto em vida; se estiver no mesmo plano, cria-se um sensor invisível pelo qual você recebe visão e audição enquanto mantiver Concentração, até 10 minutos. Criaturas com visão verdadeira ou capacidade semelhante podem ver no sensor uma imagem translúcida do humanoide."
        )
        "supp-xge-skywrite" -> result.copy(
            source = "Elemental Evil Player's Companion (EEPC); também reimpresso em Xanathar's Guide to Everything (XGE)",
            mechanics = "Pode ser conjurada como ritual. Você faz até dez palavras aparecerem em uma parte do céu que possa ver. As palavras parecem formadas por nuvens e permanecem no lugar enquanto durar a Concentração, por até 1 hora. Quando a magia termina, as palavras se dissipam; vento forte também pode dispersar as nuvens e encerrar o efeito antes."
        )
        "supp-xge-tenserstransformation" -> result.copy(
            damageOrHealing = "50 PV temporários; +2d12 de energia em cada acerto com arma",
            mechanics = "Você recebe 50 PV temporários, Vantagem em jogadas de ataque com armas simples e marciais, e cada acerto com arma causa 2d12 de dano de energia adicional. Ganha proficiência em todas as armaduras, escudos e armas simples e marciais, além de testes de resistência de Força e Constituição. Ao realizar a ação Atacar, pode atacar duas vezes; ignore este benefício se já possuir uma característica como Ataque Extra. Você não pode conjurar magias enquanto a transformação durar. Quando a magia termina, faça um teste de Constituição CD 15 ou receba um nível de Exaustão; PV temporários restantes desaparecem."
        )
        "supp-xge-transmuterock" -> result.copy(
            source = "Elemental Evil Player's Companion (EEPC)",
            areaOfEffect = "Cubo de até 12 m de lado de pedra ou lama",
            damageOrHealing = "Queda de lama do teto: 4d8 contundente; metade em sucesso",
            mechanics = "Escolha um cubo de até 12 m de lado que contenha pedra ou lama não mágicas e escolha um modo. Pedra em Lama: a pedra vira lama espessa; o terreno custa 4 vezes o movimento. Criaturas no chão ao conjurar, que entrem pela primeira vez no turno ou terminem o turno na área fazem teste de Força; em falha, afundam e ficam Contidas, podendo usar uma ação para se libertar. Se a lama vier de um teto, criaturas abaixo fazem teste de Destreza, sofrendo 4d8 de dano contundente em falha ou metade em sucesso. Lama em Pedra: lama ou areia movediça não mágicas de até 3 m de profundidade viram pedra macia. Criaturas na área fazem teste de Destreza; em sucesso, são levadas à superfície para um espaço desocupado; em falha, ficam Contidas. Para libertar a criatura, ela ou outra criatura ao alcance usa uma ação e passa em teste de Força CD 20 ou causa 25 pontos de dano à pedra; a pedra tem CA 15 e é imune a dano venenoso e psíquico."
        )
        "supp-xge-wallofsand" -> result.copy(
            source = "Elemental Evil Player's Companion (EEPC)",
            areaOfEffect = "Muralha de até 9 m de comprimento, 3 m de altura e 3 m de espessura",
            mechanics = "Você ergue no chão uma muralha de areia giratória em um ponto visível no alcance. Ela bloqueia a linha de visão, mas não impede a passagem. Uma criatura fica Cega enquanto estiver no espaço da muralha e gasta 3 m de deslocamento para cada 1 m que percorrer dentro dela. A muralha desaparece quando a magia termina."
        )
        "supp-xge-wallofwater" -> result.copy(
            source = "Elemental Evil Player's Companion (EEPC)",
            areaOfEffect = "Muralha de até 9 m de comprimento, 3 m de altura e 0,3 m de espessura; ou anel de 6 m de diâmetro, 6 m de altura e 0,3 m de espessura",
            mechanics = "Você ergue uma muralha de água no chão em um ponto visível no alcance; o espaço dela é terreno difícil. Ataques com armas à distância que atravessem a muralha são feitos com Desvantagem. Dano de fogo é reduzido à metade se o efeito atravessar a muralha para alcançar o alvo. Magias que causem dano de frio e atravessem a parede congelam a seção atravessada, em blocos de pelo menos 1,5 m quadrado. Cada seção congelada tem CA 5 e 15 PV; ao chegar a 0 PV, é destruída, e a água não preenche o espaço vazio."
        )
        "supp-xge-wrathofnature" -> result.copy(
            areaOfEffect = "Cubo de 18 m de lado centrado em um ponto visível",
            damageOrHealing = "Árvores: 4d6 cortante; rochas arremessadas: 3d8 contundente",
            mechanics = "Espíritos da natureza animam árvores, rochas e gramíneas no cubo. Grama e vegetação tornam o solo terreno difícil para inimigos. No início de cada um dos seus turnos, seus inimigos a até 3 m de qualquer árvore na área fazem teste de Destreza ou sofrem 4d6 de dano cortante. No fim de cada um dos seus turnos, escolha uma criatura no chão dentro da área: ela faz teste de Força ou fica Contida até a magia terminar; pode usar uma ação para tentar escapar com Força (Atletismo) contra sua CD de magia. Como ação bônus no seu turno, arremesse uma pedra solta em uma criatura visível na área; faça um ataque mágico à distância. Em acerto, causa 3d8 de dano contundente não mágico e o alvo faz teste de Força ou fica Caído."
        )
        "supp-xge-aganazzarsscorcher" -> result.copy(
            source = "Elemental Evil Player's Companion (EEPC)",
            areaOfEffect = "Linha de 9 m de comprimento por 1,5 m de largura",
            damageOrHealing = "3d8 de fogo; metade em sucesso",
            mechanics = "Uma linha de chamas rugidoras parte de você em uma direção escolhida. Cada criatura na linha faz um teste de resistência de Destreza; sofre 3d8 de dano de fogo em falha ou metade em sucesso."
        )
        "supp-xge-bonesoftheearth" -> result.copy(
            source = "Elemental Evil Player's Companion (EEPC)",
            areaOfEffect = "Até seis pilares cilíndricos de pedra, diâmetro de 1,5 m e altura de até 9 m",
            damageOrHealing = "6d6 contundente se um pilar for impedido de alcançar a altura total",
            mechanics = "Você faz até seis pilares de pedra irromperem de pontos no chão que possa ver. Cada pilar ocupa um cilindro de 1,5 m de diâmetro e pode alcançar 9 m de altura; o chão deve ter espaço para o diâmetro. Você pode escolher o solo sob uma criatura Média ou menor. Cada pilar tem CA 5 e 30 PV; ao ser destruído, desmorona em escombros que criam terreno difícil em um raio de 3 m. Uma criatura sob o pilar faz teste de Destreza ou é erguida por ele; pode escolher falhar. Se teto ou obstáculo impedir o pilar de atingir altura total, a criatura sobre ele sofre 6d6 de dano contundente e fica Contida entre o pilar e o obstáculo. Ela pode usar uma ação para fazer um teste de Força ou Destreza contra sua CD de magia; em sucesso, deixa de ficar Contida e deve sair do pilar ou cair."
        )
        "supp-xge-catapult" -> result.copy(
            source = "Elemental Evil Player's Companion (EEPC)",
            damageOrHealing = "3d8 de dano contundente ao objeto e à criatura ou superfície atingida",
            mechanics = "Escolha um objeto de aproximadamente 0,45 a 2,27 kg que esteja dentro do alcance e não esteja sendo vestido ou carregado. O objeto voa em linha reta até 27 m na direção escolhida, parando antes se atingir uma superfície sólida. Se a trajetória atingir uma criatura, ela faz um teste de resistência de Destreza; em falha, o objeto a atinge e para. Quando o objeto atinge algo, tanto ele quanto aquilo que atingiu sofrem 3d8 de dano contundente."
        )
        "supp-xge-catnap" -> result.copy(
            areaOfEffect = "Até três criaturas voluntárias visíveis a até 9 m",
            mechanics = "Até três criaturas voluntárias que você possa ver no alcance ficam Inconscientes por 10 minutos. O efeito termina antes para um alvo que sofra dano ou seja acordado por outra criatura que use uma ação para sacudi-lo ou dar-lhe um tapa. Se permanecer Inconsciente durante toda a duração, o alvo recebe o benefício de um Descanso Curto e não pode ser afetado novamente por esta magia até concluir um Descanso Longo."
        )
        "supp-xge-causefear" -> result.copy(
            mechanics = "Escolha uma criatura que possa ver no alcance. Construtos e mortos-vivos são imunes. O alvo faz um teste de resistência de Sabedoria; em falha, fica Amedrontado por você enquanto mantiver a Concentração. No fim de cada um dos turnos do alvo, ele pode repetir o teste, encerrando o efeito em sucesso."
        )
        "supp-xge-chaosbolt" -> result.copy(
            damageOrHealing = "2d8 + 1d6; o tipo de dano é determinado pelo resultado de um dos d8",
            attack = "Ataque mágico à distância",
            mechanics = "Faça um ataque mágico à distância contra uma criatura no alcance. Em acerto, o alvo sofre 2d8 + 1d6 de dano. Escolha um dos d8; o número determina o tipo de dano: 1 ácido, 2 frio, 3 fogo, 4 energia, 5 elétrico, 6 veneno, 7 psíquico ou 8 trovejante. Se os dois d8 mostrarem o mesmo número, a energia salta para outra criatura à sua escolha a até 9 m do alvo anterior. Faça uma nova jogada de ataque contra esse alvo e uma nova rolagem de dano; a energia pode saltar novamente se os d8 coincidirem. Uma mesma criatura só pode ser atingida uma vez por esta conjuração."
        )
        "supp-xge-charmmonster" -> result.copy(
            mechanics = "Escolha uma criatura que possa ver no alcance. Ela faz um teste de resistência de Sabedoria com Vantagem se você ou seus companheiros estiverem lutando contra ela. Em falha, fica Enfeitiçada por você até a magia terminar ou até você ou seus aliados causarem dano a ela. Enquanto estiver Enfeitiçada, considera você amigável. Quando o efeito termina, a criatura sabe que foi Enfeitiçada por você."
        )
        "supp-xge-crownofstars" -> result.copy(
            areaOfEffect = "Sete orbes luminosos que orbitam sua cabeça; ataque a até 36 m",
            damageOrHealing = "4d12 radiante por orbe que acerta",
            attack = "Ataque mágico à distância como ação bônus",
            mechanics = "Sete orbes semelhantes a estrelas aparecem e orbitam sua cabeça. Como ação bônus, você pode enviar um deles contra uma criatura ou objeto a até 36 m; faça um ataque mágico à distância e, em acerto, cause 4d12 de dano radiante. O orbe é consumido mesmo se errar. Com quatro ou mais orbes restantes, eles emitem Luz Plena em 9 m e Penumbra por mais 9 m; com um a três restantes, emitem Penumbra em 9 m. A magia termina antes se você gastar o último orbe."
        )
        "supp-xge-dansemacabre" -> result.copy(
            areaOfEffect = "Até cinco cadáveres Pequenos ou Médios de humanoides visíveis a até 18 m",
            mechanics = "Fios de energia sombria atravessam até cinco cadáveres Pequenos ou Médios que você possa ver no alcance. Cada corpo se ergue como um morto-vivo; escolha para cada um as estatísticas de um Zumbi ou Esqueleto. Cada morto-vivo recebe bônus nas jogadas de ataque e dano iguais ao seu modificador de habilidade de conjuração. Como ação bônus, você pode comandar mentalmente todos os mortos-vivos criados pela magia com a mesma ordem; para receber a ordem, cada um deve estar a até 18 m de você. Você determina a ação e o movimento no próximo turno, ou fornece uma ordem geral. Sem ordens, eles apenas se defendem de criaturas hostis. Uma ordem continua até a tarefa ser concluída. Quando a magia termina, os corpos tornam-se inanimados novamente."
        )
        "supp-xge-dustdevil" -> result.copy(
            source = "Elemental Evil Player's Companion (EEPC)",
            areaOfEffect = "Cubo de 1,5 m de ar desocupado; nuvem de detritos em raio de 3 m",
            damageOrHealing = "1d8 contundente; metade em sucesso",
            mechanics = "Escolha um cubo de ar desocupado de 1,5 m visível no alcance. Um redemoinho elemental de poeira aparece nele. Criaturas que terminem o turno a até 1,5 m dele fazem teste de Força; sofrem 1d8 de dano contundente e são empurradas 3 m em falha, ou sofrem metade do dano e não são empurradas em sucesso. Como ação bônus, você pode mover o redemoinho até 9 m em qualquer direção. Se ele passar por areia, poeira, terra solta ou cascalho pequeno, levanta uma nuvem de detritos em raio de 3 m que Pesadamente Obscurece a área até o início do seu próximo turno."
        )
        "supp-xge-earthtremor" -> result.copy(
            source = "Elemental Evil Player's Companion (EEPC); reimpresso em Xanathar's Guide to Everything (XGE)",
            areaOfEffect = "Esfera de 3 m de raio centrada em você",
            damageOrHealing = "1d6 contundente; metade em sucesso",
            mechanics = "Você provoca um tremor no chão em uma esfera de 3 m de raio centrada em você. Cada criatura, exceto você, que esteja no chão na área faz um teste de resistência de Destreza; em falha, sofre 1d6 de dano contundente e fica Caída. Se o solo da área for terra ou pedra solta, torna-se terreno difícil até ser limpo. Cada porção de 1,5 m de diâmetro exige pelo menos 1 minuto de trabalho manual para ser liberada."
        )
        "supp-xge-elementalbane" -> result.copy(
            source = "Elemental Evil Player's Companion (EEPC); reimpresso em Xanathar's Guide to Everything (XGE)",
            mechanics = "Escolha uma criatura visível no alcance e um tipo de dano: ácido, frio, fogo, elétrico ou trovejante. O alvo faz um teste de resistência de Constituição; em falha, fica afetado enquanto você mantiver a Concentração. A primeira vez em cada turno em que sofrer dano do tipo escolhido, recebe 2d6 de dano adicional desse tipo. Além disso, perde qualquer Resistência a esse tipo de dano enquanto a magia durar."
        )
        "supp-xge-enervation" -> result.copy(
            damageOrHealing = "2d8 necrótico em sucesso; 4d8 em falha e em cada drenagem posterior",
            mechanics = "Um tentáculo de trevas alcança uma criatura visível no alcance. O alvo faz um teste de resistência de Destreza. Em sucesso, sofre 2d8 de dano necrótico e a magia termina. Em falha, sofre 4d8 de dano necrótico e, até a magia terminar, você pode usar sua ação em cada um dos seus turnos para causar automaticamente mais 4d8 de dano necrótico ao alvo. Sempre que esta magia causar dano, você recupera pontos de vida iguais à metade do dano necrótico causado. A magia também termina se você usar sua ação para fazer qualquer outra coisa, se o alvo sair do alcance ou se obtiver Cobertura Total em relação a você."
        )
        "supp-xge-eruptingearth" -> result.copy(
            source = "Elemental Evil Player's Companion (EEPC); reimpresso em Xanathar's Guide to Everything (XGE)",
            areaOfEffect = "Cubo de 6 m de lado centrado em um ponto no chão",
            damageOrHealing = "3d12 contundente; metade em sucesso",
            mechanics = "Escolha um ponto visível no chão dentro do alcance. Terra e pedra revolvidas explodem em um cubo de 6 m centrado no ponto. Cada criatura na área faz um teste de resistência de Destreza; sofre 3d12 de dano contundente em falha ou metade em sucesso. O solo da área torna-se terreno difícil até ser limpo. Cada quadrado de 1,5 m exige pelo menos 1 minuto de trabalho manual para ser liberado."
        )
        "supp-xge-flamearrows" -> result.copy(
            source = "Elemental Evil Player's Companion (EEPC); reimpresso em Xanathar's Guide to Everything (XGE)",
            damageOrHealing = "1d6 de fogo adicional por munição atingida",
            mechanics = "Você toca uma aljava contendo flechas ou virotes. Enquanto mantiver a Concentração, até 12 munições retiradas dessa aljava ficam envolvidas em magia. Quando uma criatura é atingida por um ataque com arma à distância usando uma dessas munições, sofre 1d6 de dano de fogo adicional; a magia naquela munição termina quando o ataque acerta ou erra. A magia termina quando 12 munições forem retiradas da aljava ou quando sua duração acabar."
        )
        "supp-xge-iceknife" -> result.copy(
            source = "Elemental Evil Player's Companion (EEPC); reimpresso em Xanathar's Guide to Everything (XGE)",
            areaOfEffect = "Explosão de raio de 1,5 m centrada no alvo",
            damageOrHealing = "1d10 perfurante no acerto; 2d6 frio na explosão; metade em sucesso",
            attack = "Ataque mágico à distância",
            mechanics = "Crie um fragmento de gelo e arremesse-o contra uma criatura no alcance. Faça um ataque mágico à distância; em acerto, o alvo sofre 1d10 de dano perfurante. Acerte ou erre, o fragmento explode. O alvo e cada criatura a até 1,5 m dele fazem um teste de resistência de Destreza; sofrem 2d6 de dano de frio em falha ou metade em sucesso."
        )
        "supp-xge-infernalcalling" -> result.copy(
            components = "V, S, M (rubi no valor mínimo de 999 PO)",
            mechanics = "Você invoca um diabo de ND 6 ou inferior para um espaço desocupado que possa ver no alcance. O diabo desaparece se chegar a 0 PV ou quando a magia terminar. Ele é hostil ou desconfiado, age em iniciativa própria sob controle do Mestre e pode atacar ou tentar barganhar. Em cada turno, você pode tentar dar uma ordem verbal sem gastar ação. Se a ordem for compatível com a natureza do diabo, ele a obedece; caso contrário, faça um teste de Carisma (Enganação, Intimidação ou Persuasão) oposto a Sabedoria (Intuição) do diabo, com Vantagem se usar seu verdadeiro nome. Em falha, ele fica imune às suas ordens verbais, embora ainda possa executá-las por vontade própria. Se a Concentração terminar antes da duração máxima e o diabo estiver imune, ele permanece por 3d6 minutos e então desaparece. Um talismã individual de diabo pode permitir convocar esse diabo específico, respeitado o limite de ND."
        )
        "supp-xge-invulnerability" -> result.copy(
            components = "V, S, M (pequeno fragmento de adamantina no valor mínimo de 500 PO, consumido pela magia)",
            mechanics = "Enquanto mantiver a Concentração, você fica Imune a todo dano. A Imunidade termina imediatamente quando a magia acaba, seja ao atingir o limite de duração, perder a Concentração ou encerrá-la voluntariamente."
        )
        "supp-xge-mindspike" -> result.copy(
            damageOrHealing = "3d8 psíquico; metade em sucesso",
            mechanics = "Escolha uma criatura visível no alcance. O alvo faz um teste de resistência de Sabedoria; sofre 3d8 de dano psíquico em falha ou metade em sucesso. Em falha, você também sabe sempre a localização do alvo até a magia terminar, desde que ambos estejam no mesmo plano de existência. Enquanto souber sua localização, o alvo não pode se esconder de você e não recebe benefícios da condição Invisível contra você."
        )
        "supp-xge-scatter" -> result.copy(
            areaOfEffect = "Até cinco criaturas visíveis a até 9 m; destinos visíveis a até 36 m",
            mechanics = "Escolha até cinco criaturas que possa ver no alcance. Uma criatura involuntária faz um teste de resistência de Sabedoria; em sucesso, não é teleportada. Cada alvo afetado é transportado para um espaço desocupado que você possa ver a até 36 m de você. O espaço de destino deve estar sobre uma superfície ou piso capaz de sustentá-lo; se não houver um local desocupado adequado que você possa ver, a criatura não é transportada."
        )
        "supp-xge-mightyfortress" -> result.copy(
            components = "V, S, M (diamante no valor mínimo de 500 PO, consumido pela magia)",
            areaOfEffect = "Fortaleza de pedra em quadrado de 36,6 m de lado",
            mechanics = "Uma fortaleza de pedra emerge de um quadrado de terreno desocupado de 36,6 m de lado que você possa ver no alcance; não pode haver edifícios ou estruturas na área. Criaturas na área são erguidas sem sofrer dano enquanto a fortaleza sobe. A construção tem quatro torres de 6 m por 6 m e 9 m de altura, ligadas por muralhas de pedra de 24 m de comprimento, 0,3 m de espessura e 6 m de altura; você pode incluir até quatro portas de pedra. No interior há uma torre de menagem de 15 m por 15 m, com três andares e tetos de 3 m; você define a divisão dos cômodos, portas, decoração e mobília. O local contém alimentos para um banquete diário de nove pratos para até cem pessoas. Um séquito de cem servos invisíveis obedece às criaturas que você designar durante a conjuração. Mobília, alimentos e objetos criados pela magia viram poeira se forem retirados da fortaleza. Cada seção de pedra de 3 m por 3 m tem CA 15 e 30 PV por 2,5 cm de espessura, e é imune a dano venenoso e psíquico. A fortaleza dura sete dias ou até você conjurar esta magia em outro lugar; então afunda sem ferir quem estiver dentro. Conjurá-la no mesmo local a cada sete dias durante um ano torna-a permanente."
        )
        "supp-xge-powerwordpain" -> result.copy(
            mechanics = "Escolha uma criatura visível no alcance. Se ela tiver 100 PV ou menos, sofre dor debilitante; caso tenha mais de 100 PV ou seja imune à condição Enfeitiçado, a magia não produz efeito. Enquanto estiver sob a dor, seu deslocamento não pode exceder 3 m, ela tem Desvantagem em jogadas de ataque, testes de atributo e testes de resistência, exceto testes de Constituição. Sempre que tentar conjurar uma magia, deve primeiro passar em um teste de resistência de Constituição contra sua CD de magia; em falha, a conjuração falha e o espaço é desperdiçado. No fim de cada turno, o alvo pode repetir o teste de Constituição, encerrando a dor em sucesso."
        )
        "supp-xge-shadowblade" -> result.copy(
            damageOrHealing = "2d8 psíquico; aumenta conforme o espaço de magia usado",
            attack = "Ataque corpo a corpo com arma mágica; propriedades acuidade, leve e arremesso (6/18 m)",
            mechanics = "Você cria uma espada de sombras em uma das mãos. Ela é uma arma corpo a corpo simples com a qual você tem proficiência e causa 2d8 de dano psíquico em um acerto; possui Acuidade, Leve e Arremesso (6/18 m). Ao atacar com ela uma criatura que esteja em Penumbra ou Escuridão, você tem Vantagem na jogada de ataque. Se largar ou arremessar a espada, ela se dissipa no fim do turno; enquanto a magia durar, você pode usar uma ação bônus para fazê-la reaparecer em sua mão."
        )
        "supp-xge-snillocssnowballswarm" -> result.copy(
            source = "Elemental Evil Player's Companion (EEPC); reimpresso em Xanathar's Guide to Everything (XGE)",
            components = "V, S, M (pedaço de gelo ou pequena lasca de pedra branca)",
            areaOfEffect = "Esfera de 1,5 m de raio centrada em um ponto no alcance",
            damageOrHealing = "3d6 de frio; metade em sucesso",
            mechanics = "Uma saraivada de bolas de neve mágicas explode em um ponto que você escolha no alcance. Cada criatura em uma esfera de 1,5 m de raio centrada nesse ponto faz um teste de resistência de Destreza; sofre 3d6 de dano de frio em falha ou metade em sucesso."
        )
        "supp-xge-stormsphere" -> result.copy(
            source = "Elemental Evil Player's Companion (EEPC); reimpresso em Xanathar's Guide to Everything (XGE)",
            areaOfEffect = "Esfera de 6 m de raio centrada em um ponto no alcance",
            damageOrHealing = "2d6 contundente ao surgir ou ao terminar o turno na esfera; 4d6 elétrico no acerto do relâmpago",
            attack = "Ataque mágico à distância como ação bônus; Vantagem se o alvo estiver na esfera",
            mechanics = "Uma esfera de ventos violentos de 6 m de raio surge em um ponto que você escolha. A área é terreno difícil. Cada criatura que esteja nela quando aparece ou termine o turno nela faz um teste de resistência de Força; em falha, sofre 2d6 de dano contundente. Como ação bônus em cada turno, você pode fazer um raio partir do centro da esfera e atingir uma criatura à sua escolha a até 18 m do centro. Faça um ataque mágico à distância; você tem Vantagem se o alvo estiver dentro da esfera. Em acerto, causa 4d6 de dano elétrico. Criaturas a até 9 m da esfera têm Desvantagem em testes de Sabedoria (Percepção) feitos para ouvir."
        )
        "supp-xge-summongreaterdemon" -> result.copy(
            components = "V, S, M (frasco de sangue de um humanoide morto nas últimas 24 horas)",
            mechanics = "Você invoca um demônio da espécie escolhida, com ND 5 ou inferior, para um espaço desocupado visível no alcance. Ele tem iniciativa e turnos próprios. Quando o invoca e em cada um dos seus turnos, você pode dar-lhe uma ordem verbal sem gastar ação. Sem ordem, ele ataca uma criatura ao alcance que o tenha atacado. No fim de cada turno do demônio, ele faz um teste de resistência de Carisma; tem Desvantagem se você disser seu verdadeiro nome. Em falha, continua obedecendo; em sucesso, você perde o controle pelo restante da magia e ele passa a perseguir e atacar o não demônio mais próximo. Como parte da conjuração, você pode usar o sangue para desenhar um círculo que englobe seu espaço; enquanto a magia durar, o demônio não pode atravessá-lo, danificá-lo nem escolher criaturas dentro dele como alvos. Usar o sangue para desenhar o círculo o consome quando a magia termina."
        )
        "supp-xge-summonlesserdemons" -> result.copy(
            components = "V, S, M (frasco de sangue de um humanoide morto nas últimas 24 horas)",
            areaOfEffect = "Espaços desocupados visíveis a até 18 m",
            mechanics = "Role 1d6 para determinar os demônios invocados: 1–2: dois demônios de ND 1 ou inferior; 3–4: quatro de ND 1/2 ou inferior; 5–6: oito de ND 1/4 ou inferior. O Mestre escolhe os tipos, como manes ou dretches, e você escolhe espaços desocupados visíveis no alcance onde aparecem. Os demônios desaparecem quando chegam a 0 PV ou quando a magia termina. Eles são hostis a todas as criaturas, inclusive você; rolam iniciativa em grupo e atacam o não demônio mais próximo. Como parte da conjuração, você pode usar o sangue para desenhar um círculo que englobe seu espaço. Enquanto a magia durar, os demônios não podem atravessar ou danificar o círculo nem escolher como alvo quem estiver dentro dele. Se usar o sangue dessa forma, ele é consumido quando a magia termina."
        )
        "supp-xge-templeofthegods" -> result.copy(
            components = "V, S, M (símbolo sagrado no valor mínimo de 5 PO)",
            areaOfEffect = "Templo em cubo desocupado de até 36,6 m de lado",
            mechanics = "Um templo dedicado à divindade, panteão ou filosofia representada pelo símbolo sagrado surge em terreno visível no alcance, ocupando um cubo desocupado de até 36,6 m de lado. Você define sua aparência, portas, janelas, altar e iluminação; apenas você e as criaturas designadas durante a conjuração podem abrir ou fechar a porta. O interior tem temperatura amena e cheiro de incenso. Escolha um ou mais tipos que o templo se opõe: Celestiais, Elementais, Feéricos, Ínferos ou Mortos-vivos. Uma criatura desses tipos que tente entrar faz um teste de resistência de Carisma; em falha, não pode entrar por 24 horas. Mesmo se entrar, subtrai 1d4 de suas jogadas de ataque, testes de atributo e testes de resistência dentro do templo. Sensores de Adivinhação não podem surgir no interior, e criaturas dentro dele não podem ser alvos de magias de Adivinhação. Quando uma criatura dentro do templo recuperar PV por uma magia de 1º círculo ou superior, recupera PV adicionais iguais ao seu modificador de Sabedoria (mínimo 1). O templo é feito de força mágica opaca que se estende ao Plano Etéreo; nada atravessa fisicamente o exterior, e viagens etéreas para dentro são bloqueadas. Dissipar Magia e Campo Antimagia não o afetam; Desintegrar destrói o templo instantaneamente. Conjurá-lo no mesmo local diariamente durante um ano torna o efeito permanente."
        )
        "supp-xge-thunderstep" -> result.copy(
            areaOfEffect = "Emanação de 3 m centrada no espaço de partida",
            damageOrHealing = "3d10 trovejante; metade em sucesso",
            mechanics = "Você se teleporta para um espaço desocupado que possa ver dentro do alcance. Imediatamente após desaparecer, um estrondo trovejante ecoa. Cada criatura a até 3 m do espaço que você deixou faz um teste de resistência de Constituição; sofre 3d10 de dano trovejante em falha ou metade em sucesso. O estrondo pode ser ouvido a até 90 m. Você pode levar objetos cujo peso não exceda sua capacidade de carga. Também pode levar uma criatura voluntária do seu tamanho ou menor, carregando equipamento dentro de sua capacidade; ela deve estar a até 1,5 m de você ao conjurar, e deve haver um espaço desocupado a até 1,5 m do destino para ela aparecer, caso contrário fica para trás."
        )
        "supp-xge-tinyservant" -> result.copy(
            mechanics = "Toque um objeto não mágico Minúsculo que não esteja preso a outro objeto ou superfície nem sendo carregado por outra criatura. Ele ganha braços e pernas e se torna um construto sob seu controle até a magia terminar ou chegar a 0 PV. Como ação bônus, você pode comandá-lo mentalmente se estiver a até 36 m; pode comandar qualquer quantidade de servos criados por esta magia com a mesma ordem. Você escolhe a ação e o movimento do próximo turno ou dá uma instrução geral. Sem ordens, o servo apenas se defende de criaturas hostis; uma instrução continua até ser concluída. Quando chega a 0 PV, retorna à forma de objeto, e qualquer dano excedente passa para o objeto original."
        )
        "supp-xge-vitriolicsphere" -> result.copy(
            components = "V, S, M (uma gota de bile de lesma gigante)",
            areaOfEffect = "Esfera de 6 m de raio centrada no ponto escolhido",
            damageOrHealing = "10d4 de dano ácido inicial + 5d4 no final do próximo turno do alvo; em sucesso: metade do dano inicial e nenhum dano posterior",
            savingThrow = "Destreza; falha: dano inicial e dano posterior; sucesso: metade do dano inicial, sem dano posterior",
            mechanics = "Você aponta para um local dentro do alcance; uma esfera luminosa de ácido voa até lá e explode. Cada criatura em uma esfera de 6 m de raio faz um teste de resistência de Destreza. Em falha, sofre 10d4 de dano ácido e sofre mais 5d4 no final do próprio próximo turno. Em sucesso, sofre apenas metade dos 10d4 iniciais e não sofre o dano posterior."
        )
        "supp-xge-walloflight" -> result.copy(
            components = "V, S, M (um espelho de mão)",
            areaOfEffect = "Parede de até 18 m de comprimento, 3 m de altura e 1,5 m de espessura; pode ser orientada livremente ou flutuar",
            damageOrHealing = "4d8 de dano radiante ao surgir, ao terminar o turno na parede ou no acerto do feixe",
            savingThrow = "Constituição; falha ao surgir: dano total e Cego por 1 minuto; sucesso: metade do dano e não fica Cego",
            attack = "Ataque mágico à distância com o feixe; alvo visível a até 18 m da parede",
            mechanics = "Uma parede cintilante de luz brilhante surge na orientação escolhida, podendo ficar suspensa ou apoiada em superfície sólida. Ela bloqueia a linha de visão, mas criaturas e objetos podem atravessá-la; emite Luz Plena em 36 m e Penumbra por mais 36 m. Quando surge, cada criatura em sua área faz um teste de Constituição: em falha, sofre 4d8 de dano radiante e fica Cega por 1 minuto; em sucesso, sofre metade do dano e não fica Cega. Uma criatura Cega pela magia pode repetir o teste ao final de cada turno, encerrando a condição em sucesso. Uma criatura que termine o turno na área da parede sofre 4d8 de dano radiante. Enquanto a magia durar, você pode usar uma ação para disparar um feixe contra uma criatura que possa ver a até 18 m da parede: faça um ataque mágico à distância; em acerto, causa 4d8 de dano radiante. Acerte ou erre, o comprimento da parede diminui em 3 m; quando chegar a 0 m, a magia termina."
        )
        else -> result
    }
    return result
}

private fun ddbDrops2026SpellBatch(edition: String): List<LibrarySpell> {
    if (edition != "5.5e") return emptyList()
    fun s(
        id: String, name: String, level: Int, school: String, time: String, range: String,
        components: String, duration: String, classes: String, description: String, source: String,
        area: String? = null, damage: String? = null, save: String? = null,
        attack: String? = null, mechanics: String? = null, higher: String? = null
    ) = LibrarySpell(
        id = id, name = name, level = level, school = school, castingTime = time,
        range = range, components = components, duration = duration, classes = classes,
        description = description, source = source, areaOfEffect = area,
        damageOrHealing = damage, savingThrow = save, attack = attack,
        mechanics = mechanics, higherLevels = higher
    )
    return listOf(
        s("supp-ddb-astralflood", "Astral Flood", 3, "Evocação", "1 ação", "Pessoal", "V, S, M (água e prata em pó)", "Instantânea",
            "Bardo, Clérigo, Feiticeiro, Bruxo, Mago",
            "Você libera uma torrente de energia astral em um cone de 9 m. Escolha dano de frio ou radiante. Cada criatura na área faz um teste de Destreza; em falha sofre 4d10 do tipo escolhido e o efeito adicional correspondente. Em sucesso sofre metade do dano, sem o efeito adicional.",
            "D&D Beyond Drops (maio de 2026)", "Cone de 9 m", "4d10 de frio ou radiante", "Destreza", null,
            "Frio: o alvo tem desvantagem no próximo teste de d20 antes do fim do próximo turno. Radiante: o alvo fica cego até o fim do próximo turno.",
            "O dano aumenta em 1d10 por espaço acima do 3º."),
        s("supp-ddb-buzzingbee", "Buzzing Bee", 1, "Conjuração", "1 ação", "36 m", "V, S, M (mel)", "Concentração, até 1 minuto",
            "Druida, Patrulheiro, Feiticeiro, Mago",
            "Uma abelha espectral persegue uma criatura que você possa ver no alcance, atrapalhando sua atenção e seus movimentos furtivos.",
            "D&D Beyond Drops (maio de 2026)", null, null, null, null,
            "Enquanto a abelha acompanha o alvo a até 1 m, ele tem desvantagem em testes de Sabedoria (Percepção), Destreza (Furtividade) e testes de Constituição para manter concentração, e não pode se beneficiar da condição Invisível. A abelha desaparece se o alvo sair do alcance da magia."),
        s("supp-ddb-insidiousrhythm", "Insidious Rhythm", 1, "Encantamento", "1 ação", "36 m", "V, S", "Concentração, até 1 minuto",
            "Bardo",
            "Um ritmo insidioso invade a mente de uma criatura que você possa ver no alcance. O alvo faz um teste de resistência de Sabedoria; em falha, seu foco mental fica perturbado.",
            "D&D Beyond Drops (maio de 2026)", null, null, "Sabedoria", null,
            "Enquanto afetado, o alvo tem desvantagem em testes de Inteligência e em testes de Constituição para manter concentração. Ele repete o teste de resistência ao final de cada um de seus turnos, encerrando o efeito em um sucesso.",
            "Você pode escolher um alvo adicional por espaço acima do 1º."),
        s("supp-ddb-leomundsbelaborment", "Leomund's Lamentable Belaborment", 6, "Encantamento", "1 ação", "9 m", "V", "Até 1 minuto",
            "Bardo, Feiticeiro, Mago",
            "Você profere uma afirmação provocadora. Criaturas em uma esfera de 3 m de raio no ponto escolhido fazem um teste de Inteligência; em falha, ficam enfeitiçadas e passam a dedicar seus turnos a discutir a afirmação.",
            "D&D Beyond Drops (maio de 2026)", "Esfera de 3 m de raio", null, "Inteligência", null,
            "Uma criatura que não compreenda um idioma seu ou tenha Inteligência inferior a 3 é automaticamente bem-sucedida. Enquanto enfeitiçado, o alvo tem deslocamento 0 e fica cego e surdo em relação a todos, exceto você e outras criaturas afetadas. Repete o teste ao final de cada turno, encerrando o efeito em um sucesso."),
        s("supp-ddb-stickstosnakes", "Sticks to Snakes", 4, "Transmutação", "1 ação", "27 m", "V, S, M (casca de árvore e escamas de serpente)", "Concentração, até 1 minuto",
            "Clérigo, Druida, Patrulheiro",
            "Até quatro gravetos ou pedaços de madeira não mágicos de tamanho semelhante a um bordão que você veja no alcance transformam-se em cobras venenosas.",
            "D&D Beyond Drops (maio de 2026)", null, null, "Carisma (opcional para quem segura o objeto)", null,
            "Uma criatura que esteja segurando um objeto escolhido pode fazer um teste de Carisma para impedir sua transformação. As cobras são aliadas e agem logo após seu turno na iniciativa. Como ação bônus, você pode comandá-las mentalmente se estiverem a até 150 m; sem ordens, esquivam-se e evitam perigo. Ao chegar a 0 PV, uma cobra volta a ser o objeto, transferindo o dano restante ao objeto.",
            "Você pode transformar dois objetos adicionais por espaço acima do 4º."),
        s("supp-ddb-searingorb", "Searing Orb", 2, "Evocação", "1 ação", "18 m", "S, M (enxofre e fósforo)", "Instantânea",
            "Clérigo, Paladino",
            "Você dispara um orbe incandescente contra uma criatura. Faça um ataque mágico à distância; em acerto, o alvo sofre 3d4 de dano radiante. O orbe então explode, quer o ataque acerte ou erre.",
            "D&D Beyond Drops (junho de 2026)", "Explosão de 3 m de raio", "3d4 de dano radiante no acerto", null, "Ataque mágico à distância",
            "O alvo do ataque e cada criatura a até 3 m dele fazem um teste de Constituição. Em falha, ficam cegos até o fim do próximo turno.",
            "O dano radiante aumenta em 1d4 por espaço acima do 2º."),
        s("supp-ddb-tortoiseshell", "Tortoise Shell", 2, "Abjuração", "1 ação", "Toque", "V, S", "Concentração, até 1 minuto",
            "Artífice, Druida, Patrulheiro",
            "Você envolve uma criatura voluntária em uma proteção rígida, fortalecendo sua defesa enquanto ela permanece imóvel.",
            "D&D Beyond Drops (junho de 2026)", null, null, null, null,
            "Enquanto o alvo não se mover, recebe +3 na CA. Depois que se mover usando deslocamento, ação, ação bônus ou reação, o bônus cai para +1 até o início do próximo turno dele."),
        s("supp-ddb-voidstar", "Void Star", 7, "Necromancia", "1 ação", "36 m", "V, S, M (fragmento de meteoro)", "Instantânea",
            "Bruxo, Mago",
            "Você dispara um fragmento de estrela sombria contra uma criatura. Faça um ataque mágico à distância; em acerto, o alvo sofre 6d12 de dano necrótico. Acerte ou erre, a energia residual o atinge no fim do próximo turno.",
            "D&D Beyond Drops (junho de 2026)", null, "6d12 necrótico no acerto; 3d12 necrótico retardado e cura ao conjurador", null, "Ataque mágico à distância",
            "No fim do próximo turno do alvo, ele sofre 3d12 de dano necrótico e você recupera pontos de vida iguais ao dano causado.",
            "Os dois valores de dano aumentam em 1d12 por espaço acima do 7º."),
        s("supp-ddb-conjuretools", "Conjure Tools", 2, "Conjuração", "1 ação", "9 m", "V, S", "8 horas",
            "Artífice, Bardo, Patrulheiro, Mago",
            "Você conjura um conjunto de ferramentas de artesão à sua escolha em um espaço desocupado no alcance e recebe proficiência com elas enquanto a magia durar.",
            "D&D Beyond Drops (setembro de 2026)", null, null, null, null,
            "Os itens produzidos com as ferramentas permanecem após o fim da magia. As ferramentas desaparecem se você conjurar a magia novamente, se ficarem a mais de 3 m de você ou quando a duração terminar.",
            "Se conjurada com um espaço de 3º círculo, a magia permite realizar o trabalho de fabricação na metade do tempo normal, como se duas pessoas estivessem trabalhando."),
        s("supp-ddb-feigninterest", "Feign Interest", 1, "Ilusão", "1 ação", "Pessoal", "V", "1 hora",
            "Mago",
            "Você cria uma aparência convincente de atenção e interesse, ocultando sua verdadeira falta de envolvimento.",
            "D&D Beyond Drops (setembro de 2026)", null, null, null, null,
            "Uma criatura que use a ação Buscar para examinar seu comportamento pode perceber o disfarce com um teste de Sabedoria (Intuição) contra a CD de suas magias."),
        s("supp-ddb-pinkyswear", "Pinky Swear", 2, "Abjuração", "1 ação", "Toque", "V, S", "24 horas",
            "Bardo, Paladino, Mago",
            "Você declara a uma criatura uma promessa de até 25 palavras que se compromete a cumprir, selando-a magicamente com um toque.",
            "D&D Beyond Drops (setembro de 2026)", null, null, null, null,
            "Se você quebrar conscientemente a promessa durante a duração, o alvo saberá imediatamente, caso esteja a até 1,6 km de você. Você então começa a queimar e sofre 1 ponto de dano de fogo no início de cada um de seus turnos."),
        s("supp-ddb-quickclothier", "Quick Clothier", 1, "Transmutação", "1 ação", "Toque", "V, S, M (um conjunto de roupas)", "24 horas",
            "Artífice, Bardo, Mago",
            "Você altera a aparência de um conjunto de roupas não mágicas que não esteja sendo vestido, criando um novo corte, estilo e acabamento.",
            "D&D Beyond Drops (setembro de 2026)", null, null, null, null,
            "A magia não altera armaduras, roupas mágicas ou peças com valor superior a 15 PO; a roupa retorna à aparência original quando a duração termina."),
        s("supp-ddb-bolsterfromdeath", "Bolster from Death", 3, "Necromancia", "1 ação bônus", "Toque", "V, S, M (2 PO, consumidas)", "10 minutos",
            "Clérigo, Druida, Feiticeiro, Bruxo",
            "Você toca o cadáver recente de uma criatura que não seja constructo nem morto-vivo e absorve sua energia vital, recebendo 15 PV temporários.",
            "D&D Beyond Drops (dezembro de 2026)", null, "15 PV temporários; ataques causam +2d6 necrótico uma vez por rodada", null, null,
            "Sua velocidade aumenta em 4,5 m e você tem vantagem em testes de resistência de Força, Destreza e Constituição. Uma vez por rodada, quando acerta um ataque, causa 2d6 de dano necrótico adicional. A magia termina se você ficar sem os PV temporários concedidos.",
            "Por espaço acima do 3º, os PV temporários aumentam em 5 e o dano adicional aumenta em 1d6."),
        s("supp-ddb-chillingfog", "Chilling Fog", 3, "Conjuração", "1 ação", "Pessoal", "V, S", "Concentração, até 10 minutos",
            "Clérigo, Druida, Patrulheiro",
            "Uma emanação de névoa fria com raio de 6 m acompanha você, obscurecendo a visão de criaturas não designadas.",
            "D&D Beyond Drops (dezembro de 2026)", "Emanação de 6 m", null, null, null,
            "Ao conjurar, você escolhe criaturas que podem enxergar normalmente dentro da névoa. Para todas as demais, a área é fortemente obscurecida. Todas as criaturas dentro da área recebem resistência a dano de fogo.",
            "O raio da emanação aumenta em 3 m por espaço acima do 3º."),
        s("supp-ddb-conjurevermin", "Conjure Vermin", 4, "Conjuração", "1 ação", "18 m", "V, S", "Concentração, até 10 minutos",
            "Druida, Patrulheiro",
            "Você convoca espíritos pestilentos que formam um enxame Grande de insetos, roedores ou morcegos em um espaço desocupado que possa ver.",
            "D&D Beyond Drops (dezembro de 2026)", "Enxame Grande; gatilho a até 1,5 m", "3d10 perfurante", "Destreza", null,
            "Você recebe meia cobertura enquanto estiver a até 1,5 m do enxame e pode movê-lo até 4,5 m quando se desloca no seu turno. Quando uma criatura que você veja entra no espaço do enxame ou começa o turno a até 1,5 m dele, pode ser forçada a fazer um teste de Destreza. Em falha sofre o dano e fica envenenada até o início do próximo turno; em sucesso sofre metade do dano. Cada criatura só faz esse teste uma vez por turno.",
            "O dano aumenta em 1d10 por espaço acima do 4º.")
    )
}


/**
 * Catálogo exclusivo de D&D: World of Warcraft Gameplay Expansion.
 * Mantido apenas na edição 5.5e; nomes localizados e títulos ingleses pesquisáveis.
 */
private fun worldOfWarcraftSpellBatch(edition: String): List<LibrarySpell> {
    if (edition != "5.5e") return emptyList()
    val source = "D&D: World of Warcraft Gameplay Expansion (2026), resumo em português"
    fun s(
        id: String, name: String, english: String, level: Int, school: String,
        time: String, range: String, components: String, duration: String,
        classes: String, description: String,
        area: String? = null, damage: String? = null, save: String? = null,
        attack: String? = null, mechanics: String? = null, higher: String? = null
    ) = LibrarySpell(
        id = id, name = name, level = level, school = school, castingTime = time,
        range = range, components = components, duration = duration, classes = classes,
        description = description, source = source, areaOfEffect = area,
        damageOrHealing = damage, savingThrow = save, attack = attack,
        mechanics = mechanics, higherLevels = higher, englishName = english
    )

    return listOf(
        // Truques
        s("supp-wow-arcanepulse", "Pulso Arcano", "Arcane Pulse", 0, "Evocação",
            "1 ação", "Pessoal", "V, S", "1 rodada", "Filho da Noite, Mago",
            "Uma descarga arcana explode ao seu redor e desestabiliza criaturas próximas.",
            "Emanação de 3 m centrada em você", "1d8 de força", "Constituição",
            mechanics = "Cada criatura à sua escolha na emanação faz um teste de resistência de Constituição. Em falha, sofre 1d8 de dano de força e tem seu deslocamento reduzido em 3 m até o fim do próximo turno dela."),
        s("supp-wow-wrath", "Ira", "Wrath", 0, "Evocação",
            "1 ação", "18 m", "V, S", "Instantânea", "Druida",
            "Você dispara energia natural contra uma criatura ao alcance.",
            "1 criatura", "1d8 elétrico", attack = "Ataque mágico à distância",
            mechanics = "Faça um ataque mágico à distância contra uma criatura ao alcance. Em um acerto, o alvo sofre 1d8 de dano elétrico e tem seu deslocamento reduzido em 3 m até o fim do próximo turno dele.",
            higher = "O dano aumenta para 2d8 no 5º nível, 3d8 no 11º nível e 4d8 no 17º nível."),

        // 1º círculo
        s("supp-wow-azurestrike", "Golpe Azul", "Azure Strike", 1, "Evocação",
            "1 ação", "18 m", "V, S", "1 rodada", "Feiticeiro",
            "Projéteis de energia azul atingem até duas criaturas próximas entre si.",
            "Até 2 criaturas separadas por no máximo 9 m", "2d6 de força por alvo",
            attack = "Ataque mágico à distância separado para cada projétil",
            mechanics = "Escolha até duas criaturas ao alcance que estejam a até 9 m uma da outra. Faça um ataque mágico à distância contra cada alvo. Em um acerto, a criatura sofre 2d6 de dano de força e tem o deslocamento reduzido em 3 m até o fim do próximo turno dela.",
            higher = "O dano aumenta em 1d6 por nível de espaço acima do 1º."),
        s("supp-wow-chainsofice", "Correntes de Gelo", "Chains of Ice", 1, "Evocação",
            "1 ação", "9 m", "V", "Instantânea", "Paladino (Cavaleiro da Morte)",
            "Correntes geladas prendem e desaceleram uma criatura.",
            "1 criatura", "1d10 de frio", "Destreza",
            mechanics = "O alvo faz um teste de resistência de Destreza. Em falha, sofre 1d10 de dano de frio e tem o deslocamento reduzido à metade até o fim do próximo turno dele. Em sucesso, sofre metade do dano e não tem o deslocamento reduzido.",
            higher = "O dano aumenta em 1d10 por nível de espaço acima do 1º."),
        s("supp-wow-consumesoul", "Consumir Alma", "Consume Soul", 1, "Necromancia",
            "1 ação", "18 m", "V", "Instantânea", "Patrulheiro (Caçador de Demônios)",
            "Você drena a essência de uma criatura e converte parte dela em vigor temporário.",
            "1 criatura", "4d4 de força; pontos de vida temporários iguais à metade do dano", "Constituição",
            mechanics = "O alvo faz um teste de resistência de Constituição. Em falha, sofre 4d4 de dano de força e você recebe pontos de vida temporários iguais à metade do dano causado. Em sucesso, sofre metade do dano e você não recebe pontos de vida temporários.",
            higher = "O dano aumenta em 1d4 por nível de espaço acima do 1º."),
        s("supp-wow-deathgrip", "Aperto da Morte", "Death Grip", 1, "Abjuração",
            "1 ação bônus", "9 m", "V", "Instantânea", "Paladino (Cavaleiro da Morte)",
            "Uma força necrótica arrasta uma criatura em sua direção.",
            "1 criatura que você possa ver", null, "Força",
            mechanics = "O alvo faz um teste de resistência de Força. Em falha, é puxado diretamente para o espaço desocupado mais próximo de você, terminando a até 1,5 m de você."),
        s("supp-wow-ebonmight", "Poder do Ébano", "Ebon Might", 1, "Transmutação",
            "1 ação", "Pessoal", "V, S", "Instantânea", "Feiticeiro",
            "Você compartilha uma onda de poder arcano com aliados próximos.",
            "Emanação de 3 m centrada em você", "+1d4 de força nos acertos com ataques",
            mechanics = "Escolha aliados na emanação. Até o fim do seu próximo turno, quando uma criatura protegida acertar um ataque que use uma jogada de ataque, o ataque causa 1d4 de dano de força adicional."),
        s("supp-wow-entropicembrace", "Abraço Entrópico", "Entropic Embrace", 1, "Necromancia",
            "1 reação (quando você rola o mesmo número nos dois dados de um teste de d20 com Vantagem ou Desvantagem)", "Pessoal", "V", "1 minuto", "Elfo do Vazio, Bruxo",
            "A energia do Vazio envolve você e amplia sua resistência sobrenatural.",
            "Você", "1d4 necrótico adicional ou 1d4 de cura, uma vez por turno",
            mechanics = "Enquanto a magia durar, você obtém sucesso automático em testes de resistência de Constituição para manter Concentração e seu espaço fica Levemente Obscurecido. Uma vez em cada um dos seus turnos, quando causar dano a uma criatura, pode causar 1d4 de dano necrótico adicional a ela; ou, quando restaurar pontos de vida a uma criatura, pode restaurar 1d4 PV adicionais.",
            higher = "O dano ou a cura adicional aumentam em 1d4 por nível de espaço acima do 1º."),
        s("supp-wow-felrush", "Investida Vil", "Fel Rush", 1, "Transmutação",
            "1 ação", "Pessoal", "V", "Instantânea", "Patrulheiro (Caçador de Demônios)",
            "Você avança em uma investida acelerada e deixa energia vil no caminho.",
            "Deslocamento de até 9 m adicional; criaturas e objetos tocados no trajeto", "2d6 de fogo",
            save = "Destreza",
            mechanics = "Seu deslocamento aumenta em 9 m até o fim do turno, e esse movimento não provoca ataques de oportunidade. Uma criatura ou objeto que não esteja sendo vestido ou carregado e que você alcance a até 1,5 m durante o movimento faz um teste de resistência de Destreza; em falha, sofre 2d6 de dano de fogo. Uma criatura ou objeto só pode ser afetado uma vez por conjuração.",
            higher = "O dano aumenta em 1d6 por nível de espaço acima do 1º."),
        s("supp-wow-freezingtrap", "Armadilha Congelante", "Freezing Trap", 1, "Evocação",
            "1 ação", "18 m", "S", "Concentração, até 1 minuto", "Patrulheiro",
            "Você cria uma armadilha invisível que imobiliza a primeira criatura que se aproxima.",
            "Armadilha em um ponto no chão; gatilho a até 1,5 m", null, "Constituição",
            mechanics = "Uma armadilha invisível e intangível aparece no chão no ponto escolhido. A primeira criatura que se aproximar a até 1,5 m ativa a armadilha e faz um teste de resistência de Constituição. Em falha, fica Impedida pela duração; o efeito termina imediatamente se ela sofrer qualquer dano."),
        s("supp-wow-frostnova", "Nova Gélida", "Frost Nova", 1, "Evocação",
            "1 ação", "Pessoal", "V, S", "Instantânea", "Mago",
            "Uma explosão de frio envolve criaturas próximas e pode deixá-las imobilizadas.",
            "Emanação de 4,5 m centrada em você", "2d6 de frio", "Constituição",
            mechanics = "Cada criatura à sua escolha na emanação faz um teste de resistência de Constituição. Em falha, sofre 2d6 de dano de frio e fica Impedida até o fim do seu próximo turno. Em sucesso, sofre metade do dano e não fica Impedida.",
            higher = "O dano aumenta em 1d6 por nível de espaço acima do 1º."),
        s("supp-wow-infernalstrike", "Investida Infernal", "Infernal Strike", 1, "Evocação",
            "1 ação", "Pessoal", "V", "Instantânea", "Patrulheiro (Caçador de Demônios)",
            "Você salta para um ponto próximo e libera uma explosão infernal ao aterrissar.",
            "Salto de até 9 m; emanação de 3 m no ponto de chegada", "2d6 de fogo", "Destreza",
            mechanics = "Você salta para um espaço desocupado que possa ver a até 9 m, sem provocar ataques de oportunidade. Ao aterrissar, cada criatura à sua escolha a até 3 m faz um teste de resistência de Destreza. Em falha, sofre 2d6 de dano de fogo e tem Desvantagem em ataques contra criaturas que não sejam você até o início do seu próximo turno. Em sucesso, sofre metade do dano e não recebe essa penalidade.",
            higher = "O dano aumenta em 1d6 por nível de espaço acima do 1º."),
        s("supp-wow-livingflame", "Chama Viva", "Living Flame", 1, "Evocação",
            "1 ação", "18 m", "V", "Instantânea", "Feiticeiro",
            "Uma chama arcana pode cauterizar ferimentos ou incinerar um inimigo.",
            "1 ou mais criaturas ao alcance", "Cura 2d6 ou 2d8 de fogo",
            attack = "Ataque mágico à distância na opção Searing Flames",
            mechanics = "Escolha uma modalidade ao conjurar. Healing Flames: uma criatura ao alcance recupera 2d6 pontos de vida. Searing Flames: faça um ataque mágico à distância contra uma criatura ao alcance; em um acerto, ela sofre 2d8 de dano de fogo.",
            higher = "A cada dois níveis de espaço acima do 1º, escolha um alvo adicional para a magia."),
        s("supp-wow-moonfire", "Fogo Lunar", "Moonfire", 1, "Evocação",
            "1 ação bônus", "18 m", "V", "1 rodada", "Druida",
            "Uma luz lunar marca uma criatura e continua a queimá-la por um breve período.",
            "1 criatura", "2d8 radiante inicialmente e 1d8 radiante no fim do próximo turno", "Destreza",
            mechanics = "O alvo faz um teste de resistência de Destreza. Em falha, sofre 2d8 de dano radiante, emite penumbra em um raio de 3 m e não pode se beneficiar da condição Invisível até o fim do próximo turno dele. No fim desse próximo turno, sofre mais 1d8 de dano radiante. Em sucesso, sofre metade do dano inicial e não recebe os efeitos adicionais.",
            higher = "O dano inicial e o dano posterior aumentam em 1d8 por nível de espaço acima do 1º."),
        s("supp-wow-runestrike", "Golpe Rúnico", "Rune Strike", 1, "Evocação",
            "1 ação bônus (imediatamente após acertar com ataque corpo a corpo)", "Pessoal", "V", "Instantânea", "Paladino (Cavaleiro da Morte)",
            "Você grava uma runa no golpe que acabou de acertar, acrescentando energia necrótica.",
            "A criatura atingida", "2d8 necrótico adicional; +1d8 contra Celestiais",
            mechanics = "Imediatamente após acertar uma criatura com um ataque corpo a corpo com arma ou desarmado, você pode conjurar esta magia para causar 2d8 de dano necrótico adicional ao alvo. Se o alvo for um Celestial, ele sofre 1d8 de dano necrótico adicional.",
            higher = "O dano necrótico adicional aumenta em 1d8 por nível de espaço acima do 1º."),
        s("supp-wow-scourgestrike", "Golpe do Flagelo", "Scourge Strike", 1, "Necromancia",
            "1 ação bônus (imediatamente após acertar com ataque corpo a corpo)", "Pessoal", "V", "1 minuto", "Paladino (Cavaleiro da Morte)",
            "Um golpe infunde o alvo com energia necrótica e uma doença sobrenatural.",
            "A criatura atingida", "2d6 necrótico adicional", "Constituição",
            mechanics = "Imediatamente após acertar uma criatura com um ataque corpo a corpo com arma ou desarmado, o alvo sofre 2d6 de dano necrótico adicional e faz um teste de resistência de Constituição. Em falha, fica Envenenado pela duração. O alvo repete o teste ao final de cada um dos turnos dele, encerrando o efeito em um sucesso.",
            higher = "O dano necrótico adicional aumenta em 1d6 por nível de espaço acima do 1º."),
        s("supp-wow-shadowwordpain", "Palavra Sombria: Dor", "Shadow Word: Pain", 1, "Necromancia",
            "1 ação", "18 m", "V", "1 minuto", "Clérigo",
            "Uma maldição psíquica causa dor imediata e continua a ferir a mente do alvo.",
            "1 criatura", "1d10 + modificador de conjuração psíquico; depois 1d10 por turno", "Sabedoria",
            mechanics = "O alvo faz um teste de resistência de Sabedoria. Em falha, sofre 1d10 de dano psíquico mais seu modificador de habilidade de conjuração. No início de cada turno do alvo, ele sofre 1d10 de dano psíquico; ao final de cada turno, repete o teste de resistência, encerrando a magia em um sucesso. Em sucesso inicial, sofre apenas metade do dano inicial.",
            higher = "O dano inicial aumenta em 1d10 por nível de espaço acima do 1º."),
        s("supp-wow-throwglaive", "Arremesso de Glaive", "Throw Glaive", 1, "Evocação",
            "1 ação", "18 m", "V, S", "Instantânea", "Patrulheiro (Caçador de Demônios)",
            "Uma glaive demoníaca ricocheteia entre alvos próximos.",
            "Alvo inicial e alvos adicionais a até 9 m entre si", "1d8 cortante + 1d8 de fogo por acerto",
            attack = "Ataque mágico à distância",
            mechanics = "Faça um ataque mágico à distância contra uma criatura ou objeto ao alcance. Em um acerto, causa 1d8 de dano cortante e 1d8 de dano de fogo. A glaive pode ricochetear para outro alvo diferente a até 9 m do alvo anterior; nenhum alvo pode ser atingido mais de uma vez pela mesma conjuração.",
            higher = "O dano de fogo aumenta em 1d8 por nível de espaço acima do 1º, e o número máximo de ricochetes é igual ao nível do espaço usado."),
        s("supp-wow-vampiricblood", "Sangue Vampírico", "Vampiric Blood", 1, "Necromancia",
            "1 ação", "Pessoal", "V", "Concentração, até 1 minuto", "Paladino (Cavaleiro da Morte)",
            "Seu sangue se torna sobrenaturalmente resistente e converte cura recebida em vigor adicional.",
            "Você", "Aumento de 10 PV máximos e 1d6 de cura adicional",
            mechanics = "Seus pontos de vida máximos aumentam em 10 pela duração. Sempre que recuperar pontos de vida, recupera 1d6 PV adicionais.",
            higher = "A cura adicional aumenta em 1d6 por nível de espaço acima do 1º."),

        // 2º círculo
        s("supp-wow-consecration", "Consagração", "Consecration", 2, "Evocação",
            "1 ação", "Pessoal", "V", "Concentração, até 1 minuto", "Paladino",
            "Uma aura sagrada consagra o terreno ao seu redor e pune inimigos que a atravessam.",
            "Emanação de 4,5 m centrada em você", "1d8 radiante por turno",
            mechanics = "Escolha criaturas hostis na emanação. No início de cada um dos seus turnos, cada uma dessas criaturas sofre 1d8 de dano radiante se ainda estiver na área. A área é terreno difícil para Corruptores e Mortos-vivos."),
        s("supp-wow-curseofagony", "Maldição da Agonia", "Curse of Agony", 2, "Necromancia",
            "1 ação", "9 m", "V, S", "1 minuto", "Bruxo",
            "Uma maldição inflige dor crescente à medida que o alvo resiste a ela.",
            "1 criatura", "Dano psíquico progressivo de 1d4 até 1d12", "Constituição",
            mechanics = "O alvo faz um teste de resistência de Constituição. O dano começa em 1d4 psíquico. Em falha, sofre o dano atual e o dado aumenta na sequência d4, d6, d8, d10 e d12, até o máximo. Em sucesso, sofre o dano atual e a magia termina. O alvo repete o teste ao final de cada turno."),
        s("supp-wow-deathanddecay", "Morte e Decomposição", "Death and Decay", 2, "Necromancia",
            "1 ação", "18 m", "V", "Instantânea", "Paladino (Cavaleiro da Morte)",
            "Energia necrótica explode em uma área e deixa os sobreviventes vulneráveis.",
            "Esfera de 6 m de raio", "2d6 necrótico; ataques subsequentes contra alvos amaldiçoados causam +1d6", "Sabedoria",
            mechanics = "Cada criatura na esfera faz um teste de resistência de Sabedoria. Em falha, sofre 2d6 de dano necrótico e fica amaldiçoada até o fim do próximo turno dela. Enquanto estiver amaldiçoada, sempre que for atingida por uma jogada de ataque, sofre 1d6 de dano necrótico adicional. Em sucesso, sofre metade do dano inicial e não fica amaldiçoada."),
        s("supp-wow-dreambreath", "Sopro Onírico", "Dream Breath", 2, "Abjuração",
            "1 ação", "Pessoal", "V, S", "Instantânea", "Feiticeiro",
            "Um sopro de energia dracônica restaura os ferimentos de aliados próximos.",
            "Cone de 4,5 m", "2d6 de cura",
            mechanics = "Escolha criaturas no cone; cada alvo recupera 2d6 pontos de vida.",
            higher = "A cura aumenta em 2d6 por nível de espaço acima do 2º."),
        s("supp-wow-eruption", "Erupção Ígnea", "Eruption", 2, "Evocação",
            "1 ação", "18 m", "V, S", "Instantânea", "Feiticeiro",
            "O solo se rompe em uma explosão de fogo e deixa fendas temporárias.",
            "Esfera de 6 m de raio", "3d8 de fogo", "Destreza",
            mechanics = "Cada criatura na esfera faz um teste de resistência de Destreza, sofrendo 3d8 de dano de fogo em falha ou metade em sucesso. As rachaduras tornam o solo da esfera terreno difícil até o fim do seu próximo turno.",
            higher = "O dano aumenta em 1d8 por nível de espaço acima do 2º."),
        s("supp-wow-eyebeam", "Raio Ocular", "Eye Beam", 2, "Evocação",
            "1 ação", "Pessoal", "V", "Concentração, até 1 minuto", "Patrulheiro (Caçador de Demônios)",
            "Seus olhos liberam um feixe devastador que você pode repetir nos turnos seguintes.",
            "Cone de 4,5 m", "3d6 de força", "Destreza",
            mechanics = "Ao conjurar e como Ação Mágica em cada turno posterior enquanto mantiver a Concentração, libera um feixe em cone de 4,5 m. Cada criatura na área faz um teste de resistência de Destreza, sofrendo 3d6 de dano de força em falha ou metade em sucesso.",
            higher = "O dano aumenta em 1d6 por nível de espaço acima do 2º."),
        s("supp-wow-feralprowl", "Espreita Feral", "Feral Prowl", 2, "Transmutação",
            "1 ação bônus", "Pessoal", "V", "1 minuto", "Druida",
            "Você assume uma forma selvagem e se torna invisível enquanto espreita.",
            "Você",
            mechanics = "Você assume uma forma como se tivesse usado Forma Selvagem, sem gastar um uso. Você recebe a condição Invisível até a magia terminar. A magia termina imediatamente após você fazer uma jogada de ataque, causar dano, conjurar uma magia ou retornar à sua forma natural."),
        s("supp-wow-fierybrand", "Marca Flamejante", "Fiery Brand", 2, "Evocação",
            "1 ação", "9 m", "V", "1 minuto", "Patrulheiro (Caçador de Demônios)",
            "Um símbolo demoníaco marca uma criatura, permitindo que você resista aos ataques dela.",
            "1 criatura", "3d10 de fogo", "Sabedoria",
            mechanics = "O alvo faz um teste de resistência de Sabedoria. Em falha, sofre 3d10 de dano de fogo e fica amaldiçoado. Enquanto permanecer amaldiçoado, você tem Resistência a todo dano causado pelo alvo. Em sucesso, sofre metade do dano e não fica amaldiçoado. O alvo amaldiçoado repete o teste ao final de cada turno, encerrando a magia em um sucesso."),
        s("supp-wow-frostscythe", "Foice Gélida", "Frostscythe", 2, "Evocação",
            "1 ação", "Pessoal", "V", "Instantânea", "Paladino (Cavaleiro da Morte)",
            "Uma lâmina de gelo varre uma área à sua frente e reduz o movimento dos atingidos.",
            "Cone de 6 m", "3d8 de frio", "Constituição",
            mechanics = "Cada criatura no cone faz um teste de resistência de Constituição. Em falha, sofre 3d8 de dano de frio e tem o deslocamento reduzido em 3 m por 1 minuto. Em sucesso, sofre metade do dano e não tem o deslocamento reduzido.",
            higher = "O dano aumenta em 1d8 por nível de espaço acima do 2º."),
        s("supp-wow-roarofursoc", "Rugido de Ursoc", "Roar of Ursoc", 2, "Transmutação",
            "1 ação bônus", "Pessoal", "V", "1 rodada", "Druida",
            "Você assume uma forma selvagem e atrai a atenção dos inimigos próximos.",
            "Criaturas que comecem o turno a até 1,5 m de você",
            mechanics = "Você assume uma forma como se tivesse usado Forma Selvagem, sem gastar um uso. Até o início do seu próximo turno, qualquer criatura que comece o turno a até 1,5 m de você tem Desvantagem nas jogadas de ataque contra qualquer criatura que não seja você."),
        s("supp-wow-sigilofflame", "Sigilo de Chamas", "Sigil of Flame", 2, "Evocação",
            "1 ação", "27 m", "V", "Instantânea", "Patrulheiro (Caçador de Demônios)",
            "Um sigilo incandescente marca uma criatura e libera uma onda de calor ao redor dela.",
            "Criatura marcada e emanação de 3 m", "2d8 de fogo inicial e 1d8 posterior", "Constituição",
            mechanics = "Uma criatura que você possa ver no alcance faz um teste de resistência de Constituição, sofrendo 2d8 de dano de fogo em falha ou metade em sucesso. Independentemente do resultado, ela irradia calor em uma emanação de 3 m até o fim do próximo turno dela. No início desse próximo turno, o alvo e cada criatura na emanação fazem um teste de Constituição ou sofrem 1d8 de dano de fogo.",
            higher = "Os dois valores de dano aumentam em 1d8 por nível de espaço acima do 2º."),

        // 3º círculo
        s("supp-wow-blisteringscales", "Escamas Abrasadoras", "Blistering Scales", 3, "Transmutação",
            "1 ação bônus", "9 m", "V, S, M (uma escama de dragão)", "Concentração, até 1 minuto", "Feiticeiro",
            "Escamas explosivas protegem uma criatura voluntária e ferem quem a ataca corpo a corpo.",
            "1 criatura voluntária visível", "+1 na CA; 1d8 de fogo por escama consumida",
            mechanics = "Escolha uma criatura voluntária que você possa ver no alcance. Cinco escamas explosivas surgem nela e concedem +1 na CA pela duração. Quando uma criatura acerta o alvo com um ataque corpo a corpo, uma escama explode e causa 1d8 de dano de fogo ao atacante; a escama é consumida. A magia termina quando não restar nenhuma escama.",
            higher = "O número de escamas aumenta em 1 por nível de espaço acima do 3º."),
        s("supp-wow-demonspikes", "Espinhos Demoníacos", "Demon Spikes", 3, "Transmutação",
            "1 ação bônus", "Pessoal", "V", "1 minuto", "Patrulheiro (Caçador de Demônios)",
            "Espinhos vis de proteção ferem inimigos que acertam ataques corpo a corpo contra você.",
            "Você; atacantes a até 1,5 m", "+2 na CA; 10 perfurante ao atacante",
            mechanics = "Você recebe +2 na CA pela duração. Sempre que uma criatura a até 1,5 m acertar você com uma jogada de ataque corpo a corpo, ela sofre 10 de dano perfurante."),
        s("supp-wow-emeraldblossom", "Flor Esmeralda", "Emerald Blossom", 3, "Conjuração",
            "1 ação bônus", "18 m", "V, S", "Concentração, até 1 minuto", "Feiticeiro",
            "Um botão espectral floresce e emite ondas de energia curativa.",
            "Botão em espaço desocupado; emanação de 3 m", "5 PV por aliado, até 20 PV no total",
            mechanics = "Um botão espectral surge em um espaço desocupado ao alcance. Ao final de cada um dos seus turnos, ele emite uma emanação de 3 m; aliados escolhidos na área recuperam 5 pontos de vida. O botão desaparece depois de restaurar 20 PV no total.",
            higher = "A capacidade total de cura aumenta em 5 PV por nível de espaço acima do 3º."),
        s("supp-wow-flurry", "Rajada Gélida", "Flurry", 3, "Evocação",
            "1 ação", "36 m", "V, S", "Instantânea", "Mago",
            "Três estilhaços de gelo atingem um ou vários alvos.",
            "Até 3 projéteis contra um ou mais alvos", "3d6 de frio por acerto",
            attack = "Um ataque mágico à distância por estilhaço",
            mechanics = "Você arremessa três estilhaços de gelo contra um alvo ou vários. Faça um ataque mágico à distância para cada estilhaço. Em um acerto, o alvo sofre 3d6 de dano de frio. Em um acerto crítico, ele fica Impedido até o fim do seu próximo turno.",
            higher = "Você cria um estilhaço adicional por nível de espaço acima do 3º."),
        s("supp-wow-guidedprayer", "Prece Guiada", "Guided Prayer", 3, "Evocação",
            "1 reação (quando você fica Sangrando ou sofre dano enquanto já está Sangrando)", "Pessoal", "V", "Instantânea", "Paladino",
            "Uma oração urgente restaura seus ferimentos e guia seu próximo golpe.",
            "Você", "8d4 + modificador de habilidade de conjuração em cura",
            mechanics = "Você recupera pontos de vida iguais a 8d4 + seu modificador de habilidade de conjuração. Você tem Vantagem na próxima jogada de ataque que fizer antes do fim do seu próximo turno."),
        s("supp-wow-handofguldan", "Mão de Gul'dan", "Hand of Gul'dan", 3, "Conjuração",
            "1 ação", "36 m", "V, S", "Concentração, até 1 minuto", "Bruxo",
            "Um meteoro demoníaco atinge uma área e deixa espíritos hostis em combustão.",
            "Esfera de 6 m de raio", "2d8 de fogo + 2d8 necrótico; depois 1d8 de cada tipo",
            save = "Destreza",
            mechanics = "Um meteoro atinge o ponto escolhido e cada criatura na esfera faz um teste de Destreza; em falha, sofre 2d8 de dano de fogo e 2d8 necrótico. Enquanto a magia durar, uma criatura que entre na esfera ou termine o turno nela faz o mesmo teste, sofrendo 1d8 de fogo e 1d8 necrótico em falha. Cada criatura só pode sofrer esse dano posterior uma vez por turno."),
        s("supp-wow-leechingstrike", "Golpe Sifonante", "Leeching Strike", 3, "Necromancia",
            "1 ação bônus (imediatamente após acertar com ataque corpo a corpo)", "Pessoal", "V", "Instantânea", "Paladino (Cavaleiro da Morte)",
            "Um golpe necrótico drena a força vital do alvo e a transfere para você.",
            "A criatura atingida", "3d8 necrótico; você recupera 3d4 PV",
            mechanics = "Imediatamente após acertar uma criatura com um ataque corpo a corpo com arma ou desarmado, o alvo sofre 3d8 de dano necrótico e você recupera 3d4 pontos de vida.",
            higher = "O dano aumenta em 1d8 e a cura em 1d4 por nível de espaço acima do 3º."),
        s("supp-wow-metamorphosis", "Metamorfose Demoníaca", "Metamorphosis", 3, "Transmutação",
            "1 ação bônus", "Pessoal", "V, S, M (um fragmento de alma, consumido)", "1 minuto", "Patrulheiro (Caçador de Demônios)",
            "Você assume uma forma demoníaca e escolhe um aspecto de poder para manifestar.",
            "Você",
            mechanics = "Ao conjurar, escolha um aspecto. Devastação: seus acertos com armas corpo a corpo causam 1d6 de dano de fogo adicional. Vingança: você recebe +2 na CA e seus pontos de vida atuais e máximos aumentam em 5. Devorador: escolha um ou dois dados de dano de força da habilidade indicada pela fonte; cada dado escolhido passa a causar 3 de dano."),
        s("supp-wow-prayerofmending", "Oração da Recomposição", "Prayer of Mending", 3, "Abjuração",
            "1 ação", "18 m", "V, M (prata em pó)", "1 minuto", "Clérigo",
            "Uma proteção sagrada salta entre aliados, curando quem sofre ferimentos.",
            "1 criatura voluntária; saltos para aliados a até 9 m", "1d8 + modificador de conjuração por ativação",
            mechanics = "Você protege uma criatura voluntária ao alcance. Na próxima vez que ela sofrer dano, recupera 1d8 + seu modificador de habilidade de conjuração em pontos de vida e a magia salta para outro aliado a até 9 m do alvo. O efeito pode saltar até cinco vezes no total; termina antes se não houver outro aliado válido.",
            higher = "A magia pode realizar uma cura adicional por nível de espaço acima do 3º."),
        s("supp-wow-rainoffire", "Chuva de Fogo", "Rain of Fire", 3, "Evocação",
            "1 ação", "36 m", "V, S", "Concentração, até 1 minuto", "Bruxo",
            "Uma coluna de chamas demoníacas permanece na área e pode ser deslocada por você.",
            "Cilindro de 6 m de raio e 12 m de altura", "3d8 de fogo; 1d6 necrótico adicional em ataques",
            save = "Destreza",
            mechanics = "Um cilindro de fogo surge no ponto escolhido. Cada criatura na área faz um teste de Destreza, sofrendo 3d8 de dano de fogo em falha. Enquanto a magia durar, você pode usar uma Ação Mágica nos turnos seguintes para mover o cilindro até 18 m. Uma criatura que entre na área, seja alcançada quando ela se move ou termine o turno nela faz o teste, no máximo uma vez por turno. Você tem Vantagem nas jogadas de ataque mágico contra criaturas no cilindro; quando acerta uma delas com ataque mágico, causa 1d6 de dano necrótico adicional.",
            higher = "O dano de fogo aumenta em 1d8 por nível de espaço acima do 3º."),
        s("supp-wow-regrowth", "Rebrota", "Regrowth", 3, "Abjuração",
            "1 ação", "36 m", "V", "Concentração, até 1 minuto", "Druida",
            "Energia natural cura uma criatura imediatamente e continua a restaurá-la.",
            "1 criatura", "3d8 inicialmente e 1d8 no início dos seus turnos",
            mechanics = "A criatura recupera 3d8 pontos de vida ao conjurar. No início de cada um dos seus turnos, ela recupera mais 1d8 PV. A magia termina antecipadamente quando tiver restaurado pelo menos 24 PV ao alvo."),
        s("supp-wow-remorselesswinter", "Inverno Implacável", "Remorseless Winter", 3, "Evocação",
            "1 ação", "Pessoal", "V", "Instantânea", "Paladino (Cavaleiro da Morte)",
            "Uma onda gélida atinge criaturas ao redor e limita seus movimentos.",
            "Emanação de 9 m centrada em você", "6d6 de frio", "Constituição",
            mechanics = "Cada criatura na emanação faz um teste de resistência de Constituição, sofrendo 6d6 de dano de frio em falha ou metade em sucesso. Independentemente do resultado, o deslocamento da criatura é reduzido para 3 m até o fim do próximo turno dela.",
            higher = "O dano aumenta em 1d6 por nível de espaço acima do 3º."),
        s("supp-wow-serpentsting", "Picada de Serpente", "Serpent Sting", 3, "Necromancia",
            "1 ação bônus (imediatamente após acertar com ataque de arma)", "Pessoal", "V", "1 minuto", "Patrulheiro",
            "Veneno sobrenatural contamina um alvo atingido por sua arma.",
            "A criatura atingida", "4d6 de veneno inicial; 2d6 em falhas posteriores", "Constituição",
            mechanics = "Imediatamente após acertar uma criatura com um ataque de arma, ela sofre 4d6 de dano de veneno e fica Envenenada. Ao final de cada turno dela, faz um teste de resistência de Constituição; em falha, sofre 2d6 de dano de veneno. Em sucesso, a magia termina."),
        s("supp-wow-soulreap", "Ceifar Alma", "Soul Reap", 3, "Necromancia",
            "1 ação", "18 m", "V, S", "Instantânea", "Patrulheiro (Caçador de Demônios)",
            "Você lança energia que devora a essência do alvo e pode se multiplicar.",
            "1 criatura; ignora meia cobertura e cobertura de três quartos", "6d6 de força",
            attack = "Ataque mágico à distância",
            mechanics = "Faça um ataque mágico à distância contra uma criatura ao alcance, ignorando meia cobertura e cobertura de três quartos. Em um acerto, o alvo sofre 6d6 de dano de força. Para cada resultado 6 nos dados de dano, role um dado adicional; esse efeito pode adicionar dados até o limite do seu modificador de habilidade de conjuração.",
            higher = "O dano inicial aumenta em 1d6 por nível de espaço acima do 3º."),

        // 4º círculo
        s("supp-wow-breathofeons", "Sopro dos Éons", "Breath of Eons", 4, "Abjuração",
            "1 ação", "Pessoal", "V, S", "Concentração, até 1 minuto", "Feiticeiro",
            "Asas dracônicas e feridas temporais permitem que você atravesse o campo de batalha.",
            "Você; criaturas atravessadas a até 1,5 m", "1d10 de força adicional por criatura amaldiçoada",
            mechanics = "Quando você se move para até 1,5 m de uma criatura, pode amaldiçoá-la até o início do seu próximo turno; a próxima vez que ela sofrer dano, recebe 1d10 de dano de força adicional e a maldição termina. Cada criatura só pode receber essa maldição uma vez por turno. Você também ganha deslocamento de voo de 18 m, pode pairar e seu movimento não provoca ataques de oportunidade."),
        s("supp-wow-chaosnova", "Nova do Caos", "Chaos Nova", 4, "Evocação",
            "1 ação", "Pessoal", "V", "Instantânea", "Patrulheiro (Caçador de Demônios)",
            "Uma onda de energia caótica atinge inimigos ao seu redor e pode atordoá-los.",
            "Emanação de 6 m centrada em você", "2d6 de força", "Sabedoria",
            mechanics = "Escolha criaturas na emanação. Cada alvo sofre 2d6 de dano de força e faz um teste de resistência de Sabedoria; em falha, fica Atordoado até o fim do seu próximo turno."),
        s("supp-wow-collapsingstar", "Estrela Colapsante", "Collapsing Star", 4, "Evocação",
            "1 ação", "18 m", "V", "Instantânea", "Patrulheiro (Caçador de Demônios)",
            "Uma estrela de força colapsa sobre uma área, esmagando as criaturas nela.",
            "Esfera de 6 m de raio", "4d12 de força", "Constituição",
            mechanics = "Cada criatura na esfera faz um teste de resistência de Constituição, sofrendo 4d12 de dano de força em falha ou metade em sucesso."),
        s("supp-wow-divineshield", "Escudo Divino", "Divine Shield", 4, "Abjuração",
            "1 reação (quando você sofre dano)", "Pessoal", "V", "1 rodada", "Paladino",
            "Um escudo sagrado o protege por um instante de qualquer dano.",
            "Você", "Imunidade a dano pela duração",
            mechanics = "Quando sofrer dano, você se torna imune a todo dano, inclusive ao dano que acionou a reação, até o início do seu próximo turno. Seu deslocamento não pode ser reduzido e você não pode ser movido contra sua vontade durante esse período."),
        s("supp-wow-emberstorm", "Tempestade de Brasas", "Emberstorm", 4, "Evocação",
            "1 ação", "18 m", "V, S", "Instantânea", "Feiticeiro",
            "Uma explosão de brasas incendeia uma área e deixa chamas persistentes.",
            "Esfera de 6 m de raio", "6d8 de fogo; depois 1d8 de fogo por turno", "Constituição",
            mechanics = "Cada criatura na esfera faz um teste de resistência de Constituição, sofrendo 6d8 de dano de fogo em falha ou metade em sucesso. Criaturas e objetos inflamáveis que não estejam sendo vestidos ou carregados pegam fogo; uma criatura em chamas sofre 1d8 de dano de fogo no início de cada turno até apagar as chamas.",
            higher = "O dano inicial aumenta em 1d8 por nível de espaço acima do 4º."),
        s("supp-wow-holynova", "Nova Sagrada", "Holy Nova", 4, "Evocação",
            "1 ação", "Pessoal", "V", "Instantânea", "Clérigo",
            "Uma onda sagrada fere inimigos e restaura aliados próximos.",
            "Emanação de 9 m centrada em você", "5d6 radiante contra inimigos; cura 3d6 em outras criaturas", "Constituição",
            mechanics = "Cada criatura hostil na emanação faz um teste de resistência de Constituição, sofrendo 5d6 de dano radiante em falha ou metade em sucesso. As demais criaturas à sua escolha na emanação recuperam 3d6 pontos de vida.",
            higher = "O dano radiante e a cura aumentam em 1d6 por nível de espaço acima do 4º."),
        s("supp-wow-psychichorror", "Horror Psíquico", "Psychic Horror", 4, "Encantamento",
            "1 ação", "9 m", "V, M", "Instantânea", "Clérigo",
            "Visões do Vazio dominam a mente de uma criatura e a deixam aterrorizada.",
            "1 criatura", "2d10 psíquico", "Sabedoria",
            mechanics = "O alvo faz um teste de resistência de Sabedoria. Em falha, sofre 2d10 de dano psíquico e fica Amedrontado por 1 minuto; enquanto estiver Amedrontado dessa forma, também fica Atordoado até o fim do seu próximo turno. Ao final de cada turno, repete o teste, encerrando o efeito em um sucesso. Em sucesso inicial, sofre apenas metade do dano.",
            higher = "O dano aumenta em 1d10 por nível de espaço acima do 4º."),
        s("supp-wow-starfall", "Chuva Estelar", "Starfall", 4, "Evocação",
            "1 ação", "36 m", "V, S, M (uma pitada de poeira estelar)", "1 rodada", "Druida",
            "Estrelas caem sobre uma área e continuam a atingir quem permanecer nela.",
            "Cilindro de 9 m de raio e 12 m de altura", "7d8 radiante; depois dano igual ao seu nível de Druida", "Destreza",
            mechanics = "Cada criatura no cilindro faz um teste de resistência de Destreza, sofrendo 7d8 de dano radiante em falha ou metade em sucesso. Até o início do seu próximo turno, uma criatura que entre no cilindro pela primeira vez em um turno ou termine o turno nele sofre dano radiante igual ao seu nível de Druida; cada criatura só sofre esse dano uma vez por turno."),
        s("supp-wow-timedilation", "Dilatação Temporal", "Time Dilation", 4, "Abjuração",
            "1 reação (quando você ou uma criatura visível a até 18 m sofre dano)", "18 m", "V, S", "Instantânea", "Feiticeiro",
            "Você reduz o dano recebido e o distribui ao longo do tempo.",
            "Você ou uma criatura visível", "Reduz o dano em 4d8; depois perde 1d8 PV ao fim de cada turno até 4d8 no total",
            mechanics = "O alvo reduz o dano que acabou de sofrer em 4d8. Ao final de cada um dos turnos dele, perde 1d8 pontos de vida até ter perdido um total de 4d8 PV. Role esses quatro dados separadamente dos dados usados para reduzir o dano."),
        s("supp-wow-upheaval", "Abalo", "Upheaval", 4, "Evocação",
            "1 ação", "27 m", "V, S", "Instantânea", "Feiticeiro",
            "Uma coluna de terra e fogo lança criaturas para o alto e deixa o solo instável.",
            "Cilindro de 6 m de raio e 3 m de altura", "1d12 contundente + 3d8 de fogo", "Destreza",
            mechanics = "Cada criatura no cilindro faz um teste de resistência de Destreza. Em falha, sofre 1d12 de dano contundente e 3d8 de dano de fogo, é arremessada verticalmente até o topo da área e cai. Em sucesso, sofre metade do dano e não é arremessada. A área se torna terreno difícil até o fim do seu próximo turno.",
            higher = "O dano contundente aumenta em 1d12 por nível de espaço acima do 4º."),

        // 5º círculo
        s("supp-wow-bonestorm", "Tempestade Óssea", "Bonestorm", 5, "Abjuração",
            "1 ação", "Pessoal", "V", "Instantânea", "Paladino (Cavaleiro da Morte)",
            "Uma tempestade de ossos fere inimigos próximos enquanto restaura seu vigor.",
            "Emanação de 3 m centrada em você", "Você recupera 4d6 PV; inimigos sofrem 4d8 necrótico", "Constituição",
            mechanics = "Você recupera 4d6 pontos de vida. Cada criatura hostil na emanação faz um teste de resistência de Constituição, sofrendo 4d8 de dano necrótico em falha ou metade em sucesso."),
        s("supp-wow-dreamflight", "Voo Onírico", "Dream Flight", 5, "Abjuração",
            "1 ação", "Pessoal", "V, S", "Concentração, até 1 minuto", "Feiticeiro",
            "Asas dracônicas o levam pelo campo de batalha enquanto sua passagem cura aliados.",
            "Você; criaturas atravessadas a até 1,5 m", "5d4 de cura por criatura, uma vez por turno",
            mechanics = "Quando você se move para até 1,5 m de uma criatura, pode restaurar 5d4 pontos de vida a ela; uma criatura só pode recuperar esses pontos uma vez por turno. Você também ganha deslocamento de voo de 18 m, pode pairar e seu movimento não provoca ataques de oportunidade."),
        s("supp-wow-explosivetrap", "Armadilha Explosiva", "Explosive Trap", 5, "Evocação",
            "1 ação", "18 m", "S", "Concentração, até 1 minuto", "Patrulheiro",
            "Uma armadilha invisível explode quando uma criatura se aproxima.",
            "Armadilha em um ponto no chão; explosão em esfera de 6 m de raio", "8d6 de fogo", "Destreza",
            mechanics = "Uma armadilha invisível e intangível surge no chão no ponto escolhido. A primeira criatura que se aproximar a até 1,5 m a ativa, encerrando a magia. Cada criatura na esfera faz um teste de resistência de Destreza; em falha, sofre 8d6 de dano de fogo e, se for de tamanho Grande ou menor, é empurrada 6 m diretamente para longe da armadilha."),
        s("supp-wow-innervate", "Estimular", "Innervate", 5, "Transmutação",
            "1 ação", "9 m", "V", "Instantânea", "Druida",
            "Você concede a uma criatura uma reserva temporária de poder mágico.",
            "1 criatura", "Um espaço de magia de 4º círculo",
            mechanics = "A criatura escolhida recebe um espaço de magia de 4º círculo. Esse espaço desaparece quando é gasto ou quando a criatura termina um Descanso Longo. A criatura pode usá-lo para conjurar qualquer magia que tenha preparada. Você também recupera um uso de Forma Selvagem."),
        s("supp-wow-rescue", "Resgate", "Rescue", 5, "Conjuração",
            "1 ação bônus", "36 m", "V", "Instantânea", "Feiticeiro",
            "Você se teleporta e pode levar um aliado voluntário para perto do novo local.",
            "Você e 1 criatura voluntária a até 18 m do espaço de partida",
            mechanics = "Teleporte-se para um espaço desocupado que possa ver dentro do alcance. Uma criatura voluntária que esteja a até 18 m do espaço que você deixou pode se teleportar para um espaço desocupado a até 1,5 m do seu destino."),
        s("supp-wow-shatteringstar", "Estrela Estilhaçante", "Shattering Star", 5, "Evocação",
            "1 ação", "27 m", "V, S", "Instantânea", "Feiticeiro",
            "Uma estrela de força atinge um alvo e enfraquece suas defesas.",
            "1 criatura", "10d8 de força", attack = "Ataque mágico à distância",
            mechanics = "Faça um ataque mágico à distância contra uma criatura ao alcance. Em um acerto, o alvo sofre 10d8 de dano de força e sua CA é reduzida em 2 até o início do seu próximo turno."),
        s("supp-wow-sigilofchains", "Sigilo das Correntes", "Sigil of Chains", 5, "Conjuração",
            "1 ação", "27 m", "V", "1 rodada", "Patrulheiro (Caçador de Demônios)",
            "Um sigilo no solo puxa criaturas próximas para o centro e as prende.",
            "Esfera de 6 m de raio centrada em um sigilo no chão", "5d6 de força", "Destreza",
            mechanics = "Um sigilo surge no solo no ponto escolhido. Cada criatura na esfera faz um teste de resistência de Destreza. Em falha, sofre 5d6 de dano de força, é puxada até 3 m em direção ao sigilo e fica Impedida até o fim do próximo turno dela. Em sucesso, sofre metade do dano e tem o deslocamento reduzido em 3 m até o fim do próximo turno."),
        s("supp-wow-voideruption", "Erupção do Vazio", "Void Eruption", 5, "Necromancia",
            "1 ação bônus", "36 m", "V", "Concentração, até 1 minuto", "Clérigo",
            "Energia do Vazio explode em uma área e transforma você em uma forma sombria.",
            "Esfera de 6 m de raio", "5d6 necrótico; Raio do Vazio causa 2d6 + modificador de conjuração",
            save = "Constituição",
            attack = "Ataque mágico à distância como ação bônus",
            mechanics = "Cada criatura na esfera faz um teste de resistência de Constituição, sofrendo 5d6 de dano necrótico em falha ou metade em sucesso. Você assume uma forma do Vazio pela duração. Como ação bônus em seus turnos, pode lançar um Raio do Vazio contra uma criatura a até 18 m; faça um ataque mágico à distância, causando 2d6 + seu modificador de habilidade de conjuração de dano necrótico em um acerto. Enquanto estiver em penumbra ou escuridão, você tem a condição Invisível."),

        // 6º círculo
        s("supp-wow-azuresweep", "Varredura Azul", "Azure Sweep", 6, "Evocação",
            "1 ação", "Pessoal", "V, S", "1 minuto", "Feiticeiro",
            "Energia pura varre uma área ao seu redor e reduz drasticamente o movimento dos atingidos.",
            "Emanação de 9 m centrada em você", "7d8 de força", "Constituição",
            mechanics = "Cada criatura à sua escolha na emanação faz um teste de resistência de Constituição. Em falha, sofre 7d8 de dano de força e tem seu deslocamento reduzido em 6 m pela duração. Em sucesso, sofre metade do dano e não tem o deslocamento reduzido."),
        s("supp-wow-combustion", "Combustão", "Combustion", 6, "Evocação",
            "1 ação", "Pessoal", "V, S", "1 minuto", "Mago",
            "Você se envolve em chamas, ganha imunidade ao fogo e incinera criaturas próximas.",
            "Emanação de 1,5 m centrada em você", "3d8 de fogo ao fim de cada um dos seus turnos",
            mechanics = "Você fica envolto em chamas, emitindo Luz Plena em um raio de 6 m e Penumbra por mais 3 m. Você ganha Imunidade a dano de fogo e Vantagem em jogadas de ataque mágico. Ao final de cada um dos seus turnos, cada criatura à sua escolha em uma emanação de 1,5 m centrada em você sofre 3d8 de dano de fogo."),
        s("supp-wow-tranquility", "Tranquilidade", "Tranquility", 6, "Abjuração",
            "1 ação", "Pessoal", "V", "Concentração, até 1 minuto", "Druida",
            "Uma aura natural protege aliados contra ferimentos e permite curá-los repetidamente.",
            "Emanação de 18 m centrada em você", "2d8 + modificador de conjuração em cura por ação bônus",
            mechanics = "Criaturas escolhidas na emanação recebem Resistência a dano contundente, perfurante e cortante. Como ação bônus, você pode fazer com que cada aliado na emanação recupere 2d8 + seu modificador de habilidade de conjuração em pontos de vida.",
            higher = "A cura aumenta em 1d8 por nível de espaço acima do 6º."),

        // 7º círculo
        s("supp-wow-laywaste", "Devastação", "Lay Waste", 7, "Evocação",
            "1 ação", "Pessoal", "V", "Instantânea", "Feiticeiro",
            "Você expele cinzas incandescentes em uma linha devastadora e se teleporta até o fim dela.",
            "Linha de 36 m de comprimento e 3 m de largura", "12d6 de fogo", "Destreza",
            mechanics = "Você libera cinzas derretidas em uma linha de 36 m de comprimento e 3 m de largura, na direção escolhida. Cada criatura na linha faz um teste de resistência de Destreza, sofrendo 12d6 de dano de fogo em falha ou metade em sucesso. Depois, você se teleporta para um espaço desocupado a até 1,5 m do fim da linha."),

        // 8º círculo
        s("supp-wow-treeoflife", "Árvore da Vida", "Tree of Life", 8, "Transmutação",
            "1 ação bônus", "Pessoal", "V, S", "1 minuto", "Druida",
            "Você assume uma forma arbórea poderosa que fortalece suas magias e resiste a incapacitação.",
            "Você", "+2 na CA; 10 PV temporários; +1d8 de cura de magias",
            mechanics = "Você se transforma em uma forma Grande semelhante a um ente. Seu deslocamento passa a ser 3 m e não pode ser reduzido; terreno difícil não custa movimento adicional. Você recebe +2 na CA e 10 PV temporários, fica imune às condições Paralisado e Impedido e não pode ser transformado contra sua vontade. Quando uma magia sua conjurada com espaço restaura PV, o alvo recupera 1d8 PV adicionais no turno em que a magia é conjurada. A CD dos testes de resistência das suas magias de Druida aumenta em 1 e você tem Vantagem nas jogadas de ataque dessas magias."),

        // 9º círculo
        s("supp-wow-apotheosis", "Apoteose", "Apotheosis", 9, "Transmutação",
            "1 ação bônus", "Pessoal", "V", "1 minuto", "Clérigo",
            "Você assume uma forma angelical espectral que amplifica magias curativas e radiantes.",
            "Você", "Voo 27 m; Resistência a contundente, perfurante, radiante e cortante",
            mechanics = "Você assume uma forma angelical espectral e recebe deslocamento de voo de 27 m. Você ganha Resistência a dano contundente, perfurante, radiante e cortante. Sempre que conjurar uma magia usando um espaço que restaure PV de uma ou mais criaturas ou cause dano radiante, determine os efeitos como se tivesse usado um espaço dois níveis acima, até o máximo de 9º círculo."),
        s("supp-wow-masspolymorph", "Metamorfose em Massa (WoW)", "Mass Polymorph", 9, "Transmutação",
            "1 ação", "Pessoal", "V, S, M (um casulo de lagarta)", "Concentração, até 1 hora", "Mago",
            "Uma onda de transmutação transforma numerosas criaturas em bestas idênticas.",
            "Emanação de 9 m centrada em você; qualquer número de criaturas", "Forma de Besta de ND 0", "Sabedoria",
            mechanics = "Cada criatura na emanação faz um teste de resistência de Sabedoria; em falha, transforma-se em uma Besta idêntica escolhida por você, com ND 0. Criaturas que não sejam Bestas, Gigantes, Humanoides ou Monstruosidades têm sucesso automático. As estatísticas do alvo são substituídas pelas da Besta, mas ele mantém tendência, personalidade, tipo de criatura, PV e Dados de Vida. O alvo recebe PV temporários iguais aos PV da forma; a magia termina para ele quando não tiver mais PV temporários. A anatomia da forma limita suas ações; ele não pode falar ou conjurar magias. O equipamento se funde à nova forma e não pode ser usado nem beneficiar a criatura.")
    )
}


/**
 * Magias ausentes da lista do Paladino de 2014.
 * Mantém estas entradas fora do catálogo 5.5e/2024, que possui regras próprias.
 */
private fun paladin2014SpellBatch(edition: String): List<LibrarySpell> {
    if (edition == "5.5e") return emptyList()

    val source = "Player's Handbook (2014), resumo mecânico em português"
    fun p(
        id: String,
        name: String,
        level: Int,
        school: String,
        time: String,
        range: String,
        components: String,
        duration: String,
        classes: String,
        description: String,
        area: String? = null,
        damage: String? = null,
        save: String? = null,
        mechanics: String? = null,
        higher: String? = null
    ) = LibrarySpell(
        id = id,
        name = name,
        level = level,
        school = school,
        castingTime = time,
        range = range,
        components = components,
        duration = duration,
        classes = classes,
        description = description,
        source = source,
        areaOfEffect = area,
        damageOrHealing = damage,
        savingThrow = save,
        mechanics = mechanics,
        higherLevels = higher
    )

    return listOf(
        p(
            "5e-detectar-bem-mal", "Detectar o Bem e o Mal", 1, "Adivinhação",
            "1 ação", "Pessoal", "V, S", "Concentração, até 10 minutos",
            "Clérigo, Paladino",
            "Você percebe a presença e a localização de criaturas sobrenaturais específicas e identifica lugares ou objetos consagrados ou profanados magicamente.",
            area = "Raio de 9 m centrado em você",
            mechanics = "Você sente aberrações, celestiais, elementais, feéricos, ínferos e mortos-vivos dentro da área, além de lugares ou objetos magicamente consagrados ou profanados. A detecção é bloqueada por 30 cm de pedra, 2,5 cm de metal comum, uma fina folha de chumbo ou cerca de 90 cm de madeira ou terra."
        ),
        p(
            "5e-golpe-cauterizante", "Destruição Cauterizante", 1, "Evocação",
            "1 ação bônus", "Pessoal", "V", "Concentração, até 1 minuto",
            "Paladino",
            "A próxima vez que você acertar uma criatura com um ataque de arma corpo a corpo, o golpe causa dano ígneo adicional e incendeia o alvo.",
            damage = "1d6 de dano ígneo adicional no acerto; 1d6 de dano ígneo no início de cada turno do alvo enquanto as chamas persistirem",
            save = "Constituição, no início dos turnos do alvo; sucesso encerra o efeito",
            mechanics = "O alvo ou uma criatura a até 1,5 m dele pode usar uma ação para apagar as chamas. Imersão em água ou outro efeito capaz de extingui-las também encerra a magia.",
            higher = "+1d6 de dano por nível do espaço acima do 1º."
        ),
        p(
            "5e-golpe-trovejante", "Destruição Estrondosa", 1, "Evocação",
            "1 ação bônus", "Pessoal", "V", "Concentração, até 1 minuto",
            "Paladino",
            "O próximo acerto com uma arma corpo a corpo libera uma detonação trovejante que pode arremessar o alvo ao chão.",
            damage = "2d6 de dano trovejante adicional",
            save = "Força; falha: o alvo é empurrado 3 m para longe de você e fica Caído",
            mechanics = "O estrondo pode ser ouvido a até 90 m. O efeito acontece no primeiro acerto com arma corpo a corpo antes do fim da magia."
        ),
        p(
            "5e-golpe-colerico", "Destruição Colérica", 1, "Evocação",
            "1 ação bônus", "Pessoal", "V", "Concentração, até 1 minuto",
            "Paladino",
            "Seu próximo acerto com uma arma corpo a corpo causa dano psíquico adicional e pode amedrontar o alvo.",
            damage = "1d6 de dano psíquico adicional",
            save = "Sabedoria; falha: o alvo fica Amedrontado",
            mechanics = "Uma criatura amedrontada por esta magia pode usar sua ação para fazer um teste de Sabedoria contra a CD das suas magias; em sucesso, encerra o efeito sobre si."
        ),
        p(
            "5e-aura-vitalidade", "Aura de Vitalidade", 3, "Evocação",
            "1 ação", "Pessoal", "V", "Concentração, até 1 minuto",
            "Paladino",
            "Uma aura curativa acompanha você e permite restaurar a vitalidade de criaturas próximas.",
            area = "Raio de 9 m centrado em você",
            damage = "2d6 pontos de vida por uso de ação bônus",
            mechanics = "A aura move-se com você. Como ação bônus, escolha uma criatura dentro dela, incluindo você; o alvo recupera 2d6 pontos de vida."
        ),
        p(
            "5e-golpe-cegante", "Destruição Cegante", 3, "Evocação",
            "1 ação bônus", "Pessoal", "V", "Concentração, até 1 minuto",
            "Paladino",
            "Seu próximo acerto com uma arma corpo a corpo causa dano radiante adicional e pode cegar o alvo.",
            damage = "3d8 de dano radiante adicional",
            save = "Constituição; falha: o alvo fica Cego",
            mechanics = "O alvo cego pode repetir o teste de resistência de Constituição ao final de cada um dos turnos dele, encerrando a cegueira em caso de sucesso."
        ),
        p(
            "5e-manto-cruzado", "Manto do Cruzado", 3, "Evocação",
            "1 ação", "Pessoal", "V", "Concentração, até 1 minuto",
            "Paladino",
            "Uma aura de poder sagrado fortalece os ataques armados de seus aliados.",
            area = "Raio de 9 m centrado em você",
            damage = "+1d4 de dano radiante por acerto com arma",
            mechanics = "A aura move-se com você. Cada criatura não hostil dentro dela, incluindo você, causa 1d4 de dano radiante adicional quando acerta um ataque com arma."
        ),
        p(
            "5e-arma-elemental", "Arma Elemental", 3, "Transmutação",
            "1 ação", "Toque", "V, S", "Concentração, até 1 hora",
            "Artífice, Paladino",
            "Você transforma uma arma não mágica tocada em uma arma mágica e a envolve com um elemento escolhido.",
            damage = "+1 nas jogadas de ataque e dano; +1d4 de dano ácido, elétrico, ígneo, gélido ou trovejante",
            mechanics = "Escolha ácido, elétrico, ígneo, gélido ou trovejante. A arma torna-se mágica pela duração. O bônus e o dano adicional são aplicados aos ataques feitos com ela.",
            higher = "Espaço de 5º ou 6º círculo: +2 nas jogadas de ataque e dano e +2d4 de dano elemental. Espaço de 7º círculo ou superior: +3 nas jogadas de ataque e dano e +3d4 de dano elemental."
        ),
        p(
            "5e-aura-vida", "Aura da Vida", 4, "Abjuração",
            "1 ação", "Pessoal", "V", "Concentração, até 10 minutos",
            "Paladino",
            "Uma aura protetora resguarda criaturas aliadas contra energia necrótica e impede que sua vitalidade máxima seja reduzida.",
            area = "Raio de 9 m centrado em você",
            mechanics = "A aura move-se com você. Criaturas não hostis dentro dela, incluindo você, têm Resistência a dano necrótico e não podem ter seus pontos de vida máximos reduzidos. Uma criatura viva não hostil que comece o turno com 0 PV recupera 1 PV."
        ),
        p(
            "5e-aura-pureza", "Aura de Pureza", 4, "Abjuração",
            "1 ação", "Pessoal", "V", "Concentração, até 10 minutos",
            "Paladino",
            "Uma aura purificadora protege criaturas aliadas contra doenças, venenos e vários efeitos debilitantes.",
            area = "Raio de 9 m centrado em você",
            mechanics = "A aura move-se com você. Criaturas não hostis dentro dela, incluindo você, não podem contrair doenças, têm Resistência a dano venenoso e Vantagem em salvaguardas contra efeitos que causem as condições Amedrontado, Atordoado, Cego, Enfeitiçado, Envenenado, Paralisado ou Surdo."
        ),
        p(
            "5e-golpe-atordoante", "Destruição Atordoante", 4, "Evocação",
            "1 ação bônus", "Pessoal", "V", "Concentração, até 1 minuto",
            "Paladino",
            "Seu próximo acerto com uma arma corpo a corpo causa dano psíquico adicional e desestabiliza a mente do alvo.",
            damage = "4d6 de dano psíquico adicional",
            save = "Sabedoria; falha: o alvo tem Desvantagem em jogadas de ataque e testes de atributo e não pode realizar Reações até o fim do próximo turno dele",
            mechanics = "O efeito debilitante dura até o fim do próximo turno do alvo."
        ),
        p(
            "5e-golpe-banidor", "Destruição Banidora", 5, "Abjuração",
            "1 ação bônus", "Pessoal", "V", "Concentração, até 1 minuto",
            "Paladino",
            "Seu próximo acerto com uma arma causa dano de energia adicional e pode banir o alvo para outro plano ou para um semiplano inofensivo.",
            damage = "5d10 de dano de energia adicional",
            mechanics = "Se o ataque reduzir o alvo a 50 PV ou menos, ele é banido. Um alvo nativo de outro plano retorna ao seu plano de origem. Um alvo nativo do plano atual é enviado a um semiplano inofensivo e fica Incapacitado enquanto permanecer nele. Quando a magia termina, o alvo retorna ao espaço de onde partiu ou ao espaço desocupado mais próximo."
        ),
        p(
            "5e-circulo-poder", "Círculo de Poder", 5, "Abjuração",
            "1 ação", "Pessoal", "V", "Concentração, até 10 minutos",
            "Paladino",
            "Uma aura de energia divina ajuda você e seus aliados a resistir a magias e outros efeitos mágicos.",
            area = "Raio de 9 m centrado em você",
            mechanics = "A aura move-se com você. Cada criatura amigável dentro dela, incluindo você, tem Vantagem em salvaguardas contra magias e outros efeitos mágicos. Além disso, quando uma criatura afetada obtém sucesso em uma salvaguarda contra uma magia ou efeito mágico que normalmente causaria metade do dano, ela não sofre dano."
        ),
        p(
            "5e-onda-destrutiva", "Onda Destrutiva", 5, "Evocação",
            "1 ação", "Pessoal", "V", "Instantânea",
            "Paladino",
            "Você libera uma explosão de energia divina que atinge criaturas escolhidas ao seu redor, causando dano e podendo derrubá-las.",
            area = "Raio de 9 m centrado em você",
            damage = "5d6 de dano trovejante + 5d6 de dano radiante ou necrótico, à sua escolha",
            save = "Constituição; falha: dano total e condição Caído. Sucesso: metade do dano e não fica Caído",
            mechanics = "Escolha quais criaturas na área serão afetadas. Cada alvo faz uma salvaguarda de Constituição; em falha, sofre o dano e fica Caído. Em sucesso, sofre metade do dano e não cai."
        )
    )
}

private fun baseSpellCatalog(edition: String): List<LibrarySpell> =
    synchronized(spellCatalogCache) {
        spellCatalogCache.getOrPut(edition) {
            val allEntries =
                starterSpells(edition).map { it.withCompleteRules() } +
                    paladin2014SpellBatch(edition) +
                    extraStarterSpells(edition) +
                    nextBatchStarterSpells(edition) +
                    additionalBatchStarterSpells(edition) +
                    highCircleStarterSpells(edition) +
                    nextSpellBatch(edition) +
                    nextSpellBatch2(edition) +
                    nextSpellBatch3(edition) +
                    nextSpellBatch4(edition) +
                    nextSpellBatch5(edition) +
                    nextSpellBatch6(edition) +
                    nextSpellBatch7(edition) +
                    nextSpellBatch8(edition) +
                    nextSpellBatch9(edition) +
                    nextSpellBatch10(edition) +
                    nextSpellBatch11(edition) +
                    nextSpellBatch12(edition) +
                    nextSpellBatch13(edition) +
                    nextSpellBatch14(edition) +
                    level7Rules2024SpellBatch(edition) +
                    nextSpellBatch15(edition) +
                    nextSpellBatch16(edition) +
                    nextSpellBatch17(edition) +
                    nextSpellBatch18(edition) +
                    nextSpellBatch19(edition) +
                    nextSpellBatch20(edition) +
                    nextSpellBatch21(edition) +
                    nextSpellBatch22(edition) +
                    nextSpellBatch23(edition) +
                    nextSpellBatch24(edition) +
                    nextSpellBatch25(edition) +
                    nextSpellBatch26(edition) +
                    ddbDrops2026SpellBatch(edition) +
                    worldOfWarcraftSpellBatch(edition)

            deduplicateSpellEntries(allEntries.map { it.withVerifiedSupplementData().withCanonicalPtBrName().withCompletedSpellRules().withCompletedSupplementMechanics().withRitualMetadata().withTashaSummonStatBlocks().withMagenCreatureStatBlocks().withEberronHomunculusStatBlock().withDraconicSpiritStatBlock() })
                .sortedWith(compareBy<LibrarySpell> { it.level }.thenBy { it.name.lowercase() })
        }
    }

private fun starterSpells(edition: String): List<LibrarySpell> {
    val source = if (edition == "5.5e") "SRD 5.2.1, resumo em português" else "SRD 5.1, resumo em português"
    return if (edition == "5.5e") listOf(
        LibrarySpell("55-elementalismo", "Elementalismo", 0, "Transmutação", "1 ação", "9 m", "V, S", "Instantânea", "Druida, Feiticeiro, Mago", "Você manifesta um pequeno efeito elemental controlado, como uma chama, uma brisa, vapor ou uma pequena alteração de água ou terra.", source),
        LibrarySpell("55-orbe-cromatico", "Orbe Cromático", 1, "Evocação", "1 ação", "27 m", "V, S, M", "Instantânea", "Feiticeiro, Mago", "Você lança uma esfera de energia de um tipo elemental escolhido. Ao atingir o alvo, ela causa dano do tipo correspondente.", source),
        LibrarySpell("55-sussurros", "Sussurros Dissonantes", 1, "Encantamento", "1 ação", "18 m", "V", "Instantânea", "Bardo", "Uma melodia inquietante invade a mente de uma criatura, causando dano psíquico e podendo forçá-la a se afastar.", source),
        LibrarySpell("55-sopro", "Sopro Dracônico", 2, "Transmutação", "1 ação bônus", "Toque", "V, S, M", "Concentração, até 1 minuto", "Feiticeiro, Mago", "A criatura tocada recebe a capacidade de expelir energia elemental em uma área curta, causando dano do tipo escolhido.", source),
        LibrarySpell("55-hex", "Hex", 1, "Necromancia", "1 ação bônus", "27 m", "V, S, M", "Concentração, até 1 hora", "Bruxo", "Você amaldiçoa uma criatura. Seus ataques causam dano necrótico adicional, e uma característica é escolhida para prejudicar testes do alvo.", source),
        LibrarySpell("55-golpe-divino", "Golpe Divino", 1, "Abjuração", "1 ação bônus", "Pessoal", "V", "Concentração, até 1 minuto", "Paladino", "A próxima vez que você acertar uma criatura com um ataque corpo a corpo, o golpe recebe dano radiante adicional.", source),
        LibrarySpell("55-raio-nauseante", "Raio Nauseante", 1, "Necromancia", "1 ação", "18 m", "V, S", "Instantânea", "Feiticeiro, Mago", "Um feixe esverdeado de energia tóxica parte de você e alcança uma criatura à distância. O veneno afeta o corpo do alvo e, caso sua resistência falhe, a náusea pode comprometer seus movimentos e sua capacidade de agir.", source)
    ) else listOf(
        LibrarySpell("5e-armadura", "Armadura Arcana", 1, "Abjuração", "1 ação", "Toque", "V, S, M", "8 horas", "Mago", "Você protege uma criatura voluntária que não esteja usando armadura. Sua Classe de Armadura passa a ser 13 + modificador de Destreza.", source),
        LibrarySpell("5e-bola-fogo", "Bola de Fogo", 3, "Evocação", "1 ação", "45 m", "V, S, M", "Instantânea", "Feiticeiro, Mago", "Uma explosão flamejante irrompe em um ponto escolhido, atingindo criaturas na área e causando dano de fogo. Um teste de Destreza reduz o dano.", source),
        LibrarySpell("5e-escudo", "Escudo Arcano", 1, "Abjuração", "1 reação", "Pessoal", "V, S", "1 rodada", "Feiticeiro, Mago", "Uma barreira invisível protege você, aumenta sua Classe de Armadura e bloqueia Mísseis Mágicos até o início do seu próximo turno.", source),
        LibrarySpell("5e-misseis", "Mísseis Mágicos", 1, "Evocação", "1 ação", "36 m", "V, S", "Instantânea", "Feiticeiro, Mago", "Você cria três dardos de energia que atingem criaturas à sua escolha. Cada dardo causa dano de energia e acerta automaticamente.", source),
        LibrarySpell("5e-invisibilidade", "Invisibilidade", 2, "Ilusão", "1 ação", "Toque", "V, S, M", "Concentração, até 1 hora", "Bardo, Feiticeiro, Mago, Bruxo", "Você envolve uma criatura tocada, junto com o que ela veste e carrega, em um véu que a remove da visão comum. O alvo pode atravessar áreas vigiadas sem ser percebido visualmente, mas ações agressivas ou a conjuração de outra magia podem romper o efeito.", source),
        LibrarySpell("5e-curar", "Curar Ferimentos", 1, "Evocação", "1 ação", "Toque", "V, S", "Instantânea", "Bardo, Clérigo, Druida, Paladino, Patrulheiro", "Uma criatura tocada recupera pontos de vida. A cura aumenta quando a magia é conjurada usando um espaço de círculo superior.", source),
        LibrarySpell("5e-detectar", "Detectar Magia", 1, "Adivinhação", "1 ação ou ritual", "Pessoal", "V, S", "Concentração, até 10 minutos", "Bardo, Clérigo, Druida, Paladino, Patrulheiro, Feiticeiro, Mago", "Você amplia sua percepção para reconhecer sinais de magia ao seu redor. A presença de energia arcana se torna perceptível e, ao observar uma criatura ou objeto que carregue magia, você pode identificar uma aura e reconhecer a escola associada a ela.", source)
    )
}


private fun LibrarySpell.withCompleteRules(): LibrarySpell = when (id) {
    "5e-armadura" -> copy(
        mechanics = "A Classe de Armadura base do alvo passa a ser 13 + seu modificador de Destreza. A magia termina se o alvo vestir uma armadura ou se você encerrá-la com uma ação."
    )
    "5e-bola-fogo" -> copy(
        components = "V, S, M (pequena bola de guano de morcego e enxofre)",
        areaOfEffect = "Esfera de 6 m de raio",
        damageOrHealing = "8d6 de dano de fogo; metade em sucesso",
        savingThrow = "Destreza; falha: dano total. Sucesso: metade do dano.",
        mechanics = "O fogo contorna esquinas e incendeia objetos inflamáveis que não estejam sendo vestidos ou carregados. Todas as criaturas na área fazem o teste de resistência.",
        higherLevels = "+1d6 de dano por nível do espaço acima do 3º."
    )
    "5e-escudo" -> copy(
        castingTime = "1 reação, ao ser atingido por um ataque ou escolhido por Mísseis Mágicos",
        mechanics = "+5 de bônus na CA, inclusive contra o ataque que acionou a reação. Você não sofre dano de Mísseis Mágicos durante a duração."
    )
    "5e-misseis" -> copy(
        damageOrHealing = "Cada dardo causa 1d4 + 1 de dano de força; são 3 dardos no espaço de 1º círculo.",
        mechanics = "Os dardos atingem simultaneamente e podem ser direcionados para uma ou várias criaturas. Não exige jogada de ataque nem teste de resistência.",
        higherLevels = "+1 dardo por nível do espaço acima do 1º."
    )
    "5e-invisibilidade" -> copy(
        mechanics = "O alvo e tudo que veste ou carrega ficam invisíveis. A magia termina para o alvo quando ele ataca ou conjura uma magia.",
        higherLevels = "Você pode escolher uma criatura adicional para cada nível do espaço acima do 2º."
    )
    "5e-curar" -> copy(
        damageOrHealing = "Cura de 1d8 + seu modificador de habilidade de conjuração.",
        mechanics = "Não afeta mortos-vivos nem constructos.",
        higherLevels = "+1d8 de cura por nível do espaço acima do 1º."
    )
    "5e-detectar" -> copy(
        areaOfEffect = "Raio de 9 m centrado em você",
        mechanics = "Com uma ação, você identifica uma aura ao redor de uma criatura ou objeto visível que contenha magia e descobre sua escola, se houver. A detecção é bloqueada por 30 cm de pedra, 2,5 cm de metal comum, uma fina camada de chumbo ou 90 cm de madeira ou terra."
    )
    "55-elementalismo" -> copy(
        mechanics = "Truque de utilidade. Os efeitos são pequenos e controlados; a magia não causa dano direto nem cria objetos valiosos."
    )
    "55-orbe-cromatico" -> copy(
        components = "V, S, M (diamante de 50 PO ou mais)",
        damageOrHealing = "3d8 de dano ácido, frio, fogo, elétrico, veneno ou trovejante (tipo escolhido)",
        attack = "Ataque mágico à distância.",
        mechanics = "Se pelo menos dois dados d8 mostrarem o mesmo resultado, a esfera pode saltar para outro alvo a até 9 m do primeiro. Cada salto exige novo ataque e nova rolagem de dano; uma criatura não pode ser atingida mais de uma vez pela mesma conjuração.",
        higherLevels = "+1d8 de dano por nível do espaço acima do 1º; o número máximo de saltos é igual ao nível do espaço usado."
    )
    "55-sussurros" -> copy(
        damageOrHealing = "3d6 de dano psíquico; metade em sucesso",
        savingThrow = "Sabedoria; falha: sofre o dano e usa a Reação para se afastar pelo caminho mais seguro. Sucesso: sofre metade e não se afasta.",
        higherLevels = "+1d6 de dano por nível do espaço acima do 1º."
    )
    "55-sopro" -> copy(
        components = "V, S, M (pimenta picante)",
        areaOfEffect = "Cone de 4,5 m, produzido pela criatura tocada",
        damageOrHealing = "3d6 de dano ácido, frio, fogo, elétrico ou veneno",
        savingThrow = "Destreza; metade do dano em sucesso.",
        mechanics = "A criatura tocada pode realizar a Ação Mágica para exalar o elemento escolhido em um cone de 4,5 m. Cada criatura na área faz o teste de resistência de Destreza; sofre 3d6 de dano do tipo escolhido em falha ou metade em sucesso.",
        higherLevels = "+1d6 de dano por nível do espaço acima do 2º."
    )
    "55-hex" -> copy(
        damageOrHealing = "+1d6 de dano necrótico sempre que você acerta o alvo com um ataque.",
        mechanics = "Escolha uma habilidade para impor desvantagem nos testes do alvo. Se ele chegar a 0 PV antes do fim da magia, você pode usar uma ação bônus em um turno posterior para transferir a maldição para outra criatura.",
        higherLevels = "Espaço de 3º ou 4º círculo: concentração até 8 horas. Espaço de 5º círculo ou superior: concentração até 24 horas."
    )
    "55-golpe-divino" -> copy(
        name = "Favor Divino",
        school = "Transmutação",
        castingTime = "1 ação bônus",
        components = "V, S",
        duration = "1 minuto",
        description = "Você invoca poder sagrado para fortalecer seus ataques com armas.",
        damageOrHealing = "+1d4 de dano radiante sempre que você acerta com um ataque usando uma arma.",
        mechanics = "O benefício permanece até o fim da magia. Não exige jogada de ataque adicional nem teste de resistência do alvo."
    )
    "55-raio-nauseante" -> copy(
        damageOrHealing = "2d8 de dano de veneno",
        attack = "Ataque mágico à distância.",
        mechanics = "Em um acerto, o alvo também fica com a condição Envenenado até o fim do seu próximo turno.",
        higherLevels = "+1d8 de dano por nível do espaço acima do 1º."
    )
    else -> this
}

private fun extraStarterSpells(edition: String): List<LibrarySpell> {
    val srd = if (edition == "5.5e") "SRD 5.2.1, resumo mecânico em português" else "SRD 5.1, resumo mecânico em português"
    fun spell(
        id: String, name: String, level: Int, school: String, castingTime: String, range: String,
        components: String, duration: String, classes: String, description: String,
        area: String? = null, damage: String? = null, save: String? = null,
        attack: String? = null, rules: String? = null, upcast: String? = null,
        source: String = srd
    ) = LibrarySpell(
        id = id, name = name, level = level, school = school, castingTime = castingTime,
        range = range, components = components, duration = duration, classes = classes,
        description = description, source = source, areaOfEffect = area,
        damageOrHealing = damage, savingThrow = save, attack = attack,
        mechanics = rules, higherLevels = upcast
    )

    return if (edition == "5.5e") listOf(
        spell(
            "55-destruicao-divina", "Destruição Divina", 1, "Evocação",
            "1 ação bônus, imediatamente após acertar um alvo", "Pessoal", "V", "Instantânea",
            "Paladino", "Após acertar uma criatura com uma arma corpo a corpo ou um Golpe Desarmado, você canaliza energia radiante no ataque.",
            damage = "2d8 de dano radiante adicional; +1d8 se o alvo for um corruptor ou morto-vivo.",
            rules = "A magia é conjurada como ação bônus imediatamente após o acerto. Não exige concentração nem teste de resistência do alvo.",
            upcast = "+1d8 de dano radiante por nível do espaço acima do 1º."
        ),
        spell(
            "55-bola-fogo", "Bola de Fogo", 3, "Evocação", "1 ação", "45 m",
            "V, S, M (pequena bola de guano de morcego e enxofre)", "Instantânea",
            "Feiticeiro, Mago", "Um clarão explode no ponto escolhido e envolve a área em chamas.",
            area = "Esfera de 6 m de raio",
            damage = "8d6 de dano de fogo; metade em sucesso",
            save = "Destreza; falha: dano total. Sucesso: metade do dano.",
            rules = "O fogo contorna esquinas e incendeia objetos inflamáveis que não estejam sendo vestidos ou carregados.",
            upcast = "+1d6 de dano por nível do espaço acima do 3º."
        )
    ) else listOf(
        spell(
            "5e-acalmar-emocoes", "Acalmar Emoções", 2, "Encantamento", "1 ação", "18 m",
            "V, S", "Concentração, até 1 minuto", "Bardo, Clérigo",
            "Você espalha uma influência tranquilizadora sobre humanoides próximos, reduzindo a intensidade de sentimentos que alimentam conflitos. A magia pode conter temporariamente efeitos de medo ou encanto e também tornar criaturas hostis menos inclinadas à violência.",
            area = "Esfera de 6 m de raio",
            save = "Carisma; a criatura pode resistir ao efeito.",
            rules = "Escolha suprimir as condições Amedrontado e Enfeitiçado ou tornar os alvos indiferentes a criaturas hostis. A indiferença termina quando o alvo é atacado ou ferido, ou quando presencia seus aliados sendo feridos."
        ),
        spell(
            "5e-adivinhacao", "Adivinhação", 4, "Adivinhação", "1 ação (ou ritual)", "Pessoal",
            "V, S, M (incenso e oferenda de pelo menos 25 PO, consumidos)", "Instantânea", "Clérigo",
            "Você consulta uma divindade ou servo divino sobre um objetivo, evento ou atividade específica que ocorrerá nos próximos 7 dias.",
            rules = "O Mestre oferece uma resposta verdadeira, possivelmente breve ou enigmática. Cada conjuração adicional antes de terminar um descanso longo após a primeira tem uma chance cumulativa de 25% de não receber resposta."
        ),
        spell(
            "5e-ajuda", "Ajuda", 2, "Abjuração", "1 ação", "9 m",
            "V, S, M (pequena tira de tecido branco)", "8 horas", "Clérigo, Paladino",
            "Você fortalece até três criaturas com energia divina, ampliando sua vitalidade e sua capacidade de suportar ferimentos. A proteção aumenta os pontos de vida atuais e o limite máximo, ajudando os beneficiados a permanecerem em combate por mais tempo.",
            damage = "Os PV atuais e o máximo de PV de cada alvo aumentam em 5.",
            rules = "O aumento nos PV máximos permanece pela duração; os PV atuais também aumentam em 5 quando a magia é conjurada.",
            upcast = "+5 PV atuais e máximos por nível do espaço acima do 2º."
        ),
        spell(
            "5e-alarme", "Alarme", 1, "Abjuração", "1 minuto (ou ritual)", "9 m",
            "V, S, M (pequeno sino e fio de prata)", "8 horas", "Patrulheiro, Mago",
            "Você inscreve um aviso mágico em uma porta, janela ou pequena área. Quando uma criatura entra no espaço protegido ou toca nele, o encantamento desperta e alerta você, seja por um sinal sonoro ou diretamente em sua mente, conforme a forma escolhida.",
            area = "Área de até 6 m cúbicos",
            rules = "O alerta pode ser mental, quando você estiver a até 1,5 km, ou sonoro, como um sino audível a até 18 m. A magia é configurada para detectar criaturas de tamanho Miúdo ou maior."
        ),
        spell(
            "5e-aliado-planar", "Aliado Planar", 6, "Conjuração", "10 minutos", "18 m",
            "V, S", "Instantânea", "Clérigo",
            "Você pede auxílio a uma entidade de outro plano, como um celestial, corruptor ou elemental. Caso ela responda ao chamado, poderá prestar um serviço em troca de uma recompensa negociada, e a natureza da entidade influencia o tipo de ajuda que pode oferecer.",
            rules = "A entidade pode aceitar ou recusar. Se aceitar, negocia uma tarefa e pagamento; a magia não garante obediência gratuita nem define um preço fixo."
        ),
        spell(
            "5e-aljava-veloz", "Aljava Veloz", 5, "Transmutação", "1 ação bônus", "Toque",
            "V, S, M (aljava com munição)", "Concentração, até 1 minuto", "Patrulheiro",
            "Você transforma uma aljava em um foco mágico capaz de fornecer munição durante a duração. O encantamento facilita uma sequência de disparos, permitindo que um arqueiro mantenha a pressão sobre os inimigos sem depender apenas das flechas comuns que carregava inicialmente.",
            rules = "Em cada um dos seus turnos, você pode usar uma ação bônus para realizar dois ataques com uma arma que use munição da aljava. A munição criada desaparece quando a magia termina. A magia termina se a aljava deixar sua posse.",
            source = "Livro de referência enviado pelo usuário, resumo mecânico em português"
        ),
        spell(
            "5e-alterar-forma", "Alterar Forma", 9, "Transmutação", "1 ação", "Pessoal",
            "V, S, M (argola de jade valendo pelo menos 1.500 PO)", "Concentração, até 1 hora", "Druida, Mago",
            "Você remodela seu corpo para assumir a forma de outra criatura que já tenha observado, respeitando os limites de poder e transformação da magia. A nova aparência permite se misturar a outros seres e aproveitar características físicas adequadas à situação.",
            rules = "A forma escolhida não pode ser constructo nem morto-vivo. Você conserva tendência, valores de Inteligência, Sabedoria e Carisma e as proficiências indicadas pela magia; as estatísticas físicas passam a ser as da nova forma. Ao chegar a 0 PV, você retorna à forma normal e aplica as regras de dano excedente da magia."
        ),
        spell(
            "5e-alterar-se", "Alterar-se", 2, "Transmutação", "1 ação", "Pessoal",
            "V, S", "Concentração, até 1 hora", "Feiticeiro, Mago",
            "Você remodela temporariamente o próprio corpo e escolhe uma adaptação apropriada à situação. Pode desenvolver características para respirar e se mover na água, alterar a aparência externa ou manifestar armas naturais, mudando a forma de usar o corpo.",
            rules = "Escolha uma opção: Adaptação Aquática (respirar debaixo d'água e deslocamento de natação igual ao terrestre); Mudar Aparência (alterar aparência, voz e características físicas sem mudar tamanho); ou Armas Naturais (ataques desarmados mágicos que causam 1d6 + modificador de Força, com +1 nas jogadas de ataque e dano)."
        ),
        spell(
            "5e-amizade", "Amizade", 0, "Encantamento", "1 ação", "Pessoal",
            "S, M (pequena quantidade de maquiagem)", "Concentração, até 1 minuto", "Bardo, Feiticeiro, Bruxo, Mago",
            "Você influencia magicamente a disposição de uma criatura em relação a você, facilitando interações sociais e tentativas de persuasão. O efeito não cria obediência nem apaga lembranças: quando a magia termina, o alvo percebe que sua atitude foi alterada por encantamento.",
            rules = "Quando a magia termina, a criatura percebe que foi influenciada magicamente e pode se tornar hostil."
        ),
        spell(
            "5e-amizade-animal", "Amizade Animal", 1, "Encantamento", "1 ação", "9 m",
            "V, S, M (um punhado de comida)", "24 horas", "Druida, Patrulheiro",
            "Você direciona um encanto à mente de uma Besta que possa ver, tentando fazê-la enxergar você como uma presença amistosa. Uma criatura que não resista tende a baixar a guarda, mas continua sendo um animal independente, não um servo obrigado a cumprir ordens.",
            save = "Sabedoria; uma besta com Inteligência 4 ou superior não é afetada.",
            rules = "Se você ou seus companheiros ferirem a besta, a magia termina.",
            upcast = "Afeta uma besta adicional por nível do espaço acima do 1º."
        ),
        spell(
            "5e-ampliar-plantas", "Ampliar Plantas", 3, "Transmutação", "1 ação ou 8 horas", "45 m",
            "V, S", "Instantânea", "Bardo, Druida, Patrulheiro",
            "Você canaliza energia vital sobre a vegetação de uma região. As plantas podem crescer de maneira exuberante e dificultar a passagem, ou receber um impulso de fertilidade que melhora a produção agrícola, conforme a forma de conjuração escolhida.",
            area = "Uso de 1 ação: plantas em um raio de 30 m. Uso de 8 horas: região de até 800 m de raio.",
            rules = "Com 1 ação, plantas tornam a área difícil de atravessar: cada 1,5 m de deslocamento custa 6 m. Você pode excluir áreas. Com 8 horas, as plantas da região ficam enriquecidas por 1 ano e produzem o dobro da colheita normal."
        ),
        spell(
            "5e-ancora-planar", "Âncora Planar", 5, "Abjuração", "1 hora", "18 m",
            "V, S, M (joia de pelo menos 1.000 PO, consumida)", "24 horas", "Bardo, Clérigo, Druida, Mago",
            "Você tenta prender um celestial, corruptor, elemental ou fada que esteja dentro do alcance durante toda a conjuração.",
            save = "Carisma; falha: a criatura fica obrigada a servir durante a duração.",
            rules = "A criatura precisa estar presente durante a conjuração. O vínculo pode ser negociado e não é um serviço gratuito.",
            upcast = "A duração aumenta para 10 dias com espaço de 6º círculo, 30 dias com 7º, 180 dias com 8º e 1 ano e 1 dia com 9º."
        ),
        spell(
            "5e-andar-agua", "Andar na Água", 3, "Transmutação", "1 ação (ou ritual)", "9 m",
            "V, S, M (rolha)", "1 hora", "Clérigo, Druida, Patrulheiro, Feiticeiro",
            "Você concede a até dez criaturas voluntárias a capacidade de atravessar superfícies líquidas como se fossem sólidas.",
            rules = "A magia permite atravessar água, ácido, lama, neve, areia movediça e lava. O calor ou outros perigos da superfície ainda podem causar dano normalmente."
        ),
        spell(
            "5e-animar-mortos", "Animar Mortos", 3, "Necromancia", "1 minuto", "3 m",
            "V, S, M (gota de sangue, pedaço de carne e pilha de ossos)", "Instantânea", "Clérigo, Mago",
            "Você usa necromancia para reanimar ossos ou o cadáver de um humanoide, criando um esqueleto ou zumbi. A criatura recém-erguida segue suas instruções, mas manter o controle sobre mortos-vivos exige atenção e novas conjurações para renovar sua obediência.",
            rules = "A criatura fica sob seu controle por 24 horas. Você pode usar outra conjuração para reafirmar seu controle antes do fim da duração.",
            upcast = "Cada nível do espaço acima do 3º permite animar ou reafirmar o controle sobre dois mortos-vivos adicionais."
        ),
        spell(
            "5e-banquete-herois", "Banquete de Heróis", 6, "Conjuração", "10 minutos", "9 m",
            "V, S, M (tigela adornada com gemas de pelo menos 1.000 PO, consumida)", "Instantânea", "Clérigo, Druida",
            "Você faz surgir um banquete encantado cuja refeição concede benefícios extraordinários a quem dela participa. O alimento purifica o corpo e fortalece os convidados, preparando um grupo inteiro para enfrentar perigos físicos, mentais ou sobrenaturais.",
            rules = "Após comer, os participantes são curados de doenças e venenos, ficam imunes a veneno e à condição Amedrontado, têm vantagem em testes de resistência de Sabedoria e aumentam seus PV máximos em 2d10; recuperam a mesma quantidade de PV. Os benefícios duram 24 horas."
        ),
        spell(
            "5e-barreira-laminas", "Barreira de Lâminas", 6, "Evocação", "1 ação", "24 m",
            "V, S", "Concentração, até 10 minutos", "Clérigo",
            "Você invoca uma muralha de lâminas mágicas que giram em alta velocidade pelo espaço escolhido. A barreira transforma a área em um obstáculo perigoso, dificultando a passagem e ferindo criaturas que atravessem o turbilhão ou permaneçam dentro dele.",
            area = "Parede reta de até 30 m × 6 m × 1,5 m, ou anel de 6 m de diâmetro e 6 m de altura.",
            damage = "6d10 de dano cortante",
            save = "Destreza; falha: dano total. Sucesso: metade do dano.",
            rules = "Uma criatura faz o teste quando entra na área pela primeira vez em um turno ou começa seu turno nela."
        ),
        spell(
            "5e-bencao", "Bênção", 1, "Encantamento", "1 ação", "9 m",
            "V, S, M (aspersão de água benta)", "Concentração, até 1 minuto", "Clérigo, Paladino",
            "Você escolhe aliados e os envolve em uma bênção que acompanha suas ações durante a duração. A energia favorece seus ataques e fortalece suas resistências, oferecendo uma vantagem constante ao grupo enquanto enfrenta inimigos ou efeitos perigosos.",
            rules = "Sempre que um alvo fizer uma jogada de ataque ou teste de resistência, pode adicionar 1d4 ao resultado.",
            upcast = "Afeta uma criatura adicional por nível do espaço acima do 1º."
        ),
        spell(
            "5e-aura-magica-nystul", "Aura Mágica de Arcanista", 2, "Ilusão", "1 ação", "Toque",
            "V, S, M (pequeno quadrado de seda)", "24 horas", "Mago",
            "Você altera a aura mágica percebida de uma criatura ou objeto, ocultando sua natureza ou fazendo-o parecer mágico.",
            rules = "Aura Falsa: muda como efeitos de detecção percebem o alvo. Máscara: altera como magias e efeitos que detectam tipos de criatura ou alinhamento interpretam o alvo. Repetir a magia diariamente por 30 dias pode tornar o efeito permanente, conforme as regras da magia."
        ),
        spell(
            "5e-boca-encantada", "Boca Encantada", 2, "Ilusão", "1 minuto (ou ritual)", "9 m",
            "V, S, M (favo de mel e pó de jade de pelo menos 10 PO, consumidos)", "Até ser dissipada", "Bardo, Mago",
            "Você grava uma mensagem em um objeto e determina uma condição para que ela seja pronunciada. Quando o gatilho acontece, o objeto reproduz a fala e pode transmitir avisos, instruções ou uma mensagem preparada mesmo quando você não está presente.",
            rules = "A mensagem pode ter até 25 palavras, ser reproduzida em até 10 minutos e ser ouvida a até 9 m. Uma boca mágica aparece no objeto e fala com o mesmo volume da sua voz."
        ),
        spell(
            "5e-bola-fogo-controlavel", "Bola de Fogo Adiável", 7, "Evocação", "1 ação", "45 m",
            "V, S, M (pequena bola de guano de morcego e enxofre)", "Concentração, até 1 minuto", "Feiticeiro, Mago",
            "Você cria uma conta de fogo concentrado que permanece suspensa e acumula energia enquanto a magia continua. Em vez de explodir imediatamente, ela pode ser mantida sob controle para crescer em intensidade antes de ser detonada no momento escolhido.",
            area = "Esfera de 6 m de raio quando detonada",
            damage = "12d6 de dano de fogo na detonação; aumenta em 1d6 ao fim de cada turno completo em que não detonar.",
            save = "Destreza; falha: dano total. Sucesso: metade do dano.",
            rules = "A conta pode ser movida até 9 m com uma ação. Se for tocada ou atingida antes da detonação, a criatura envolvida faz o teste de resistência; a explosão incendeia objetos inflamáveis que não estejam sendo vestidos ou carregados."
        ),
        spell(
            "5e-sopro-de-dragao", "Sopro de Dragão", 2, "Transmutação",
            "1 ação bônus", "Toque", "V, S, M (uma pimenta picante)", "Concentração, até 1 minuto",
            "Feiticeiro, Mago",
            "Você toca uma criatura voluntária e a imbui com o poder de expelir energia mágica pela boca, se ela possuir uma. Escolha ácido, frio, fogo, elétrico ou veneno. Até a magia terminar, a criatura pode usar uma ação para exalar a energia escolhida em um cone de 4,5 m.",
            area = "Cone de 4,5 m, exalado pela criatura tocada",
            damage = "3d6 de dano do tipo escolhido: ácido, frio, fogo, elétrico ou veneno",
            save = "Destreza; metade do dano em sucesso.",
            rules = "Cada criatura no cone faz o teste de resistência de Destreza. A criatura tocada, e não o conjurador, usa sua ação para exalar a energia. A magia exige que o alvo possua boca para expelir o sopro.",
            upcast = "+1d6 de dano por nível do espaço acima do 2º.",
            source = "Xanathar's Guide to Everything (XGE)"
        )
    )
}


private fun nextBatchStarterSpells(edition: String): List<LibrarySpell> {
    val source = if (edition == "5.5e") "SRD 5.2.1, resumo mecânico em português"
        else "SRD 5.1, resumo mecânico em português"

    fun spell(
        id: String, name: String, level: Int, school: String, castingTime: String,
        range: String, components: String, duration: String, classes: String,
        description: String, area: String? = null, damage: String? = null,
        save: String? = null, attack: String? = null, rules: String? = null,
        upcast: String? = null
    ) = LibrarySpell(
        id = id, name = name, level = level, school = school, castingTime = castingTime,
        range = range, components = components, duration = duration, classes = classes,
        description = description, source = source, areaOfEffect = area,
        damageOrHealing = damage, savingThrow = save, attack = attack,
        mechanics = rules, higherLevels = upcast
    )

    return if (edition == "5.5e") listOf(
        spell(
            "55-aura-da-vida", "Aura da Vida", 4, "Abjuração", "1 ação", "Pessoal",
            "V", "Concentração, até 10 minutos", "Clérigo, Paladino",
            "Uma aura restauradora se expande a partir de você e envolve os aliados próximos em proteção contra energia necrótica. A presença dessa força dificulta que seus corpos sejam enfraquecidos por efeitos mortais e pode devolver um mínimo de vitalidade a quem chega ao limite da vida.",
            area = "Emanação de 9 m centrada em você",
            damage = "Você e aliados na aura recebem Resistência a dano necrótico; PV máximos não podem ser reduzidos. Aliado com 0 PV no início do turno recupera 1 PV.",
            rules = "Os benefícios se aplicam enquanto a criatura estiver dentro da aura."
        ),
        spell(
            "55-enfeiticar-monstro", "Enfeitiçar Monstro", 4, "Encantamento", "1 ação", "27 m",
            "V, S", "1 hora", "Bardo, Druida, Feiticeiro, Bruxo, Mago",
            "Você tenta envolver uma criatura que não seja humanoide em um encanto que altera sua disposição em relação a você. Caso não resista, ela passa a considerar você uma presença amistosa, abrindo espaço para diálogo ou para evitar um confronto.",
            save = "Sabedoria; a criatura tem vantagem no teste se você ou seus aliados estiverem lutando contra ela.",
            rules = "Em uma falha, o alvo fica Enfeitiçado por você durante a duração. Quando a magia termina, o alvo sabe que foi enfeitiçado.",
            upcast = "Você pode escolher uma criatura adicional por nível do espaço acima do 4º."
        ),
        spell(
            "55-golpe-enredador", "Golpe Enredador", 1, "Conjuração",
            "1 ação bônus, imediatamente após acertar uma criatura com uma arma", "Pessoal",
            "V", "Concentração, até 1 minuto", "Patrulheiro",
            "Depois de acertar uma criatura, você faz vinhas mágicas brotarem ao redor do alvo e se fecharem como amarras. As plantas prendem seus movimentos e transformam o golpe inicial em uma forma de controle, dificultando que o inimigo fuja ou alcance outra posição.",
            damage = "1d6 de dano perfurante no início de cada turno do alvo enquanto estiver Enredado.",
            save = "Força; criaturas Grandes ou maiores têm vantagem. Falha: condição Enredado.",
            rules = "O alvo ou uma criatura ao alcance pode usar uma ação para fazer Atletismo (Força) contra sua CD de magia. Em sucesso, a magia termina.",
            upcast = "+1d6 de dano por nível do espaço acima do 1º."
        ),
        spell(
            "55-faca-de-gelo", "Faca de Gelo", 1, "Conjuração", "1 ação", "18 m",
            "V, S, M (uma gota de água ou um pedaço de gelo)", "Instantânea",
            "Druida, Feiticeiro, Mago", "Você lança um fragmento de gelo encantado contra um alvo ou ponto no alcance. Ao chegar, a lâmina se rompe em estilhaços congelantes, espalhando frio ao redor do impacto e ameaçando também as criaturas que estiverem próximas do local atingido.",
            area = "Esfera de 1,5 m de raio centrada no ponto de impacto",
            damage = "1d10 perfurante no acerto; explosão causa 2d6 de dano de frio",
            save = "Destreza para evitar o dano de frio; metade em sucesso.",
            attack = "Ataque mágico à distância contra uma criatura ou objeto.",
            rules = "O fragmento explode após atingir o alvo ou errar, afetando criaturas próximas.",
            upcast = "+1d6 de dano de frio por nível do espaço acima do 1º."
        ),
        spell(
            "55-espinho-mental", "Espinho Mental", 2, "Adivinhação", "1 ação", "27 m",
            "V, S", "Concentração, até 1 hora", "Feiticeiro, Bruxo, Mago",
            "Você lança uma ponta de energia psíquica contra a mente de uma criatura. O impacto causa dano mental e estabelece uma ligação que permite acompanhar a localização do alvo, dificultando que ele desapareça de sua percepção enquanto o vínculo permanecer ativo.",
            damage = "3d8 de dano psíquico; metade em sucesso",
            save = "Sabedoria; falha: dano total e você conhece a localização do alvo enquanto ambos estiverem no mesmo plano.",
            rules = "O vínculo de localização permanece mesmo se o alvo ficar invisível, mas é bloqueado por cobertura total.",
            upcast = "+1d8 de dano por nível do espaço acima do 2º."
        ),
        spell(
            "55-forca-fantasmagorica", "Força Fantasmagórica", 2, "Ilusão", "1 ação", "18 m",
            "V, S, M (um pouco de lã)", "Concentração, até 1 minuto", "Bardo, Feiticeiro, Mago",
            "Você implanta uma ilusão diretamente na mente de uma criatura, criando uma experiência que apenas ela consegue perceber. A imagem pode envolver diferentes sentidos e parecer reagir ao ambiente, levando o alvo a interpretar um perigo imaginário como algo real.",
            area = "Fenômeno ilusório de até 3 m cúbicos",
            damage = "2d8 de dano psíquico por turno, quando a ilusão representa um perigo e o alvo está em sua área ou a até 1,5 m dela.",
            save = "Inteligência; em falha, o alvo acredita na ilusão.",
            rules = "A ilusão inclui som, temperatura e outros estímulos. O alvo pode usar a ação Estudar e passar em Investigação (Inteligência) contra sua CD de magia para reconhecer a ilusão e encerrar a magia."
        ),
        spell(
            "55-palavra-de-poder-curar", "Palavra de Poder: Curar", 9, "Encantamento", "1 ação", "18 m",
            "V", "Instantânea", "Bardo, Clérigo",
            "Você pronuncia uma palavra imbuída de energia restauradora e direciona seu poder a uma criatura visível. A vitalidade do alvo é completamente recomposta e a magia também remove condições debilitantes, permitindo que ele retorne à luta em pleno estado.",
            damage = "O alvo recupera todos os seus pontos de vida.",
            rules = "Também encerra as condições Enfeitiçado, Amedrontado, Paralisado, Envenenado e Atordoado. Se estiver Caído, pode usar sua Reação para se levantar."
        ),
        spell(
            "55-golpe-abrassador", "Golpe Abrasador", 1, "Evocação",
            "1 ação bônus, imediatamente após acertar com arma corpo a corpo ou Golpe Desarmado",
            "Pessoal", "V", "1 minuto", "Paladino",
            "Você envolve seu próximo golpe corpo a corpo em chamas mágicas. Quando o ataque acerta, o fogo adere ao alvo e continua queimando depois do impacto, exigindo que a criatura resista ao efeito para interromper a combustão sobrenatural.",
            damage = "1d6 de dano de fogo adicional no acerto e 1d6 de fogo no início de cada turno do alvo até a magia terminar.",
            save = "Constituição no final do dano contínuo; sucesso encerra a magia.",
            rules = "A magia termina antes se o alvo obtiver sucesso no teste de resistência.",
            upcast = "+1d6 em todo o dano por nível do espaço acima do 1º."
        ),
        spell(
            "55-explosao-feiticeira", "Explosão Feiticeira", 0, "Evocação", "1 ação", "36 m",
            "V, S", "Instantânea", "Feiticeiro",
            "Você concentra energia arcana instável e a dispara contra uma criatura ou objeto dentro do alcance. A descarga transforma o poder mágico reunido em um impacto ofensivo direto, permitindo que o conjurador atinja um alvo sem se aproximar dele.",
            damage = "1d8 de dano ácido, frio, fogo, elétrico, veneno, psíquico ou trovejante (à sua escolha).",
            attack = "Ataque mágico à distância.",
            rules = "Quando qualquer d8 mostrar 8, role outro d8 e some ao dano. O número máximo de dados adicionais é igual ao seu modificador de conjuração.",
            upcast = "Truque: 2d8 no nível 5, 3d8 no nível 11 e 4d8 no nível 17, antes dos dados extras por resultado 8."
        ),
        spell(
            "55-fagulha-estelar", "Fagulha Estelar", 0, "Evocação", "1 ação", "18 m",
            "V, S", "Instantânea", "Bardo, Druida",
            "Você cria uma centelha de energia estelar e a lança contra uma criatura ou objeto. A luz concentrada percorre o espaço até o alvo e libera sua força no impacto, manifestando uma pequena fração do poder celeste.",
            damage = "1d8 de dano radiante.",
            attack = "Ataque mágico à distância.",
            rules = "Em um acerto, o alvo emite Luz Fraca em um raio de 3 m e não pode se beneficiar da condição Invisível até o fim do seu próximo turno.",
            upcast = "O dano aumenta para 2d8 no nível 5, 3d8 no nível 11 e 4d8 no nível 17."
        ),
        spell(
            "55-invocar-dragao", "Invocar Dragão", 5, "Conjuração", "1 ação", "9 m",
            "V, S, M (objeto com imagem de dragão valendo pelo menos 500 PO)", "Concentração, até 1 hora",
            "Mago", "Você chama um espírito dracônico e lhe concede uma forma física temporária. A criatura aparece para lutar ao seu lado, trazendo a presença e a energia elemental de um dragão para o campo de batalha enquanto a magia sustenta sua manifestação.",
            damage = "O espírito causa dano do tipo escolhido entre ácido, frio, fogo, elétrico ou veneno, conforme seu bloco de estatísticas.",
            rules = "O espírito aparece em um espaço desocupado dentro do alcance, obedece seus comandos verbais e age na iniciativa imediatamente depois de você. O poder do espírito melhora com o nível do espaço usado."
        ),
        spell(
            "55-tsunami", "Tsunami", 8, "Conjuração", "1 minuto", "90 m",
            "V, S, M (uma gota de água)", "Concentração, até 6 rodadas", "Druida",
            "Você ergue uma muralha colossal de água que avança sobre a região escolhida. A massa líquida atravessa o campo, ameaça criaturas em sua trajetória e transforma o terreno ao redor, criando uma força móvel capaz de dominar uma área extensa.",
            area = "Parede de até 90 m de comprimento, 90 m de altura e 15 m de espessura",
            damage = "6d10 de dano de concussão no primeiro impacto; o dano diminui em 1d10 a cada rodada seguinte.",
            save = "Força para resistir ao impacto e ser arrastado pela onda.",
            rules = "A parede se move para longe de você no início dos seus turnos, carregando criaturas em seu interior. Criaturas que falham no teste são arrastadas; as regras de movimento e dano da parede se aplicam a cada rodada."
        ),
        spell(
            "55-esfera-vitriol", "Esfera Vitriólica", 4, "Evocação", "1 ação", "45 m",
            "V, S, M (uma gota de bile)", "Instantânea", "Feiticeiro, Mago",
            "Você cria uma esfera de ácido concentrado e a arremessa até o ponto escolhido. Ao atingir o destino, ela se rompe e espalha substância corrosiva pela área, ferindo criaturas próximas e deixando a energia química da magia agir após o impacto.",
            area = "Esfera de 6 m de raio",
            damage = "10d4 de dano ácido na falha e mais 5d4 no final do próximo turno do alvo.",
            save = "Destreza; falha: dano total e dano posterior. Sucesso: metade do dano inicial.",
            rules = "A explosão afeta todas as criaturas na área.",
            upcast = "+2d4 de dano inicial por nível do espaço acima do 4º."
        ),
        spell(
            "55-maos-flamejantes", "Mãos Flamejantes", 1, "Evocação", "1 ação", "Pessoal",
            "V, S", "Instantânea", "Feiticeiro, Mago",
            "Você une as mãos e libera uma onda de chamas em formato de cone diante de si. O fogo se espalha rapidamente e atinge várias criaturas na trajetória, podendo também incendiar materiais combustíveis que estejam expostos.",
            area = "Cone de 4,5 m",
            damage = "3d6 de dano de fogo",
            save = "Destreza; metade do dano em sucesso.",
            rules = "Objetos inflamáveis na área que não estejam sendo vestidos ou carregados podem pegar fogo.",
            upcast = "+1d6 de dano por nível do espaço acima do 1º."
        ),
        spell(
            "55-enfeiticar-pessoa", "Enfeitiçar Pessoa", 1, "Encantamento", "1 ação", "9 m",
            "V, S", "1 hora", "Bardo, Druida, Feiticeiro, Bruxo, Mago",
            "Você direciona um encanto a um humanoide que possa ver e tenta alterar a forma como ele percebe você. Caso não resista, o alvo passa a tratar o conjurador de maneira amistosa, facilitando conversas e aproximações sem apagar sua personalidade.",
            save = "Sabedoria; o alvo tem vantagem no teste se você ou seus aliados estiverem lutando contra ele.",
            rules = "Em uma falha, o humanoide fica Enfeitiçado por você. Quando a magia termina, o alvo sabe que foi enfeitiçado.",
            upcast = "Você pode escolher um humanoide adicional por nível do espaço acima do 1º."
        ),
        spell(
            "55-misseis-magicos", "Mísseis Mágicos", 1, "Evocação", "1 ação", "36 m",
            "V, S", "Instantânea", "Feiticeiro, Mago",
            "Você cria dardos de força luminosa e escolhe as criaturas que serão atingidas. Os projéteis encontram seus alvos sem depender de uma jogada de ataque, oferecendo uma ofensiva confiável contra inimigos que seriam difíceis de acertar por meios comuns.",
            damage = "Cada dardo causa 1d4 + 1 de dano de força; três dardos no espaço de 1º círculo.",
            rules = "Os dardos atingem simultaneamente e podem ser divididos entre vários alvos. Não exigem jogada de ataque nem teste de resistência.",
            upcast = "+1 dardo por nível do espaço acima do 1º."
        ),
        spell(
            "55-onda-trovejante", "Onda Trovejante", 1, "Evocação", "1 ação", "Pessoal",
            "V, S", "Instantânea", "Bardo, Druida, Feiticeiro, Mago",
            "Você libera uma explosão de energia trovejante que parte de seu corpo e se espalha ao redor. O estrondo atinge criaturas próximas e pode empurrá-las para longe, abrindo espaço quando você está cercado ou precisa romper uma linha de adversários.",
            area = "Cubo de 4,5 m originado em você",
            damage = "2d8 de dano trovejante",
            save = "Constituição; falha: dano total e empurrão de 3 m. Sucesso: metade do dano sem empurrão.",
            rules = "O estrondo pode ser ouvido a até 90 m.",
            upcast = "+1d8 de dano por nível do espaço acima do 1º."
        ),
        spell(
            "55-passo-nebuloso", "Passo Nebuloso", 2, "Conjuração", "1 ação bônus", "Pessoal",
            "V", "Instantânea", "Feiticeiro, Bruxo, Mago",
            "Você é envolvido por uma nuvem breve de névoa prateada e desaparece do local onde estava. Em seguida, reaparece em outro ponto visível, dobrando o espaço por um instante para escapar de ameaças, atravessar obstáculos ou alcançar uma posição estratégica.",
            area = "Teleporte de até 9 m para um espaço desocupado que você possa ver.",
            rules = "O destino precisa estar visível e desocupado."
        ),
        spell(
            "55-teia", "Teia", 2, "Conjuração", "1 ação", "18 m",
            "V, S, M (um pedaço de teia de aranha)", "Concentração, até 1 hora", "Feiticeiro, Mago",
            "Você lança fios mágicos que se espalham e formam uma massa espessa de teias pegajosas. A região se torna difícil de atravessar e pode prender criaturas que não consigam escapar, criando uma barreira de contenção que também pode ser destruída ou incendiada.",
            area = "Cubo de 6 m",
            save = "Destreza para evitar ficar Enredado; a criatura pode usar uma ação e teste de Força para escapar.",
            rules = "A área é Terreno Difícil e levemente obscurecida. As teias precisam estar ancoradas ou empilhadas; são inflamáveis."
        ),
        spell(
            "55-relampago", "Relâmpago", 3, "Evocação", "1 ação", "Pessoal",
            "V, S, M (pele e um bastão de vidro)", "Instantânea", "Feiticeiro, Mago",
            "Você reúne eletricidade em seu corpo e a libera em uma linha reta de energia que corta o espaço à sua frente. O raio atravessa a trajetória escolhida, atingindo criaturas alinhadas e podendo incendiar objetos combustíveis expostos à descarga.",
            area = "Linha de 30 m de comprimento e 1,5 m de largura",
            damage = "8d6 de dano elétrico",
            save = "Destreza; metade do dano em sucesso.",
            rules = "O raio incendeia objetos inflamáveis que não estejam sendo vestidos ou carregados.",
            upcast = "+1d6 de dano por nível do espaço acima do 3º."
        ),
        spell(
            "55-voo", "Voo", 3, "Transmutação", "1 ação", "Toque",
            "V, S, M (uma pena de asa)", "Concentração, até 10 minutos",
            "Feiticeiro, Bruxo, Mago", "Você toca uma criatura voluntária e concede a ela deslocamento de voo durante a duração da magia. O alvo pode atravessar obstáculos pelo ar, alcançar posições elevadas e escapar de ameaças terrestres, desde que consiga manter o efeito ativo.",
            damage = "O alvo recebe deslocamento de voo de 18 m.",
            rules = "Quando a magia termina, o alvo cai se ainda estiver no ar.",
            upcast = "Você pode escolher uma criatura adicional por nível do espaço acima do 3º."
        )
    ) else listOf(
        spell(
            "5e-flecha-acida", "Flecha Ácida", 2, "Evocação", "1 ação", "27 m",
            "V, S, M (folha de ruibarbo em pó e estômago de víbora)", "Instantânea",
            "Druida, Mago", "Você conjura uma flecha de ácido esverdeado e a dispara contra um inimigo distante. O projétil corrói o alvo no impacto e deixa uma substância corrosiva que continua agindo depois do disparo inicial, prolongando o perigo da magia.",
            damage = "4d4 de dano ácido imediato e 2d4 no final do próximo turno do alvo; em erro, metade do dano inicial.",
            attack = "Ataque mágico à distância.",
            rules = "Em um erro, não há dano posterior.",
            upcast = "+1d4 no dano inicial e posterior por nível do espaço acima do 2º."
        ),
        spell(
            "5e-respingos-acidos", "Borrifo Ácido", 0, "Conjuração", "1 ação", "18 m",
            "V, S", "Instantânea", "Feiticeiro, Mago",
            "Você lança uma bolha de ácido contra uma ou duas criaturas que possa ver no alcance. Se escolher duas criaturas, elas devem estar a até 1,5 m uma da outra.",
            area = "Uma ou duas criaturas; se escolher duas, devem estar a até 1,5 m uma da outra.",
            damage = "1d6 de dano ácido por alvo",
            save = "Destreza; cada alvo faz seu próprio teste e sofre o dano em falha.",
            rules = "A magia não exige jogada de ataque. Escolha uma criatura visível no alcance ou duas criaturas visíveis que estejam a até 1,5 m uma da outra. Cada alvo escolhido realiza seu próprio teste de resistência de Destreza; em falha, sofre 1d6 de dano ácido.",
            upcast = "Truque: 2d6 no nível 5, 3d6 no nível 11 e 4d6 no nível 17."
        ),
        spell(
            "5e-desventura", "Perdição", 1, "Encantamento", "1 ação", "9 m",
            "V, S, M (uma gota de sangue)", "Concentração, até 1 minuto", "Bardo, Clérigo",
            "Você marca até três criaturas com uma influência de azar. A magia perturba a sorte dos alvos e dificulta seus ataques e resistências, fazendo com que decisões simples se tornem menos confiáveis enquanto a maldição permanecer ativa.",
            save = "Carisma; falha: o alvo subtrai 1d4 de suas jogadas de ataque e testes de resistência.",
            rules = "A penalidade se aplica a cada jogada de ataque ou teste de resistência até a magia terminar.",
            upcast = "Afeta uma criatura adicional por nível do espaço acima do 1º."
        ),
        spell(
            "5e-maos-flamejantes", "Mãos Flamejantes", 1, "Evocação", "1 ação", "Pessoal",
            "V, S", "Instantânea", "Feiticeiro, Mago", "Você une as mãos e libera uma explosão de chamas em formato de cone. O fogo avança diante de você e atinge criaturas próximas, podendo incendiar objetos combustíveis que não estejam protegidos ou sendo carregados.",
            area = "Cone de 4,5 m", damage = "3d6 de dano de fogo",
            save = "Destreza; metade do dano em sucesso.",
            rules = "Objetos inflamáveis na área que não estejam sendo vestidos ou carregados podem pegar fogo.",
            upcast = "+1d6 de dano por nível do espaço acima do 1º."
        ),
        spell(
            "5e-enfeiticar-pessoa", "Enfeitiçar Pessoa", 1, "Encantamento", "1 ação", "9 m",
            "V, S", "1 hora", "Bardo, Druida, Feiticeiro, Bruxo, Mago",
            "Você lança um encanto sobre um humanoide que possa ver, tentando fazê-lo enxergar você como alguém confiável. Se a criatura falhar em resistir, sua atitude se torna temporariamente amistosa, embora a magia não apague memórias nem crie lealdade verdadeira.",
            save = "Sabedoria; o alvo tem vantagem no teste se você ou seus aliados estiverem lutando contra ele.",
            rules = "Em uma falha, o humanoide fica Enfeitiçado por você. Quando a magia termina, o alvo sabe que foi enfeitiçado.",
            upcast = "Afeta um humanoide adicional por nível do espaço acima do 1º."
        ),
        spell(
            "5e-comando", "Comando", 1, "Encantamento", "1 ação", "18 m",
            "V", "1 rodada", "Clérigo, Paladino",
            "Você pronuncia uma ordem de uma palavra para uma criatura que possa ver no alcance. O alvo deve ser bem-sucedido em uma salvaguarda de Sabedoria ou seguirá o comando no próximo turno.",
            save = "Sabedoria; em falha, o alvo segue a ordem no próximo turno.",
            rules = "A magia não afeta Mortos-vivos, criaturas que não entendam o idioma do conjurador ou alvos para os quais a ordem seja diretamente nociva. Você pode dar uma ordem diferente dos exemplos; nesse caso, o Mestre determina o comportamento do alvo. Se ele não puder cumprir a ordem, a magia termina. Exemplos: Aproximar-se (move-se pela rota mais curta e direta até você, encerrando o turno ao chegar a 1,5 m); Largar (solta o que estiver segurando e encerra o turno); Fugir (usa o turno para se afastar pelo meio mais rápido disponível); Prostrar-se (fica Caído e encerra o turno); Parar (não se move nem realiza ações. Uma criatura voadora permanece no ar se conseguir; se precisar se mover para continuar voando, percorre apenas a distância mínima necessária).",
            upcast = "Afeta uma criatura adicional por nível do espaço acima do 1º; as criaturas devem estar a até 9 m umas das outras quando escolhidas."
        ),
        spell(
            "5e-fogo-das-fadas", "Fogo das Fadas", 1, "Evocação", "1 ação", "18 m",
            "V", "Concentração, até 1 minuto", "Bardo, Druida",
            "Você cobre a área escolhida com luzes coloridas que delineiam criaturas e objetos. Os alvos que não resistirem passam a emitir brilho, tornando mais difícil esconder sua posição e permitindo que aliados os localizem e ataquem com maior precisão.",
            area = "Cubo de 6 m",
            save = "Destreza; falha: o alvo fica delineado por luz e não se beneficia de Invisibilidade.",
            rules = "Ataques contra uma criatura delineada têm vantagem se o atacante puder vê-la."
        ),
        spell(
            "5e-palavra-curativa", "Palavra Curativa", 1, "Evocação", "1 ação bônus", "18 m",
            "V", "Instantânea", "Bardo, Clérigo, Druida",
            "Você profere uma palavra de poder restaurador e alcança uma criatura ferida à distância. A energia devolve parte de sua vitalidade sem exigir contato físico, permitindo socorrer um aliado enquanto você permanece em movimento ou mantém distância do perigo.",
            damage = "Cura 1d4 + seu modificador de conjuração.",
            rules = "Não afeta mortos-vivos nem constructos.",
            upcast = "+1d4 de cura por nível do espaço acima do 1º."
        ),
        spell(
            "5e-heroismo", "Heroísmo", 1, "Encantamento", "1 ação", "Toque",
            "V, S", "Concentração, até 1 minuto", "Bardo, Paladino",
            "Você inspira uma criatura voluntária com coragem sobrenatural e a protege contra o medo. Enquanto a magia permanece, a determinação do alvo é renovada continuamente, concedendo-lhe uma reserva de vitalidade temporária no início de cada turno.",
            damage = "Ganha pontos de vida temporários iguais ao seu modificador de conjuração no início de cada turno.",
            rules = "O alvo fica imune à condição Amedrontado enquanto a magia durar.",
            upcast = "Afeta uma criatura adicional por nível do espaço acima do 1º."
        ),
        spell(
            "5e-onda-trovejante", "Onda Trovejante", 1, "Evocação", "1 ação", "Pessoal",
            "V, S", "Instantânea", "Bardo, Druida, Feiticeiro, Mago",
            "Você libera uma explosão de energia trovejante que parte de seu corpo e se espalha ao redor. O estrondo atinge criaturas próximas e pode afastá-las, abrindo espaço quando você está cercado ou precisa romper uma linha de adversários.",
            area = "Cubo de 4,5 m originado em você", damage = "2d8 de dano trovejante",
            save = "Constituição; falha: dano total e empurrão de 3 m. Sucesso: metade sem empurrão.",
            rules = "O estrondo pode ser ouvido a até 90 m.",
            upcast = "+1d8 de dano por nível do espaço acima do 1º."
        ),
        spell(
            "5e-cegueira-surdez", "Cegueira/Surdez", 2, "Necromancia", "1 ação", "9 m",
            "V", "1 minuto", "Bardo, Clérigo, Feiticeiro, Mago",
            "Você atinge os sentidos de uma criatura com uma perturbação necromântica e escolhe prejudicar sua visão ou audição. A condição pode comprometer a percepção do alvo e dificultar sua participação no combate, mas ele pode resistir novamente para encerrar o efeito.",
            save = "Constituição; falha: o alvo fica Cego ou Surdo (à sua escolha).",
            rules = "O alvo repete o teste de resistência ao final de cada um de seus turnos.",
            upcast = "Afeta uma criatura adicional por nível do espaço acima do 2º."
        ),
        spell(
            "5e-detectar-pensamentos", "Detectar Pensamentos", 2, "Adivinhação", "1 ação", "Pessoal",
            "V, S, M (uma moeda de cobre)", "Concentração, até 1 minuto",
            "Bardo, Feiticeiro, Mago", "Você abre sua percepção para captar os pensamentos superficiais das criaturas próximas. Ao concentrar a magia em uma mente específica, pode sondar mais profundamente e descobrir informações que talvez não fossem reveladas em uma conversa comum.",
            area = "Raio de 9 m centrado em você",
            save = "Sabedoria para resistir à sondagem profunda.",
            rules = "Pensamentos superficiais podem ser lidos sem teste. A sondagem revela raciocínio, estado emocional e algo que domine a mente do alvo; o alvo percebe a sondagem e pode encerrar o efeito."
        ),
        spell(
            "5e-aquecer-metal", "Aquecer Metal", 2, "Transmutação", "1 ação", "18 m",
            "V, S, M (um pedaço de ferro e uma chama)", "Concentração, até 1 minuto",
            "Bardo, Druida", "Você escolhe um objeto metálico manufaturado que possa ver e faz o metal atingir uma temperatura incandescente. A magia é especialmente perigosa contra criaturas que vestem armaduras ou seguram armas metálicas, pois o calor pode obrigá-las a largar o objeto.",
            damage = "2d8 de dano de fogo ao alvo que esteja segurando ou vestindo o objeto.",
            save = "Constituição para evitar desvantagem em jogadas de ataque e testes de habilidade até o início do próximo turno do conjurador.",
            rules = "O alvo pode largar o objeto, se puder. Você pode usar uma ação bônus em turnos posteriores para causar o dano novamente.",
            upcast = "+1d8 de dano por nível do espaço acima do 2º."
        ),
        spell(
            "5e-imobilizar-pessoa", "Imobilizar Pessoa", 2, "Encantamento", "1 ação", "18 m",
            "V, S, M (uma pequena peça reta de ferro)", "Concentração, até 1 minuto",
            "Bardo, Clérigo, Druida, Feiticeiro, Bruxo, Mago",
            "Você tenta paralisar um Humanoide que possa ver, interrompendo o controle de seus músculos e movimentos. Um alvo que falhe na resistência fica incapaz de se mover e se torna vulnerável a ataques próximos, mas pode repetir o teste para romper o efeito.",
            save = "Sabedoria; falha: condição Paralisado.",
            rules = "O alvo repete o teste de resistência ao final de cada um de seus turnos.",
            upcast = "Afeta um humanoide adicional por nível do espaço acima do 2º."
        ),
        spell(
            "5e-passo-nebuloso", "Passo Nebuloso", 2, "Conjuração", "1 ação bônus", "Pessoal",
            "V", "Instantânea", "Feiticeiro, Bruxo, Mago",
            "Você se envolve em uma nuvem breve de névoa prateada e desaparece do local onde estava. No mesmo instante, reaparece em outro ponto visível, usando uma dobra curta do espaço para escapar de ameaças ou alcançar uma posição estratégica.",
            area = "Teleporte de até 9 m para um espaço desocupado que você possa ver.",
            rules = "O destino precisa estar visível e desocupado."
        ),
        spell(
            "5e-raios-escaldantes", "Raio Escaldante", 2, "Evocação", "1 ação", "36 m",
            "V, S", "Instantânea", "Feiticeiro, Mago",
            "Você dispara vários raios flamejantes e distribui os disparos entre um ou mais alvos dentro do alcance. Pode concentrar todos os feixes em um único inimigo ou dividir a ofensiva entre adversários diferentes conforme a situação do combate.",
            damage = "Cada raio causa 2d6 de dano de fogo.",
            attack = "Três ataques mágicos à distância, um por raio.",
            rules = "Os raios podem atingir um mesmo alvo ou vários alvos.",
            upcast = "+1 raio por nível do espaço acima do 2º."
        ),
        spell(
            "5e-estilhacar", "Estilhaçar", 2, "Evocação", "1 ação", "18 m",
            "V, S, M (uma lasca de mica)", "Instantânea", "Bardo, Feiticeiro, Bruxo, Mago",
            "Você produz um ruído estridente que se transforma em uma explosão de energia sonora no ponto escolhido. O impacto reverbera pela área, ferindo criaturas e podendo danificar objetos feitos de materiais frágeis ou submetidos a vibrações intensas.",
            area = "Esfera de 3 m de raio",
            damage = "3d8 de dano trovejante",
            save = "Constituição; metade do dano em sucesso.",
            rules = "Criaturas feitas de material inorgânico têm desvantagem no teste. Objetos não mágicos na área também sofrem dano.",
            upcast = "+1d8 de dano por nível do espaço acima do 2º."
        ),
        spell(
            "5e-contramagica", "Contramágica", 3, "Abjuração", "1 reação, ao ver uma criatura conjurando magia", "18 m",
            "S", "Instantânea", "Feiticeiro, Bruxo, Mago",
            "Você reage ao perceber uma criatura conjurando uma magia e tenta interromper o processo antes que o efeito se complete. Sua energia arcana colide com a conjuração adversária e pode cancelar a ameaça ainda em formação, antes que ela alcance seus alvos.",
            save = "Teste de habilidade usando seu modificador de conjuração contra CD 10 + o círculo da magia, se ela for de 4º círculo ou superior.",
            rules = "Magias de 3º círculo ou inferior são interrompidas automaticamente. Em sucesso no teste, uma magia de círculo superior também é interrompida."
        ),
        spell(
            "5e-dissipar-magia", "Dissipar Magia", 3, "Abjuração", "1 ação", "36 m",
            "V, S", "Instantânea", "Bardo, Clérigo, Druida, Paladino, Patrulheiro, Feiticeiro, Bruxo, Mago",
            "Você direciona sua energia a uma criatura, objeto ou efeito para desfazer as magias que o estão afetando. Encantamentos menos poderosos terminam imediatamente; efeitos mais intensos exigem que você supere a força mágica que os mantém ativos.",
            rules = "Magias de 3º círculo ou inferior terminam automaticamente. Para cada magia de círculo superior, faça um teste de habilidade de conjuração contra CD 10 + o círculo da magia.",
            upcast = "Magias em andamento de círculo igual ou inferior ao espaço usado terminam automaticamente."
        ),
        spell(
            "5e-voo", "Voo", 3, "Transmutação", "1 ação", "Toque",
            "V, S, M (uma pena de asa)", "Concentração, até 10 minutos",
            "Feiticeiro, Bruxo, Mago", "Você toca uma criatura voluntária e concede a ela a capacidade de voar durante a duração. O alvo pode atravessar obstáculos terrestres, alcançar posições elevadas e escapar de ameaças pelo ar, desde que consiga manter o efeito ativo.",
            damage = "O alvo recebe deslocamento de voo de 18 m.",
            rules = "Quando a magia termina, o alvo cai se ainda estiver no ar.",
            upcast = "Afeta uma criatura adicional por nível do espaço acima do 3º."
        ),
        spell(
            "5e-aceleracao", "Aceleração", 3, "Transmutação", "1 ação", "9 m",
            "V, S, M (uma lasca de raiz de alcaçuz)", "Concentração, até 1 minuto",
            "Feiticeiro, Mago", "Você envolve uma criatura voluntária em energia temporal que acelera seus movimentos e reflexos. O alvo se desloca com velocidade extraordinária e recebe novas possibilidades de ação, mas sofre um período de lentidão quando a magia termina.",
            rules = "O alvo recebe o dobro do deslocamento, +2 na CA, vantagem em testes de resistência de Destreza e uma ação adicional por turno, limitada a Ataque (um ataque com arma), Disparada, Desengajar, Esconder-se ou Usar Objeto. Quando a magia termina, o alvo não pode se mover nem realizar ações até o fim do próximo turno.",
            upcast = "Afeta uma criatura adicional por nível do espaço acima do 3º."
        ),
        spell(
            "5e-relampago", "Relâmpago", 3, "Evocação", "1 ação", "Pessoal",
            "V, S, M (pele e bastão de vidro)", "Instantânea", "Feiticeiro, Mago",
            "Você reúne eletricidade e a libera em uma linha reta de energia que corta o espaço à sua frente. O raio percorre toda a trajetória escolhida, atingindo criaturas alinhadas e podendo incendiar objetos combustíveis expostos à descarga.",
            area = "Linha de 30 m de comprimento e 1,5 m de largura",
            damage = "8d6 de dano elétrico",
            save = "Destreza; metade do dano em sucesso.",
            rules = "O raio incendeia objetos inflamáveis na área que não estejam sendo vestidos ou carregados.",
            upcast = "+1d6 de dano por nível do espaço acima do 3º."
        ),
        spell(
            "5e-cone-de-frio", "Cone de Frio", 5, "Evocação", "1 ação", "Pessoal",
            "V, S, M (um pequeno cone de vidro ou cristal)", "Instantânea",
            "Druida, Feiticeiro, Mago", "Você reúne frio sobrenatural e o libera em uma explosão cônica diante de si. O ar congela ao avançar, envolvendo as criaturas na trajetória em uma onda de gelo intenso e podendo deixar superfícies cobertas por uma camada congelada.",
            area = "Cone de 18 m",
            damage = "8d8 de dano de frio",
            save = "Constituição; metade do dano em sucesso.",
            rules = "Líquidos não mágicos na área que não estejam sendo carregados ou vestidos congelam.",
            upcast = "+1d8 de dano por nível do espaço acima do 5º."
        )
    )
}


private fun additionalBatchStarterSpells(edition: String): List<LibrarySpell> {
    val source = if (edition == "5.5e") "SRD 5.2.1, resumo mecânico em português" else "SRD 5.1, resumo mecânico em português"
    fun s(id:String,n:String,l:Int,sc:String,t:String,r:String,c:String,d:String,cl:String,desc:String,
          area:String?=null,dm:String?=null,sv:String?=null,at:String?=null,fx:String?=null,up:String?=null)=LibrarySpell(
        id=id,name=n,level=l,school=sc,castingTime=t,range=r,components=c,duration=d,classes=cl,
        description=desc,source=source,areaOfEffect=area,damageOrHealing=dm,savingThrow=sv,
        attack=at,mechanics=fx,higherLevels=up
    )
    return if(edition=="5.5e") listOf(
        s("55-flecha-acida","Flecha Ácida",2,"Evocação","1 ação","27 m","V, S, M (pó de folha de ruibarbo)","Instantânea","Mago","Você conjura uma flecha verde de ácido e a dispara contra uma criatura distante. O projétil corrói o alvo no impacto e deixa uma substância corrosiva que continua agindo por alguns instantes, fazendo com que a magia possa ferir mesmo depois do primeiro acerto.",dm="4d4 de ácido imediato e 2d4 no final do próximo turno; em erro, metade do dano inicial.",at="Ataque mágico à distância.",fx="Em um acerto, o alvo sofre 4d4 de dano ácido e mais 2d4 no final do próximo turno dele. Em um erro, sofre apenas metade do dano inicial e não sofre o dano posterior.",up="+1d4 no dano inicial e posterior por nível acima do 2º."),
        s("55-mensageiro-animal","Mensageiro Animal",2,"Encantamento","1 ação ou ritual","9 m","V, S, M (um pouco de comida)","24 horas","Bardo, Druida, Patrulheiro","Você escolhe uma Besta Miúda que possa ver no alcance e tenta enviá-la como mensageira a um local que já tenha visitado.",area="Uma Besta Miúda visível a até 9 m.",sv="Carisma; em falha, a Besta tenta cumprir a tarefa. Se o ND dela não for 0, é automaticamente bem-sucedida no teste.",fx="Você indica um local que já visitou e descreve o destinatário de modo geral, além de transmitir uma mensagem de até 25 palavras. A Besta viaja durante a duração, percorrendo cerca de 40 km por dia, ou 80 km por dia se puder voar. Ao chegar, entrega a mensagem imitando sua comunicação. Se não alcançar o destino antes do fim da magia, a mensagem se perde e a Besta retorna ao local da conjuração.",up="A duração aumenta em 48 horas por nível acima do 2º."),
        s("55-escuridao","Escuridão",2,"Evocação","1 ação","18 m","V, M (pele de morcego e um pedaço de carvão)","Concentração, até 10 minutos","Feiticeiro, Bruxo, Mago","Você cria escuridão mágica a partir de um ponto dentro do alcance ou de um objeto que não esteja sendo vestido ou carregado.",area="Esfera de 4,5 m de raio ou Emanação de 4,5 m a partir do objeto escolhido.",fx="Visão no Escuro não atravessa a escuridão e luz não mágica não a ilumina. Ao conjurar sobre um objeto, a escuridão preenche a Emanação originada nele; cobrir o objeto com algo opaco, como uma tigela ou elmo, bloqueia a escuridão. Se a área se sobrepuser à Luz Plena ou Penumbra criada por magia de 2º círculo ou inferior, essa outra magia é dissipada."),
        s("55-visao-no-escuro","Visão no Escuro",2,"Transmutação","1 ação","Toque","V, S, M (uma cenoura seca)","8 horas","Druida, Patrulheiro, Feiticeiro, Mago","Você toca uma criatura voluntária, concedendo-lhe a capacidade de enxergar na escuridão.",fx="O alvo recebe Visão no Escuro com alcance de 45 m durante a duração."),
        s("55-luz-do-dia","Luz do Dia",3,"Evocação","1 ação","18 m","V, S","1 hora","Clérigo, Druida, Paladino, Patrulheiro, Feiticeiro","Você faz a luz solar se espalhar a partir de um ponto dentro do alcance ou de um objeto que não esteja sendo vestido ou carregado.",area="Esfera de 18 m de raio ou Emanação de 18 m a partir do objeto escolhido; penumbra por mais 18 m.",fx="A área produz Luz Plena equivalente à luz solar. Ao conjurar sobre um objeto, a luz preenche a Emanação originada nele; cobrir o objeto com algo opaco, como uma tigela ou elmo, bloqueia a luz. Se a área se sobrepuser à Escuridão criada por magia de 3º círculo ou inferior, essa outra magia é dissipada."),
        s("55-porta-dimensional","Porta Dimensional",4,"Conjuração","1 ação","150 m","V","Instantânea","Bardo, Feiticeiro, Bruxo, Mago","Você dobra o espaço e transporta a si mesmo, junto com criaturas voluntárias próximas, para outro ponto que consiga visualizar ou descrever. O deslocamento ignora o caminho físico entre origem e destino, permitindo escapar de barreiras ou cruzar grandes distâncias num instante.",fx="Pode levar uma criatura voluntária de seu tamanho ou menor a até 1,5 m. Se chegar a espaço ocupado, ambos sofrem 4d6 de dano de força e o teleporte falha."),
        s("55-disfarcar-se","Disfarçar-se",1,"Ilusão","1 ação","Pessoal","V, S","1 hora","Bardo, Feiticeiro, Mago","Você altera magicamente sua aparência e a forma como suas roupas, armadura, armas e pertences são percebidos. A transformação permite assumir outro visual para se infiltrar ou confundir observadores, embora não mude sua estrutura física nem suas capacidades.",fx="A ilusão não muda seu corpo físico. Uma criatura pode usar uma ação para examiná-la e fazer Investigação contra sua CD de magia; em sucesso, percebe a ilusão."),
        s("55-emaranhar","Emaranhar",1,"Conjuração","1 ação","27 m","V, S","Concentração, até 1 minuto","Druida, Patrulheiro","Vinhas e ervas irrompem do solo em um quadrado de terreno, agarrando as criaturas na área. Quem não resistir fica Enredado, enquanto a vegetação torna o chão difícil de atravessar.",area="Quadrado de 6 m",sv="Força; falha: condição Enredado.",fx="A área se torna Terreno Difícil. Uma criatura Enredada pode usar uma ação e teste de Força contra sua CD para se libertar."),
        s("55-medo","Medo",3,"Ilusão","1 ação","Pessoal","V, S, M (uma pena branca)","Concentração, até 1 minuto","Bardo, Feiticeiro, Bruxo, Mago","Você projeta uma imagem aterrorizante que desperta os medos das criaturas em um cone. Quem falha no teste solta o que estiver segurando e tenta fugir de você pelo caminho mais seguro.",area="Cone de 9 m",sv="Sabedoria; falha: Amedrontado e larga o que estiver segurando.",fx="Enquanto estiver Amedrontada, a criatura usa a ação Disparada e se afasta de você pelo caminho mais seguro em cada turno, a menos que não haja para onde se mover. Se terminar o turno em um espaço de onde não tenha linha de visão para você, pode repetir o teste; em sucesso, a magia termina para ela."),
        s("55-queda-suave","Queda Suave",1,"Transmutação","1 reação, quando você ou uma criatura que possa ver a até 18 m cai","18 m","V, M (pena ou penugem)","1 minuto","Bardo, Feiticeiro, Mago","Você reduz magicamente a velocidade de queda de criaturas próximas, dando-lhes tempo para alcançar uma superfície segura.",area="Até cinco criaturas em queda dentro do alcance.",fx="Escolha até cinco criaturas em queda dentro do alcance. A descida de cada alvo é reduzida para 18 m por rodada. Se uma criatura aterrissar antes do fim da duração, não sofre dano da queda e a magia termina para ela."),
                s("55-encontrar-familiar","Convocar Familiar",1,"Conjuração","1 hora ou ritual","3 m","V, S, M (incenso aceso no valor de 10 PO ou mais, consumido)","Instantânea","Mago","Você invoca um espírito que assume a forma de um animal escolhido e passa a servi-lo como familiar.",fx="O familiar aparece em um espaço desocupado no alcance e usa as estatísticas da forma animal escolhida, mas seu tipo é Celestial, Feérico ou Ínfero (à sua escolha), em vez de Besta. Pode assumir a forma de Morcego, Gato, Sapo, Falcão, Lagarto, Polvo, Coruja, Rato, Corvo, Aranha, Doninha ou outra Besta de ND 0. Ele age independentemente, obedece aos seus comandos e é aliado seu e de seus aliados; rola sua própria iniciativa e age em turno próprio, mas não pode atacar. Pode realizar outras ações normalmente. Enquanto estiver a até 30 m de você, vocês podem se comunicar telepaticamente. Como ação bônus, você pode ver e ouvir pelos sentidos do familiar até o início do seu próximo turno, aproveitando seus sentidos especiais. Quando conjurar uma magia de alcance Toque, o familiar pode entregá-la se estiver a até 30 m; ele usa sua Reação no momento da conjuração. Se chegar a 0 PV, desaparece e reaparece quando você conjurar esta magia novamente. Como ação Mágica, você pode dispensá-lo temporariamente para um espaço extradimensional ou dispensá-lo para sempre. Enquanto estiver temporariamente dispensado, uma ação Mágica faz com que reapareça em um espaço desocupado a até 9 m de você. Quando chega a 0 PV ou entra no espaço extradimensional, deixa no espaço tudo o que estiver vestindo ou carregando. Você não pode ter mais de um familiar; se conjurar a magia enquanto já tiver um, ele assume uma nova forma elegível."),
        s("55-raio-de-fogo","Raio de Fogo",0,"Evocação","1 ação","36 m","V, S","Instantânea","Feiticeiro, Mago","Você dispara uma centelha flamejante contra uma criatura ou objeto. O projétil percorre o alcance como um pequeno raio de fogo e pode incendiar materiais combustíveis expostos ao impacto, além de servir como ataque à distância.",dm="1d10 de dano de fogo.",at="Ataque mágico à distância.",fx="Um objeto inflamável atingido que não esteja sendo vestido ou carregado pega fogo.",up="2d10 no nível 5, 3d10 no 11 e 4d10 no 17."),
        s("55-escudo-de-fogo","Escudo de Fogo",4,"Evocação","1 ação","Pessoal","V, S, M (fósforo ou vaga-lume)","10 minutos","Druida, Feiticeiro, Mago","Você envolve o corpo em uma barreira de chamas ou de frio intenso. A proteção dificulta que criaturas se aproximem e pune quem consegue atingir você em combate corpo a corpo, enquanto também oferece resistência contra uma das formas de energia escolhidas.",dm="Quem acertar você com ataque corpo a corpo a até 1,5 m sofre 2d8 de fogo ou frio.",fx="Escolha escudo quente ou frio: você recebe Resistência ao tipo oposto e o efeito retaliatório causa o outro tipo."),
        s("55-esfera-flamejante","Esfera Flamejante",2,"Conjuração","1 ação","18 m","V, S, M (uma bola de cera)","Concentração, até 1 minuto","Druida, Feiticeiro, Mago","Você cria uma esfera de fogo em um espaço desocupado no chão dentro do alcance. Ela rola pelo terreno e pode ser conduzida contra inimigos ou através de obstáculos enquanto você mantém a Concentração.",area="Esfera de 1,5 m de diâmetro",dm="2d6 de dano de fogo.",sv="Destreza; metade do dano em sucesso.",fx="Uma criatura que termine o turno a até 1,5 m da esfera faz o teste. Como ação bônus, mova-a até 9 m pelo chão; se entrar no espaço de uma criatura, ela faz o teste e a esfera para de se mover nesse turno. A esfera pode passar por barreiras de até 1,5 m, saltar vãos de até 3 m e incendeia objetos inflamáveis que não estejam sendo usados ou carregados quando os toca. Emite luz plena em 6 m e penumbra por mais 6 m.",up="+1d6 de dano por nível de espaço acima do 2º."),
        s("55-nevoa","Névoa Obscurecente",1,"Conjuração","1 ação","36 m","V, S","Concentração, até 1 hora","Druida, Patrulheiro, Feiticeiro, Mago","Você cria uma nuvem de névoa densa que se espalha ao redor do ponto escolhido e obscurece completamente a área. Criaturas dentro dela não conseguem enxergar através da névoa, mesmo com visão normal.",area="Esfera de 6 m de raio",fx="A área fica Pesadamente Obscurecida. Vento moderado dispersa após 10 minutos; vento forte dispersa em 1 rodada.",up="+6 m de raio por nível acima do 1º."),
        s("55-forma-gasosa","Forma Gasosa",3,"Transmutação","1 ação","Toque","V, S, M (um pouco de gaze)","Concentração, até 1 hora","Feiticeiro, Bruxo, Mago","Você transforma uma criatura voluntária, junto com o que ela veste e carrega, em uma nuvem de gás.",fx="O alvo tem apenas deslocamento de voo de 3 m e pode pairar, entrar e ocupar o espaço de outra criatura e passar por aberturas estreitas. Recebe Resistência a dano Contundente, Perfurante e Cortante, Imunidade à condição Caído e Vantagem em testes de resistência de Força, Destreza e Constituição. Líquidos são tratados como superfícies sólidas. O alvo não pode falar, atacar, conjurar magias nem manipular objetos; o que veste ou carrega não pode ser largado, usado ou manipulado. A magia termina para o alvo se ele chegar a 0 PV ou usar uma ação Mágica para encerrá-la.",up="Você pode escolher uma criatura adicional por nível do espaço acima do 3º."),
        s("55-gordura","Graxa",1,"Conjuração","1 ação","18 m","V, S, M (pele de porco ou manteiga)","1 minuto","Feiticeiro, Mago","Uma camada espessa de graxa cobre o chão em um quadrado, transformando a superfície em terreno difícil. Criaturas que entram na área ou começam o turno nela podem perder o equilíbrio e cair.",area="Quadrado de 3 m",sv="Destreza; falha: Caído.",fx="A área se torna Terreno Difícil. Quem entrar nela ou começar o turno nela faz o teste ou cai."),
        s("55-raio-guia","Raio Guia",1,"Evocação","1 ação","36 m","V, S","1 rodada","Clérigo","Você dispara um raio de luz divina contra uma criatura dentro do alcance. O impacto causa dano radiante e deixa o alvo marcado por um brilho revelador, facilitando que o próximo ataque de um aliado encontre sua abertura.",dm="4d6 de dano radiante.",at="Ataque mágico à distância.",fx="A próxima jogada de ataque contra o alvo antes do fim do seu próximo turno tem Vantagem.",up="+1d6 por nível acima do 1º."),
        s("55-palavra-curativa","Palavra Curativa",1,"Abjuração","1 ação bônus","18 m","V","Instantânea","Bardo, Clérigo, Druida","Você pronuncia uma palavra breve de poder restaurador e alcança uma criatura visível à distância. A energia devolve parte da vitalidade do alvo sem exigir contato físico, permitindo socorrer um aliado enquanto você permanece longe do perigo.",dm="Cura 2d4 + modificador de conjuração.",fx="Não afeta mortos-vivos nem constructos.",up="+2d4 por nível acima do 1º."),
        s("55-retaliacao-infernal","Repreensão Diabólica",1,"Evocação","1 reação, quando criatura visível a até 18 m causa dano a você","18 m","V, S","Instantânea","Bruxo","Quando uma criatura visível fere você, sua reação transforma a agressão em uma explosão de chamas que atinge o responsável. O agressor pode tentar evitar parte do impacto, mas a magia converte o dano recebido em uma resposta flamejante imediata.",dm="2d10 de dano de fogo.",sv="Destreza; metade do dano em sucesso.",fx="A criatura que causou o dano faz o teste.",up="+1d10 por nível acima do 1º."),
        s("55-imobilizar-pessoa","Imobilizar Pessoa",2,"Encantamento","1 ação","18 m","V, S, M (peça reta de ferro)","Concentração, até 1 minuto","Bardo, Clérigo, Druida, Feiticeiro, Bruxo, Mago","Você tenta bloquear os movimentos de um Humanoide que possa ver. Se falhar no teste de Sabedoria, o alvo fica Paralisado e pode repetir a resistência ao final de cada turno para se libertar.",sv="Sabedoria; falha: Paralisado.",fx="O alvo repete o teste ao final de cada turno.",up="Afeta mais um humanoide por nível acima do 2º."),
        s("55-marca-do-cacador","Marca do Caçador",1,"Adivinhação","1 ação bônus","27 m","V","Concentração, até 1 hora","Patrulheiro","Você marca magicamente uma criatura que consiga ver como sua presa. Enquanto a magia durar, seus ataques contra ela causam dano adicional, e a marca facilita localizá-la.",dm="+1d6 de dano de Força sempre que você acerta o alvo com uma jogada de ataque.",fx="Você tem Vantagem em testes de Sabedoria (Percepção ou Sobrevivência) feitos para encontrar o alvo. Se ele cair a 0 PV, você pode usar uma ação bônus para transferir a marca para outra criatura que consiga ver dentro do alcance.",up="A Concentração pode durar até 8 horas com espaço de 3º ou 4º círculo, ou até 24 horas com espaço de 5º círculo ou superior."),
        s("55-padrao-hipnotico","Padrão Hipnótico",3,"Ilusão","1 ação","36 m","S, M (uma pitada de confete)","Concentração, até 1 minuto","Bardo, Feiticeiro, Bruxo, Mago","Você cria um padrão sinuoso de cores em um cubo dentro do alcance. O padrão aparece por um instante e desaparece, mas prende a atenção das criaturas que conseguem vê-lo.",area="Cubo de 9 m",sv="Sabedoria; falha: Enfeitiçado e Incapacitado, deslocamento 0.",fx="Cada criatura na área que possa ver o padrão faz o teste. Em falha, fica Enfeitiçada; enquanto estiver assim, também fica Incapacitada e com deslocamento 0. O efeito termina para a criatura se ela sofrer qualquer dano ou se outra pessoa usar uma ação para sacudi-la."),
        s("55-identificar","Identificar",1,"Adivinhação","1 minuto ou ritual","Toque","V, S, M (pérola de 100 PO ou mais)","Instantânea","Bardo, Mago","Você toca um objeto durante toda a conjuração para revelar suas propriedades mágicas, como usá-lo e se requer Sintonização. A magia também identifica magias ativas no objeto e, se ele foi criado por uma magia, revela qual foi. Se tocar uma criatura durante toda a conjuração, descobre as magias que a afetam.",fx="Ao tocar um objeto durante toda a conjuração, descobre suas propriedades, como usá-lo, se exige Sintonização, quantas cargas possui e quais magias o afetam. Se o objeto foi criado por uma magia, também descobre o nome dela. Ao tocar uma criatura durante toda a conjuração, descobre quais magias estão afetando-a."),
        s("55-infligir-ferimentos","Infligir Ferimentos",1,"Necromancia","1 ação","Toque","V, S","Instantânea","Clérigo","Energia necrótica percorre sua mão enquanto você tenta tocar uma criatura. Um acerto descarrega essa energia no corpo do alvo e causa ferimentos graves.",dm="2d10 de dano necrótico.",at="Ataque mágico corpo a corpo.",up="+1d10 por nível acima do 1º.",
            fx="Em um acerto, o alvo sofre o dano necrótico indicado. A magia exige um ataque mágico corpo a corpo e não permite teste de resistência; um ataque que erre não causa dano."),
        s("55-levitacao","Levitação",2,"Transmutação","1 ação","18 m","V, S, M (laço de couro ou fio dourado)","Concentração, até 10 minutos","Feiticeiro, Mago","Você suspende uma criatura ou objeto no ar e controla sua altura. Um alvo involuntário pode resistir ao efeito; a magia não concede voo livre nem deslocamento horizontal automático.",sv="Constituição para criatura involuntária.",fx="O alvo sobe até 6 m e permanece suspenso. Você pode movê-lo verticalmente até 6 m no turno; para mover-se horizontalmente, ele precisa se impulsionar em superfície fixa."),
        s("55-relampago-linha","Relâmpago",3,"Evocação","1 ação","Pessoal","V, S, M (pele e bastão de vidro)","Instantânea","Feiticeiro, Mago","Você reúne eletricidade e a libera em uma linha reta de energia que parte de você. O raio atravessa o espaço à frente, atingindo criaturas alinhadas e podendo incendiar objetos combustíveis expostos à descarga.",area="Linha de 30 m por 1,5 m",dm="8d6 de dano elétrico.",sv="Destreza; metade do dano em sucesso.",fx="O raio incendeia objetos inflamáveis na área que não estejam sendo vestidos ou carregados.",up="+1d6 por nível acima do 3º."),
        s("55-imagem-espelhada","Imagem Espelhada",2,"Ilusão","1 ação","Pessoal","V, S","1 minuto","Bardo, Feiticeiro, Bruxo, Mago","Três duplicatas ilusórias suas surgem no mesmo espaço e imitam seus movimentos. Elas se deslocam junto com você, dificultando que inimigos distingam seu corpo verdadeiro.",fx="Sempre que uma criatura acerta você com uma jogada de ataque, role 1d6 para cada duplicata restante. Se qualquer dado resultar em 3 ou mais, uma duplicata é atingida em seu lugar e desaparece. As duplicatas ignoram todos os outros danos e efeitos; a magia termina quando as três forem destruídas. Uma criatura com a condição Cego, Percepção às Cegas ou Visão Verdadeira não é afetada."),
        s("55-raio-lunar","Raio Lunar",2,"Evocação","1 ação","36 m","V, S, M (uma folha de moonseed)","Concentração, até 1 minuto","Druida","Uma coluna de luz pálida e prateada desce sobre a área escolhida. O cilindro permanece iluminado por penumbra e pode ser deslocado para acompanhar criaturas.",area="Cilindro de 1,5 m de raio e 12 m de altura",dm="2d10 de dano radiante.",sv="Constituição; metade do dano em sucesso.",fx="Quando o cilindro aparece, cada criatura nele faz o teste. Em falha, sofre o dano e, se estiver transformada por efeito de mudança de forma, retorna à forma verdadeira e não pode mudar de forma até sair do cilindro. Uma criatura também faz o teste quando a área se move para seu espaço, quando entra nela ou termina o turno nela. Cada criatura só faz esse teste uma vez por turno. Como ação, mova o cilindro até 18 m.",up="+1d10 de dano por nível de espaço acima do 2º.")
    ) else listOf(
        s("5e-toque-arrepiante","Toque Arrepiante",0,"Necromancia","1 ação","36 m","V, S","1 rodada","Feiticeiro, Bruxo, Mago","Uma mão esquelética espectral agarra uma criatura à distância.",dm="1d8 de dano necrótico.",at="Ataque mágico à distância.",fx="O alvo não recupera PV até o início do próximo turno. Mortos-vivos atingidos têm Desvantagem nos ataques contra você até o fim do próximo turno.",up="2d8 no nível 5, 3d8 no 11 e 4d8 no 17."),
        s("5e-luzes-dancantes","Globos de Luz",0,"Ilusão","1 ação","36 m","V, S, M (fósforo ou vaga-lume)","Concentração, até 1 minuto","Bardo, Feiticeiro, Mago","Você cria até quatro pontos de luz que flutuam no ar e podem mudar de posição e formação. Eles iluminam a região como tochas e podem ser organizados para imitar uma criatura, distrair observadores ou sinalizar um caminho à distância.",fx="As luzes iluminam como tochas. Podem formar uma silhueta humanoide; como ação bônus, mova-as até 18 m, mantendo-as a até 6 m umas das outras."),
        s("5e-raio-de-fogo","Raio de Fogo",0,"Evocação","1 ação","36 m","V, S","Instantânea","Feiticeiro, Mago","Você lança uma centelha flamejante contra uma criatura ou objeto dentro do alcance. O projétil causa dano de fogo e pode iniciar um incêndio ao atingir materiais combustíveis que não estejam sendo vestidos ou carregados.",dm="1d10 de fogo.",at="Ataque mágico à distância.",fx="Objeto inflamável atingido que não esteja sendo vestido ou carregado pega fogo.",up="2d10 no nível 5, 3d10 no 11 e 4d10 no 17."),
        s("5e-luz","Luz",0,"Evocação","1 ação","Toque","V, M (vaga-lume ou musgo fosforescente)","1 hora","Bardo, Clérigo, Feiticeiro, Mago","Você toca um objeto e o envolve em luz mágica, transformando-o em uma fonte de iluminação constante. O brilho acompanha o objeto durante a duração e pode ser coberto para ocultá-lo, permitindo iluminar caminhos, sinalizar posições ou afastar a escuridão sem produzir calor.",area="Luz plena em 6 m e penumbra por mais 6 m",fx="O objeto não pode exceder 3 m em qualquer dimensão. Uma criatura hostil segurando-o pode fazer teste de Destreza para evitar a magia."),
        s("5e-mao-magica","Mãos Mágicas",0,"Conjuração","1 ação","9 m","V, S","1 minuto","Bardo, Feiticeiro, Bruxo, Mago","Uma mão espectral aparece em um ponto escolhido e obedece aos seus comandos à distância. Ela pode manipular objetos leves, abrir recipientes, mover pequenos itens ou realizar tarefas simples sem que você precise tocar diretamente no objeto.",fx="Manipula objetos, abre portas destrancadas e guarda ou retira itens. Não ataca, não ativa itens mágicos e não carrega mais de 4,5 kg."),
        s("5e-consertar","Consertar",0,"Transmutação","1 minuto","Toque","V, S, M (dois ímãs)","Instantânea","Bardo, Clérigo, Druida, Feiticeiro, Mago","Você toca um objeto e recompõe magicamente uma quebra ou rasgo pequeno em sua estrutura. A magia restaura a continuidade do material e é útil para reparar ferramentas, roupas, peças e outros itens danificados dentro dos limites do efeito.",fx="O dano não pode ter dimensão maior que 30 cm em qualquer direção. Repara uma única quebra ou rasgo."),
        s("5e-mensagem","Mensagem",0,"Transmutação","1 ação","36 m","V, S, M (fio de cobre)","1 rodada","Bardo, Druida, Feiticeiro, Mago","Você sussurra uma mensagem e a envia magicamente a uma criatura escolhida. Apenas o destinatário escuta as palavras e pode responder em segredo, permitindo comunicação discreta mesmo quando há distância ou obstáculos simples entre vocês.",fx="O alvo pode responder em um sussurro que só você ouve. A magia contorna esquinas e passa por aberturas, mas é bloqueada por silêncio mágico e barreiras espessas."),
        s("5e-ilusao-menor","Ilusão Menor",0,"Ilusão","1 ação","9 m","S","1 minuto","Bardo, Bruxo, Feiticeiro, Mago","Você cria uma pequena manifestação ilusória em um ponto próximo: pode reproduzir um som localizado ou fazer surgir a imagem de um objeto. A ilusão é simples e limitada, mas pode distrair, esconder um detalhe, simular um ruído ou servir como recurso de engano.",area="Objeto ilusório contido em um cubo de 1,5 m",fx="A imagem não produz som, luz, cheiro ou outro efeito sensorial. Uma criatura pode usar uma ação e Investigação contra sua CD de magia para examinar a ilusão."),
        s("5e-jato-venenoso","Rajada de Veneno",0,"Conjuração","1 ação","3 m","V, S","Instantânea","Druida, Feiticeiro, Bruxo, Mago","Você expele um jato de gás venenoso contra uma criatura próxima. O alvo precisa resistir à nuvem tóxica; em uma falha, sofre o dano de veneno indicado pelo truque.",dm="1d12 de veneno.",sv="Constituição; falha: dano total.",up="2d12 no nível 5, 3d12 no 11 e 4d12 no 17.",
            fx="O alvo faz um teste de resistência de Constituição. A magia não exige jogada de ataque; em sucesso, a criatura evita todo o dano."),
        s("5e-prestidigitacao","Prestidigitação",0,"Transmutação","1 ação","3 m","V, S","Até 1 hora","Bardo, Feiticeiro, Bruxo, Mago","Você realiza pequenos truques mágicos e efeitos sensoriais inofensivos. Pode produzir sinais breves, alterar detalhes de objetos, criar sensações simples ou executar pequenas manifestações arcanas, úteis para distração, entretenimento e tarefas cotidianas.",fx="Cria efeito sensorial breve, acende ou apaga chama pequena, limpa ou suja objeto, aquece ou resfria material inerte, cria símbolo ou pequeno objeto inofensivo que desaparece ao fim da duração."),
        s("5e-raio-de-gelo","Raio de Gelo",0,"Evocação","1 ação","18 m","V, S","Instantânea","Feiticeiro, Mago","Você dispara um feixe de frio concentrado contra uma criatura. O impacto causa dano congelante e envolve o alvo em uma camada de gelo mágico que reduz sua velocidade, dificultando que ele persiga aliados ou alcance uma posição vantajosa.",dm="1d8 de frio.",at="Ataque mágico à distância.",fx="Em acerto, deslocamento do alvo diminui 3 m até o início do próximo turno.",up="2d8 no nível 5, 3d8 no 11 e 4d8 no 17."),
        s("5e-toque-chocante","Toque Chocante",0,"Evocação","1 ação","Toque","V, S","Instantânea","Feiticeiro, Mago","Você descarrega eletricidade da palma da mão contra uma criatura ao alcance do toque. O choque percorre o corpo do alvo e interfere em seus reflexos, impedindo que ele reaja imediatamente e criando uma oportunidade para você se afastar.",dm="1d8 de dano elétrico.",at="Ataque mágico corpo a corpo; Vantagem se o alvo usar armadura de metal.",fx="Em acerto, o alvo não pode realizar Reações até o início do próximo turno.",up="2d8 no nível 5, 3d8 no 11 e 4d8 no 17."),
        s("5e-ataque-certeiro","Ataque Certeiro",0,"Adivinhação","1 ação","9 m","S","Concentração, até 1 rodada","Bardo, Feiticeiro, Bruxo, Mago","Você observa uma criatura e lê brevemente seus movimentos, antecipando a direção de suas defesas. A magia não causa dano imediato; ela prepara sua próxima investida para explorar uma abertura e aumentar a chance de acertar o alvo.",fx="No próximo turno, você tem Vantagem na primeira jogada de ataque contra o alvo, desde que a magia não tenha terminado."),
        s("5e-leque-de-cores","Leque Cromático",1,"Ilusão","1 ação","Pessoal","V, S, M (pó colorido ou areia)","1 rodada","Feiticeiro, Mago","Você libera um clarão de cores intensas em um cone diante de si. A explosão luminosa sobrecarrega a visão das criaturas próximas e pode deixá-las cegas temporariamente, criando uma abertura para escapar ou avançar contra adversários desorientados.",area="Cone de 4,5 m",fx="Role 6d10; o total é a quantidade de PV atuais de criaturas que a magia pode afetar, começando pela criatura com menos PV. As criaturas afetadas ficam Cegas até o fim do próximo turno."),
        s("5e-compreender-idiomas","Compreender Idiomas",1,"Adivinhação","1 ação ou ritual","Pessoal","V, S, M (fuligem e sal)","1 hora","Bardo, Feiticeiro, Bruxo, Mago","Você recebe a capacidade de compreender o significado literal de idiomas falados e textos escritos que consiga tocar. A magia permite interpretar mensagens em línguas desconhecidas, mas não decifra códigos, símbolos secretos ou significados ocultos.",fx="A magia não decifra códigos, símbolos secretos nem mensagens que não sejam escritas em um idioma."),
        s("5e-disfarcar-se","Disfarçar-se",1,"Ilusão","1 ação","Pessoal","V, S","1 hora","Bardo, Feiticeiro, Mago","Você altera a aparência de seu corpo e de seus pertences, incluindo roupas, armadura e equipamentos. O disfarce é ilusório e não muda suas capacidades físicas, mas pode ajudar a passar despercebido, assumir outra identidade visual ou confundir testemunhas.",fx="A alteração não muda seu corpo físico. Uma criatura pode usar uma ação e Investigação contra sua CD para perceber a ilusão."),
        s("5e-retirada-expedita","Recuo Acelerado",1,"Transmutação","1 ação bônus","Pessoal","V, S","Concentração, até 10 minutos","Feiticeiro, Bruxo, Mago","Seus movimentos ficam mais rápidos e leves, permitindo que você atravesse o campo de batalha com agilidade sobrenatural. A magia favorece deslocamentos rápidos, fugas e reposicionamentos, sem exigir que você abandone sua ação principal para correr.",fx="Ao conjurar e em seus turnos seguintes, pode realizar Disparada como ação bônus."),
        s("5e-vida-falsa","Vitalidade Falsa",1,"Necromancia","1 ação","Pessoal","V, S, M (álcool ou bebida destilada)","1 hora","Feiticeiro, Mago","Você envolve o próprio corpo com uma proteção necromântica que concede uma reserva de vitalidade temporária. Esses pontos absorvem dano antes dos seus pontos de vida normais e desaparecem quando a magia termina.",dm="Recebe 1d4 + 4 PV temporários.",up="Recebe +5 PV temporários por nível acima do 1º.",
            fx="Os pontos de vida temporários são perdidos antes dos PV normais e não se acumulam com outros pontos de vida temporários; ao receber outra fonte, escolha qual reserva manter."),
        s("5e-queda-suave","Queda Suave",1,"Transmutação","1 reação, quando você ou criatura cai","18 m","V, M (pena ou penugem)","1 minuto","Bardo, Feiticeiro, Mago","Você reduz a velocidade de queda de até cinco criaturas escolhidas. Os alvos descem lentamente em vez de despencar, tendo tempo para alcançar uma superfície segura e evitando ferimentos causados por uma queda durante a duração da magia.",fx="Uma criatura afetada desce 18 m por rodada e não sofre dano da queda. A magia termina quando aterrissa."),
        s("5e-nevoa","Névoa Obscurecente",1,"Conjuração","1 ação","36 m","V, S","Concentração, até 1 hora","Druida, Patrulheiro, Feiticeiro, Mago","Você cria uma nuvem densa de vapor que se espalha a partir de um ponto escolhido dentro do alcance. A névoa encobre criaturas, objetos e passagens, permitindo ocultar movimentos, interromper linhas de visão e criar cobertura para uma retirada ou aproximação.",area="Esfera de 6 m de raio",fx="A área fica Pesadamente Obscurecida. Vento moderado dispersa após 10 minutos; vento forte dispersa em 1 rodada.",up="+6 m de raio por nível acima do 1º."),
        s("5e-salto","Salto",1,"Transmutação","1 ação bônus","Toque","V, S, M (perna traseira de gafanhoto)","1 minuto","Druida, Patrulheiro, Feiticeiro, Mago","Você toca uma criatura voluntária e amplia magicamente sua capacidade de saltar. Durante a duração, o alvo consegue percorrer distâncias muito maiores em saltos, facilitando a travessia de fossos, obstáculos e terrenos difíceis.",fx="O alvo pode saltar até três vezes a distância normal, respeitando o deslocamento disponível."),
        s("5e-imagem-silenciosa","Imagem Silenciosa",1,"Ilusão","1 ação","18 m","V, S, M (lã)","Concentração, até 10 minutos","Bardo, Feiticeiro, Mago","Você projeta uma imagem visual em um ponto próximo, criando a aparência de um objeto, criatura ou fenômeno. A ilusão pode distrair observadores, simular uma presença ou esconder detalhes, mas não produz som, cheiro ou sensação física.",area="Cubo de 4,5 m",fx="A imagem não produz som, cheiro ou temperatura. Como ação, você pode movê-la e alterar a aparência dentro do cubo. A interação física revela a ilusão."),
        s("5e-sono","Sono",1,"Encantamento","1 ação","27 m","V, S, M (areia fina, pétalas de rosa ou grilo)","1 minuto","Bardo, Feiticeiro, Mago","Você libera uma onda de magia onírica que alcança criaturas em uma área e tenta fazê-las adormecer. A energia afeta primeiro as criaturas mais frágeis, podendo deixar vários inimigos inconscientes antes que os mais resistentes sejam atingidos.",area="Esfera de 6 m de raio",fx="Role 5d8; o total é a soma de PV atuais de criaturas afetadas, começando pela de menos PV. A criatura fica Inconsciente até sofrer dano ou alguém usar uma ação para acordá-la. Mortos-vivos e imunes a Enfeitiçado não são afetados.",up="+2d8 por nível acima do 1º."),
        s("5e-aumentar-habilidade","Aprimorar Habilidade",2,"Transmutação","1 ação","Toque","V, S, M (pelo ou pena de besta)","Concentração, até 1 hora","Bardo, Clérigo, Druida, Feiticeiro","Você toca uma criatura e envolve uma de suas capacidades em energia transmutadora. A magia aprimora temporariamente uma habilidade específica, deixando o alvo mais preparado para tarefas físicas, sociais ou mentais que dependam daquela característica.",fx="Escolha uma das seis habilidades: o alvo tem Vantagem nos testes correspondentes. A opção Constituição também concede 2d6 PV temporários.",up="Afeta uma criatura adicional por nível acima do 2º."),
        s("5e-escuridao","Escuridão",2,"Evocação","1 ação","18 m","V, M (pele de morcego e piche ou carvão)","Concentração, até 10 minutos","Feiticeiro, Bruxo, Mago","Você cria uma esfera de escuridão mágica que se espalha ao redor do ponto escolhido. A treva bloqueia a visão comum e pode encobrir criaturas, objetos e passagens, dificultando que inimigos acompanhem movimentos ou atinjam alvos escondidos.",area="Esfera de 4,5 m de raio",fx="A escuridão se espalha ao redor de esquinas e bloqueia Visão no Escuro. Luz não mágica não a ilumina; luz mágica de 2º círculo ou inferior sobreposta é dissipada."),
        s("5e-visao-no-escuro","Visão no Escuro",2,"Transmutação","1 ação","Toque","V, S, M (uma pitada de cenoura seca ou uma ágata)","8 horas","Druida, Patrulheiro, Feiticeiro, Mago","Você concede a uma criatura voluntária a capacidade de enxergar em ambientes sem luz. O alvo passa a perceber formas e movimentos na escuridão, embora dependa de tons de cinza quando utiliza essa visão especial.",fx="O alvo recebe Visão no Escuro de 18 m e enxerga em tons de cinza na escuridão."),
        s("5e-rajada-de-vento","Lufada de Vento",2,"Evocação","1 ação","Pessoal","V, S, M (semente de leguminosa)","Concentração, até 1 minuto","Druida, Patrulheiro, Feiticeiro, Mago","Você cria uma corrente contínua de vento forte diante de si. A rajada dificulta o avanço de criaturas na direção contrária, dispersa gases e vapores e pode empurrar alvos que não consigam resistir à força do vendaval.",area="Linha de 18 m por 3 m",sv="Força; falha: empurrado 4,5 m.",fx="A linha é Terreno Difícil para quem se move contra o vento. A rajada dispersa gases e vapores e pode apagar chamas desprotegidas."),
        s("5e-reflexos","Reflexos",2,"Ilusão","1 ação","Pessoal","V, S","1 minuto","Feiticeiro, Mago","Você cria três duplicatas ilusórias de si mesmo que imitam seus movimentos e confundem quem tenta acertá-lo. Durante o combate, os ataques podem atingir uma cópia em vez do verdadeiro conjurador, e cada duplicata desaparece quando é atingida.",fx="Ataques podem atingir duplicatas em vez de você, conforme a rolagem da magia. Cada duplicata tem CA 10 + Destreza e desaparece quando atingida. Criaturas que não veem você não são afetadas."),
        s("5e-esfera-flamejante","Esfera Flamejante",2,"Conjuração","1 ação","18 m","V, S, M (sebo, enxofre e ferro em pó)","Concentração, até 1 minuto","Druida, Feiticeiro, Mago","Você cria uma esfera de fogo que rola pelo chão e obedece aos seus comandos. Ela pode avançar pelo campo, pressionar inimigos e ameaçar quem permanece próximo, mantendo uma fonte móvel de perigo enquanto você sustenta a magia.",area="Esfera de 1,5 m de raio",dm="2d6 de fogo.",sv="Destreza; metade em sucesso.",fx="Como ação bônus, mova a esfera até 9 m. Criaturas que terminem o turno a até 1,5 m fazem o teste.",up="+1d6 por nível acima do 2º.")
    )
}


private fun highCircleStarterSpells(edition: String): List<LibrarySpell> {
    val src = if (edition == "5.5e") "SRD 5.2.1, resumo mecânico em português" else "SRD 5.1, resumo mecânico em português"
    fun sp(
        id:String,n:String,l:Int,school:String,time:String,range:String,comp:String,dur:String,classes:String,desc:String,
        area:String?=null,damage:String?=null,save:String?=null,attack:String?=null,rules:String?=null,up:String?=null
    ) = LibrarySpell(id,n,l,school,time,range,comp,dur,classes,desc,src,
        areaOfEffect=area,damageOrHealing=damage,savingThrow=save,attack=attack,mechanics=rules,higherLevels=up)

    return if (edition == "5.5e") listOf(
        sp("55-mao-de-bigby","Mão de Bigby",5,"Evocação","1 ação","36 m","V, S, M (casca de ovo e uma luva)","1 minuto","Feiticeiro, Bruxo, Mago","Você cria uma mão Grande de energia mágica que se move conforme seus comandos.",damage="Punho Cerrado: 5d8 de dano de força.",attack="Ataque mágico corpo a corpo para o Punho Cerrado.",rules="A mão tem CA 20 e PV iguais ao seu máximo de PV. Como ação bônus, mova-a até 18 m e escolha Punho Cerrado, Mão Forçosa, Mão Agarradora ou Mão Interposta; cada forma tem efeitos próprios."),
        sp("55-relampago-encadeado","Relâmpago em Cadeia",6,"Evocação","1 ação","45 m","V, S, M (três alfinetes de prata)","Instantânea","Feiticeiro, Mago","Um raio atinge um alvo e salta para outras criaturas ou objetos próximos.",damage="10d8 de dano elétrico por alvo.",save="Destreza; metade do dano em sucesso.",rules="O raio inicial salta para até três alvos adicionais a até 9 m do primeiro. Cada alvo só pode ser atingido uma vez.",up="Um alvo adicional por nível do espaço acima do 6º."),
        sp("55-circulo-da-morte","Círculo da Morte",6,"Necromancia","1 ação","45 m","V, S, M (pó de pérola negra triturada de pelo menos 500 PO)","Instantânea","Feiticeiro, Bruxo, Mago","Uma esfera de energia negativa se expande a partir de um ponto escolhido dentro do alcance e afeta todas as criaturas na área.",area="Esfera de 18 m de raio",damage="8d8 de dano necrótico.",save="Constituição; metade do dano em sucesso.",rules="Cada criatura na esfera faz um teste de resistência de Constituição. Em falha, sofre 8d8 de dano necrótico; em sucesso, sofre metade.",up="+2d8 de dano por nível do espaço acima do 6º."),
                sp("55-desintegrar","Desintegrar",6,"Transmutação","1 ação","18 m","V, S, M (uma pedra-ímã e pó)","Instantânea","Feiticeiro, Mago","Um raio verde atinge uma criatura, objeto não mágico ou criação de força mágica.",damage="10d6 + 40 de dano de força.",save="Destreza; falha: dano total. Sucesso: nenhum dano.",rules="Uma criatura faz teste de Destreza. Se o dano reduzir seus PV a 0, ela e tudo que veste ou carrega que não seja mágico são desintegrados em pó cinzento; só pode ser restaurada por Ressurreição Verdadeira ou Desejo. Um objeto não mágico Grande ou menor ou uma criação de força mágica é desintegrado automaticamente. Se o objeto for Enorme ou maior, a magia desintegra apenas uma porção de 3 m cúbicos.",up="+3d6 de dano por nível do espaço acima do 6º."),
        sp("55-bola-fogo-retardada","Bola de Fogo Retardada",7,"Evocação","1 ação","45 m","V, S, M (bola de guano de morcego e enxofre)","Concentração, até 1 minuto","Feiticeiro, Mago","Um raio amarelo se condensa em uma conta brilhante que explode quando a magia termina.",area="Esfera de 6 m de raio",damage="12d6 de dano de fogo inicial; +1d6 ao final de cada turno seu enquanto a magia continuar.",save="Destreza; metade do dano acumulado em sucesso.",rules="Uma criatura que toque a conta faz teste de Destreza. Em falha, a conta explode; em sucesso, pode arremessá-la até 12 m."),
        sp("55-dedo-da-morte","Dedo da Morte",7,"Necromancia","1 ação","18 m","V, S","Instantânea","Feiticeiro, Bruxo, Mago","Você lança energia necrótica contra uma criatura que possa ver.",damage="7d8 + 30 de dano necrótico.",save="Constituição; metade do dano em sucesso.",rules="Um humanoide morto por esta magia se ergue no início do seu próximo turno como Zumbi que obedece suas ordens verbais."),
        sp("55-gaiola-de-forca","Gaiola de Força",7,"Evocação","1 ação","30 m","V, S, M (pó de rubi de pelo menos 1.500 PO, consumido)","Concentração, até 1 hora","Bardo, Bruxo, Mago","Uma prisão imóvel e invisível de força mágica surge ao redor da área escolhida.",area="Gaiola de até 6 m de lado ou caixa sólida de até 3 m de lado.",rules="A gaiola possui barras de força; a caixa sólida impede a passagem de matéria e bloqueia magias que tentem atravessar suas paredes."),
                sp("55-inverter-gravidade","Inverter Gravidade",7,"Transmutação","1 ação","30 m","V, S, M (pedra-ímã e limalha de ferro)","Concentração, até 1 minuto","Druida, Feiticeiro, Mago","A gravidade se inverte em um cilindro, fazendo criaturas e objetos desancorados caírem para cima.",area="Cilindro de 15 m de raio e 30 m de altura.",save="Destreza; sucesso: agarra um objeto fixo ao alcance e evita a queda para cima.",rules="Criaturas e objetos na área que não estejam ancorados ao chão caem para cima até o topo do cilindro. Ao encontrar teto ou objeto ancorado, atingem-no como em uma queda normal. Se alcançarem o topo sem atingir nada, ficam suspensos até a magia terminar; quando ela termina, caem para baixo."),
                        sp("55-dominar-monstro","Dominar Monstro",8,"Encantamento","1 ação","18 m","V, S","Concentração, até 1 hora","Bardo, Feiticeiro, Bruxo, Mago","Você tenta enfeitiçar uma criatura que possa ver dentro do alcance.",save="Sabedoria; o alvo tem Vantagem se você ou seus aliados estiverem lutando contra ele.",rules="Em falha, o alvo fica Enfeitiçado. Sempre que sofrer dano, repete o teste de resistência, encerrando a magia em sucesso. Enquanto vocês estiverem no mesmo plano, você mantém um elo telepático. No seu turno, pode usar esse elo para emitir comandos sem gastar ação; o alvo faz o melhor possível para obedecer em seu turno. Se concluir uma ordem e não receber outra, age e se move como quiser, priorizando a própria proteção. Você pode comandar o alvo a usar uma Reação, mas também deve gastar sua própria Reação para isso.",up="Com espaço de 9º círculo, a Concentração pode durar até 8 horas."),
                sp("55-terremoto","Terremoto",8,"Transmutação","1 ação","150 m","V, S, M (uma pedra fraturada)","Concentração, até 1 minuto","Clérigo, Druida, Feiticeiro","Você provoca um tremor violento no solo em um círculo centrado em um ponto no chão que possa ver.",area="Círculo de 30 m de raio; o solo torna-se Terreno Difícil.",save="Destreza; falha: Caído e Concentração interrompida.",rules="Quando conjura a magia e ao final de cada um dos seus turnos, cada criatura no chão na área faz o teste; em falha, fica Caída e perde a Concentração. No fim do turno em que conjura, abrem-se 1d6 fissuras em locais escolhidos por você, que não podem ficar sob estruturas. Cada fissura tem profundidade de 1d10 × 3 m, largura de 3 m e atravessa de uma borda da área à outra; criaturas no espaço da fissura fazem teste de Destreza ou caem nela. Uma criatura que tenha sucesso acompanha a borda enquanto ela se abre. Estruturas em contato com o solo sofrem 50 de dano contundente quando a magia é conjurada e no final de cada um dos seus turnos; ao chegar a 0 PV, desabam. Criaturas a até metade da altura da estrutura que desaba fazem teste de Destreza; em falha sofrem 12d6 contundente, ficam Caídas e Soterradas, precisando usar uma ação e superar Força (Atletismo) CD 20 para escapar. Em sucesso, sofrem metade do dano.",),
        sp("55-explosao-solar","Explosão Solar",8,"Evocação","1 ação","45 m","V, S, M (fogo e um pedaço de pedra solar)","Instantânea","Clérigo, Druida, Feiticeiro, Mago","Você concentra energia solar em uma esfera de luz intensa e a faz explodir sobre a região escolhida. O clarão irradia poder luminoso, fere criaturas atingidas e pode cegar temporariamente aqueles que não suportarem a intensidade da luz.",area="Esfera de 18 m de raio",damage="12d6 de dano radiante.",save="Constituição; sucesso reduz o dano à metade e evita a cegueira.",rules="Em falha, a criatura também fica Cega por 1 minuto e repete o teste ao final de cada turno. A magia dissipa Escuridão criada por magia na área."),
        sp("55-palavra-de-poder-atordoar","Palavra de Poder: Atordoar",8,"Encantamento","1 ação","18 m","V","Instantânea","Bardo, Feiticeiro, Bruxo, Mago","Você profere uma palavra de poder que sobrecarrega a mente de uma criatura.",save="Constituição ao final de cada turno para encerrar Atordoado.",rules="Se o alvo tiver 150 PV ou menos, fica Atordoado. Acima desse limite, seu deslocamento se torna 0 até o início do seu próximo turno."),
        sp("55-chuva-de-meteoros","Chuva de Meteoros",9,"Evocação","1 ação","1,6 km","V, S","Instantânea","Feiticeiro, Mago","Você convoca quatro esferas flamejantes que caem do céu em pontos escolhidos dentro do alcance. Cada impacto explode em uma área, combinando calor e força devastadora para atingir grupos separados ou concentrar a destruição em uma região do campo de batalha.",area="Quatro esferas de 12 m de raio.",damage="20d6 de fogo + 20d6 de concussão.",save="Destreza; metade do dano em sucesso.",rules="Uma criatura dentro de mais de uma esfera sofre dano apenas uma vez. Objetos não mágicos desprotegidos também sofrem o dano."),
        sp("55-palavra-de-poder-matar","Palavra de Poder: Matar",9,"Encantamento","1 ação","18 m","V","Instantânea","Bardo, Feiticeiro, Bruxo, Mago","Você profere uma palavra que tenta encerrar a vida de uma criatura visível.",damage="Se o alvo tiver mais de 100 PV, sofre 12d12 de dano psíquico.",rules="Se o alvo tiver 100 PV ou menos, morre instantaneamente. Acima desse limite, sofre o dano psíquico indicado."),
        sp("55-parar-o-tempo","Parar o Tempo",9,"Transmutação","1 ação","Pessoal","V","Instantânea","Feiticeiro, Mago","Você interrompe brevemente o fluxo do tempo para todas as criaturas, exceto você.",rules="Você realiza 1d4 + 1 turnos consecutivos. A magia termina se uma ação ou efeito criado por você afetar outra criatura ou objeto vestido ou carregado por outra pessoa, ou se você se afastar mais de 300 m do ponto da conjuração."),
        sp("55-portao","Portão",9,"Conjuração","1 ação","18 m","V, S, M (diamante de pelo menos 5.000 PO)","Concentração, até 1 minuto","Clérigo, Feiticeiro, Bruxo, Mago","Você abre um portal que liga um espaço desocupado a um local preciso em outro plano.",area="Abertura circular de 1,5 m a 6 m de diâmetro, orientável em qualquer direção.",rules="O destino pode ser visto através do portal. A passagem tem frente e verso em cada plano, mas só pode ser atravessada pela frente; quem passa surge no espaço desocupado mais próximo do outro lado. Divindades e governantes planares podem impedir a abertura em sua presença ou domínio. Ao conjurar, você pode dizer o nome exato de uma criatura específica; pseudônimo, título ou apelido não funciona. Se ela estiver em outro plano, o portal abre perto dela e a transporta para o espaço desocupado mais próximo do seu lado. Isso não lhe dá controle sobre a criatura: ela não se torna sua aliada nem é obrigada a cooperar; pode ir embora, atacar ou ajudar, conforme o Mestre decidir."),
        sp("55-ressurreicao-verdadeira","Ressurreição Verdadeira",9,"Necromancia","1 hora","Toque","V, S, M (água benta e diamantes no valor de 25.000 PO, consumidos)","Instantânea","Clérigo, Druida","Você restaura plenamente uma criatura morta há no máximo 200 anos, exceto se morreu de velhice.",damage="A criatura retorna com todos os PV.",rules="Fecha ferimentos, neutraliza venenos, cura doenças e contágios mágicos e remove maldições que afetavam a criatura ao morrer. Pode recriar um corpo ausente, restaurar membros e órgãos perdidos e trazer de volta à vida uma criatura que era morta-viva, devolvendo-a à forma não-morta-viva."),
        sp("55-erguer-mortos","Erguer os Mortos",5,"Necromancia","1 hora","Toque","V, S, M (diamante de pelo menos 500 PO, consumido)","Instantânea","Bardo, Clérigo, Paladino","Você canaliza energia vital para restaurar uma criatura que morreu recentemente. A magia pode trazer o alvo de volta à vida, mas o retorno é exigente e não apaga automaticamente as consequências da morte, ferimentos ou condições que ainda afetem o corpo.",damage="A criatura retorna com 1 PV.",rules="O alvo deve estar morto há no máximo 10 dias e não pode ter sido morto-vivo ao morrer. Neutraliza os venenos que o afetavam no momento da morte.")
    ) else listOf(
        sp("5e-animar-objetos","Animar Objetos",5,"Transmutação","1 ação","36 m","V, S","Concentração, até 1 minuto","Bardo, Feiticeiro, Mago","Você dá vida a até dez objetos não mágicos que não estejam sendo vestidos ou carregados.",rules="Anime até dez objetos não mágicos não vestidos ou carregados. Objetos Médios contam como dois, Grandes como quatro e Enormes como oito. Cada um se torna uma criatura aliada até a magia terminar ou até chegar a 0 PV, compartilha sua iniciativa e age logo após você. Como ação bônus, comande qualquer quantidade a até 150 m; sem comando, defendem-se de criaturas hostis. Estatísticas: Miúdo, CA 18, 20 PV, ataque +8 (1d4 + 4), Força 4, Destreza 18; Pequeno, CA 16, 25 PV, +6 (1d8 + 2), Força 6, Destreza 14; Médio, CA 13, 40 PV, +5 (2d6 + 1), Força 10, Destreza 12; Grande, CA 10, 50 PV, +6 (2d10 + 2), Força 14, Destreza 10; Enorme, CA 10, 80 PV, +8 (2d12 + 4), Força 18, Destreza 6. Todos têm Constituição 10, Inteligência 3, Sabedoria 3, Carisma 1 e deslocamento 9 m. Ataque Pancada: ataque corpo a corpo com alcance de 1,5 m; o bônus de ataque e o dano contundente são os indicados para o tamanho. Objetos sem membros locomotores voam 9 m e pairam; objetos fixados a superfícies têm deslocamento 0. Quando um objeto animado chega a 0 PV, retorna à forma original e o dano excedente é transferido ao objeto."),
        sp("5e-nuvem-mortifera","Nuvem Mortífera",5,"Conjuração","1 ação","36 m","V, S","Concentração, até 10 minutos","Feiticeiro, Mago","Você cria uma nuvem de gás tóxico amarelo-esverdeado que se espalha pelo espaço e ameaça quem permanecer dentro dela. A névoa obscurece a região e envenena criaturas expostas, podendo deslocar-se conforme as condições do ambiente.",area="Esfera de 6 m de raio, que se move 3 m para longe de você no início de cada turno.",damage="5d8 de dano de veneno quando a criatura começa o turno na nuvem.",save="Constituição; metade do dano em sucesso.",rules="A nuvem é Pesadamente Obscurecida e mais pesada que o ar.",up="+1d8 de dano por nível do espaço acima do 5º."),
        sp("5e-imobilizar-monstro","Imobilizar Monstro",5,"Encantamento","1 ação","27 m","V, S, M (uma pequena peça reta de ferro)","Concentração, até 1 minuto","Bardo, Feiticeiro, Bruxo, Mago","Você tenta paralisar uma criatura que possa ver, interrompendo seus movimentos por meio de magia. Se o alvo não resistir, seu corpo fica incapaz de se mover e ele se torna vulnerável a ataques próximos, enquanto a concentração sustenta o efeito.",save="Sabedoria; falha: Paralisado.",rules="O alvo repete o teste ao final de cada turno. Ataques a até 1,5 m são acertos críticos se acertarem.",up="Afeta uma criatura adicional por nível do espaço acima do 5º."),
        sp("5e-telecinese","Telecinese",5,"Transmutação","1 ação","18 m","V, S","Concentração, até 10 minutos","Feiticeiro, Mago","Você manipula criaturas ou objetos à distância usando a força da mente. Pode mover um alvo pelo ar, deslocar objetos pesados ou exercer pressão contínua sobre algo que esteja ao alcance, ajustando a força e o controle conforme a natureza do alvo.",rules="Ao conjurar e como sua ação em cada rodada, escolha uma criatura ou objeto que possa ver no alcance; pode manter o alvo ou escolher outro. Criatura: tente mover uma criatura Enorme ou menor fazendo um teste de habilidade com seu atributo de conjuração, contestado pelo teste de Força dela. Se vencer, mova-a até 9 m em qualquer direção, inclusive para cima, sem ultrapassar o alcance; ela fica Impedida pelo agarrão telecinético até o fim do seu próximo turno, e uma criatura erguida fica suspensa no ar. Nos turnos seguintes, use sua ação para repetir o teste e manter o agarrão. Objeto: pode mover um objeto de até 450 kg até 9 m em qualquer direção; se não estiver sendo vestido ou carregado, o movimento é automático. Se estiver sendo vestido ou carregado, faça o teste de habilidade com seu atributo de conjuração contestado pelo teste de Força de quem o carrega. Você também pode manipular objetos com precisão, como abrir portas e recipientes, guardar ou retirar itens de recipientes abertos e despejar líquidos de frascos."),
        sp("5e-muralha-forca","Muralha de Força",5,"Evocação","1 ação","36 m","V, S, M (pó de gema transparente triturada)","Concentração, até 10 minutos","Mago","Uma parede invisível de força surge em uma orientação escolhida.",area="Domo ou esfera de até 3 m de raio, ou dez painéis contíguos de 3 m × 3 m.",rules="A parede tem 6 mm de espessura, impede a passagem física e não pode ser destruída por meios comuns. Desintegrar a destrói."),
        sp("5e-muralha-pedra","Muralha de Pedra",5,"Evocação","1 ação","36 m","V, S, M (bloco de granito)","Concentração, até 10 minutos","Druida, Mago","Você faz surgir uma parede de pedra sólida em pontos escolhidos, formando uma barreira duradoura que pode proteger aliados, dividir uma área ou bloquear uma passagem. Os segmentos podem ser organizados em diferentes formatos, permitindo adaptar a construção às necessidades do terreno.",area="Dez painéis contíguos de 3 m × 3 m e 15 cm de espessura; alternativamente, painéis de 3 m × 6 m com 7,5 cm de espessura.",rules="Se a parede atravessar o espaço de uma criatura ao surgir, ela é empurrada para um dos lados, à sua escolha. Se uma criatura ficar cercada por todos os lados pela parede ou pela parede e outra superfície sólida, pode fazer um teste de Destreza; em sucesso, usa sua Reação para se mover até seu deslocamento e sair do cerco. A parede precisa se fundir e ter apoio sólido em pedra existente; pode formar rampas ou pontes. Para vãos maiores que 6 m, reduza pela metade o tamanho de cada painel para criar apoios. Cada painel tem CA 15 e 30 PV por polegada de espessura; reduzir um painel a 0 PV o destrói e pode derrubar painéis conectados, a critério do Mestre. Se mantiver Concentração durante toda a duração, a parede se torna permanente e não pode ser dissipada; caso contrário, desaparece quando a magia termina."),
        sp("5e-relampago-encadeado","Relâmpago em Cadeia",6,"Evocação","1 ação","45 m","V, S, M (pelo, haste de âmbar, vidro ou cristal e três pinos de prata)","Instantânea","Feiticeiro, Mago","Um raio atinge um alvo e salta para outras criaturas próximas.",damage="10d8 de dano elétrico por alvo.",save="Destreza; metade do dano em sucesso.",rules="O raio inicial salta para até três alvos adicionais a até 9 m do primeiro.",up="Um alvo adicional por nível do espaço acima do 6º."),
        sp("5e-circulo-da-morte","Círculo da Morte",6,"Necromancia","1 ação","45 m","V, S, M (pérola negra triturada de 500 PO)","Instantânea","Feiticeiro, Bruxo, Mago","Uma esfera de energia negativa se expande a partir de um ponto escolhido dentro do alcance e afeta todas as criaturas na área.",area="Esfera de 18 m de raio",damage="8d6 de dano necrótico.",save="Constituição; metade em sucesso.",up="+2d6 por nível acima do 6º."),
        sp("5e-desintegrar","Desintegrar",6,"Transmutação","1 ação","18 m","V, S, M (pedra-ímã e pó)","Instantânea","Feiticeiro, Mago","Um raio verde atinge criatura, objeto ou criação de força mágica.",damage="10d6 + 40 de dano de força.",save="Destreza; sucesso: nenhum dano.",rules="Uma criatura faz um teste de resistência de Destreza; em falha, sofre 10d6 + 40 de dano de força, e, se esse dano a reduzir a 0 PV, ela e tudo o que veste ou carrega, exceto itens mágicos, são reduzidos a pó cinzento. Ela só pode ser restaurada por Ressurreição Verdadeira ou Desejo. Objetos não mágicos Grandes ou menores e criações de força mágica são desintegrados automaticamente; para objetos Enormes ou maiores, a magia desintegra apenas uma porção de 3 m cúbicos. Itens mágicos não são afetados.",up="+3d6 por nível acima do 6º."),
        sp("5e-globo-invulnerabilidade","Globo de Invulnerabilidade",6,"Abjuração","1 ação","Pessoal","V, S, M (uma conta de vidro ou cristal que se estilhaça quando a magia termina)","1 minuto","Feiticeiro, Mago","Uma barreira imóvel envolve você e bloqueia magias de baixo círculo.",area="Esfera de 3 m de raio centrada em você.",rules="A barreira é imóvel. Magias de 5º círculo ou inferior conjuradas de fora não afetam criaturas ou objetos dentro dela, mesmo quando usam um espaço de magia superior; a área interna também é excluída das áreas dessas magias. Ao conjurar com um espaço de 7º círculo ou superior, a barreira bloqueia magias de um círculo adicional por nível acima do 6º."),
        sp("5e-raio-solar","Raio Solar",6,"Evocação","1 ação","Pessoal","V, S, M (lente de aumento)","Concentração, até 1 minuto","Druida, Feiticeiro, Mago","Você concentra luz solar em um feixe brilhante que irrompe de sua mão e percorre uma linha extensa. A energia radiante fere criaturas atingidas e pode cegá-las temporariamente, tornando a magia especialmente eficaz contra inimigos reunidos diante de você.",area="Linha de 18 m por 1,5 m",damage="6d8 de dano radiante.",save="Constituição; sucesso: metade do dano e evita a cegueira. Mortos-Vivos e Limos têm Desvantagem.",rules="Uma criatura que falhe fica Cega até o início do seu próximo turno e repete o teste ao final de cada turno, encerrando a cegueira em sucesso. A luz é luz solar. Enquanto mantiver Concentração, você pode usar uma ação em um turno posterior para criar outra linha de luz."),
        sp("5e-bola-fogo-retardada","Bola de Fogo Retardada",7,"Evocação","1 ação","45 m","V, S, M (guano de morcego e enxofre)","Concentração, até 1 minuto","Feiticeiro, Mago","Você cria uma conta de fogo que permanece suspensa e acumula energia enquanto aguarda sua detonação. Pode manter a esfera sob controle e liberar a explosão no momento escolhido, aumentando o perigo da descarga conforme o tempo de espera permitido pela magia.",area="Esfera de 6 m de raio",damage="12d6 de fogo inicial; +1d6 ao fim de cada turno, até 22d6.",save="Destreza; metade em sucesso.",rules="A conta pode ser tocada ou arremessada. Quando a magia termina, explode no ponto em que estiver."),
        sp("5e-eterealidade","Eterealidade",7,"Transmutação","1 ação","Pessoal","V, S","Até 8 horas","Bardo, Clérigo, Feiticeiro, Bruxo, Mago","Você atravessa os limites do mundo material e assume uma forma no Plano Etéreo, onde pode observar o plano de origem sem interagir normalmente com ele. A magia permite explorar regiões inacessíveis e atravessar obstáculos físicos, mas exige atenção ao tempo e às condições para retornar.",rules="Você entra na Fronteira Etérea, move-se em qualquer direção e vê o plano de origem em tons de cinza. Não pode afetar nem ser afetado por criaturas do plano material e pode atravessar objetos sólidos."),
        sp("5e-tempestade-fogo","Tempestade de Fogo",7,"Evocação","1 ação","45 m","V, S","Instantânea","Clérigo, Druida, Feiticeiro","Você invoca uma tempestade de chamas que cobre a região escolhida e faz o fogo irromper em colunas intensas. A magia atinge uma grande área, contorna certas proteções e transforma o terreno em uma zona de destruição ardente.",area="Até dez cubos de 3 m.",damage="7d10 de dano de fogo.",save="Destreza; metade em sucesso.",rules="Organize os cubos como desejar, mas cada cubo deve compartilhar ao menos uma face com outro cubo. O fogo também danifica objetos na área e incendeia objetos inflamáveis que não estejam sendo vestidos ou carregados. Você pode escolher que a vida vegetal na área não seja afetada."),
        sp("5e-dedo-da-morte","Dedo da Morte",7,"Necromancia","1 ação","18 m","V, S","Instantânea","Feiticeiro, Bruxo, Mago","Você lança energia necrótica contra uma criatura que possa ver.",damage="7d8 + 30 de dano necrótico.",save="Constituição; metade em sucesso.",rules="Um humanoide morto por esta magia se ergue no início do seu próximo turno como Zumbi sob seu controle permanente."),
        sp("5e-gaiola-forca","Gaiola de Força",7,"Evocação","1 ação","30 m","V, S, M (pó de rubi de 1.500 PO, consumido)","1 hora","Bardo, Bruxo, Mago","Uma prisão invisível de força mágica surge ao redor da área escolhida.",area="Gaiola de até 6 m de lado ou caixa sólida de até 3 m de lado.",rules="A caixa sólida impede matéria; a gaiola possui barras. Teleporte ou viagem planar exige teste de resistência de Carisma."),
        sp("5e-mudanca-plano","Mudança de Plano",7,"Conjuração","1 ação","Toque","V, S, M (haste bifurcada de 250 PO, sintonizada a um plano)","Instantânea","Clérigo, Druida, Feiticeiro, Bruxo, Mago","Você e criaturas voluntárias tocam uma haste e atravessam para outro plano.",rules="Uma criatura involuntária exige ataque mágico corpo a corpo e teste de resistência de Carisma para evitar ser enviada ao plano escolhido."),
        sp("5e-esguicho-prismatico","Esguicho Prismático",7,"Evocação","1 ação","Pessoal","V, S","Instantânea","Bardo, Feiticeiro, Mago","Você libera oito raios de luz colorida em um cone diante de si. Cada feixe manifesta uma energia diferente e pode produzir efeitos variados sobre as criaturas atingidas, fazendo da magia uma ofensiva imprevisível que combina diferentes formas de dano e debilitamento.",area="Cone de 18 m",damage="O raio vermelho, laranja, amarelo ou azul pode causar 10d6 de dano do tipo correspondente.",save="O teste varia conforme a cor: Destreza, Constituição ou outros efeitos.",rules="Role 1d8 para cada criatura na área; o resultado determina cor e efeito: dano elemental, veneno, contenção, cegueira ou banimento."),
        sp("5e-inverter-gravidade","Inverter a Gravidade",7,"Transmutação","1 ação","30 m","V, S, M (pedra-ímã e limalha de ferro)","Concentração, até 1 minuto","Druida, Feiticeiro, Mago","A gravidade se inverte em um cilindro e faz criaturas e objetos caírem para cima.",area="Cilindro de 15 m de raio e 30 m de altura.",save="Destreza; sucesso: a criatura pode agarrar um objeto fixo que alcance e evitar a queda para cima.",rules="Criaturas e objetos que não estejam ancorados ao chão caem para cima até o topo do cilindro. Se encontrarem um teto ou objeto fixo, atingem-no como em uma queda normal. Se alcançarem o topo sem atingir nada, ficam suspensos até a magia terminar; então caem de volta."),
        sp("5e-dominar-monstro","Dominar Monstro",8,"Encantamento","1 ação","18 m","V, S","Concentração, até 1 hora","Bardo, Feiticeiro, Bruxo, Mago","Você tenta assumir o controle mental de uma criatura que possa ver, estabelecendo uma ligação telepática que permite transmitir comandos. O alvo pode resistir à influência, mas, enquanto estiver dominado, suas ações podem ser direcionadas conforme as instruções que receber.",save="Sabedoria; Vantagem se você ou seus aliados estiverem lutando contra ela.",rules="Em falha, o alvo fica Enfeitiçado. Enquanto vocês estiverem no mesmo plano, há um elo telepático que permite emitir comandos sem gastar ação; o alvo faz o melhor possível para obedecer em seu turno. Se concluir uma ordem e não receber outra, age como quiser e prioriza a própria proteção. Você pode usar sua Reação para comandá-lo a usar uma Reação, mas também gasta sua própria Reação. Sempre que sofrer dano, o alvo repete o teste de resistência e encerra a magia em sucesso.",up="Com espaço de 9º círculo, a duração da Concentração passa a 8 horas."),
        sp("5e-terremoto","Terremoto",8,"Evocação","1 ação","150 m","V, S, M (terra, rocha e argila)","Concentração, até 1 minuto","Clérigo, Druida, Feiticeiro","Você provoca um tremor violento no solo ao redor do ponto escolhido. A terra se rompe, estruturas podem sofrer danos e criaturas na região precisam lidar com o terreno instável, que pode abrir fissuras e derrubar aqueles que não mantiverem o equilíbrio.",area="Círculo de 30 m de raio.",save="Destreza para evitar ficar Caído ou cair em fissuras; Constituição para manter Concentração de criaturas no chão.",rules="O solo na área torna-se Terreno Difícil. Cada criatura no chão que esteja Concentrando faz um teste de Constituição; em falha, perde a Concentração. Quando a magia é conjurada e ao final de cada um dos seus turnos enquanto mantiver a Concentração, cada criatura no chão faz um teste de Destreza; em falha, fica Caída. No início do seu próximo turno, abrem-se 1d6 fissuras em locais determinados pelo Mestre; cada uma tem profundidade de 1d10 × 3 m, largura de 3 m e atravessa a área de uma borda à outra. Uma criatura no local de uma fissura faz um teste de Destreza ou cai nela; em sucesso, acompanha a borda enquanto ela se abre. Uma fissura sob uma estrutura faz com que ela desabe automaticamente. Estruturas em contato com o solo sofrem 50 de dano contundente quando a magia é conjurada e no início de cada um dos seus turnos até a magia terminar. Quando uma estrutura chega a 0 PV, desaba. Criaturas a até metade da altura da estrutura fazem um teste de Destreza; em falha, sofrem 5d6 de dano contundente, ficam Caídas e Soterradas nos escombros, exigindo uma ação e um teste de Força (Atletismo) CD 20 para escapar. Em sucesso, sofrem metade do dano e não ficam Caídas nem Soterradas."),
        sp("5e-nuvem-incendiaria","Nuvem Incendiária",8,"Conjuração","1 ação","45 m","V, S","Concentração, até 1 minuto","Feiticeiro, Mago","Uma nuvem de fumaça incandescente envolve a área e queima criaturas.",area="Esfera de 6 m de raio.",damage="10d8 de dano de fogo quando a nuvem surge, quando a criatura entra na área pela primeira vez em um turno ou quando termina o turno nela.",save="Destreza; metade do dano em sucesso.",rules="A nuvem é Pesadamente Obscurecida, espalha-se ao redor de esquinas e dura enquanto mantiver a Concentração ou até que um vento de velocidade moderada ou maior (pelo menos 16 km/h) a disperse. Quando surge, cada criatura na área faz o teste de Destreza; também faz o teste quando entra na área pela primeira vez em um turno ou termina o turno nela. No início de cada um dos seus turnos, a nuvem se move 3 m diretamente para longe de você em uma direção à sua escolha."),
        sp("5e-palavra-poder-atordoar","Palavra de Poder: Atordoar",8,"Encantamento","1 ação","18 m","V","Instantânea","Bardo, Feiticeiro, Bruxo, Mago","Você profere uma palavra de poder que sobrecarrega a mente de uma criatura.",save="Constituição ao final de cada turno para encerrar Atordoado.",rules="Se o alvo tiver 150 PV ou menos, fica Atordoado; acima desse limite, nada acontece."),
        sp("5e-portao","Portão",9,"Conjuração","1 ação","18 m","V, S, M (diamante de 5.000 PO)","Concentração, até 1 minuto","Clérigo, Feiticeiro, Mago","Você abre um portal que liga um espaço desocupado a um local preciso em outro plano.",area="Abertura circular de 1,5 m a 6 m de diâmetro, orientável em qualquer direção.",rules="A passagem tem frente e verso em cada plano, mas só pode ser atravessada pela frente; quem passa surge no espaço desocupado mais próximo do outro lado. Divindades e governantes planares podem impedir a abertura em sua presença ou domínio. Ao conjurar, você pode dizer o nome exato de uma criatura específica; pseudônimo, título ou apelido não funciona. Se ela estiver em outro plano, o portal abre perto dela e a puxa para o espaço desocupado mais próximo do seu lado. Isso não lhe dá controle ou poder especial sobre a criatura: ela não se torna sua aliada nem é obrigada a cooperar; pode ir embora, atacar ou ajudar, conforme o Mestre decidir."),
        sp("5e-enxame-meteoros","Enxame de Meteoros",9,"Evocação","1 ação","1,6 km","V, S","Instantânea","Feiticeiro, Mago","Você invoca meteoros flamejantes que despencam em quatro pontos escolhidos. Cada esfera explode ao atingir o solo, espalhando fogo e impacto em áreas distintas, permitindo devastar uma região ampla ou separar a ofensiva entre diferentes grupos de inimigos.",area="Quatro esferas de 12 m de raio.",damage="20d6 de fogo + 20d6 de concussão.",save="Destreza; metade em sucesso.",rules="Uma criatura dentro de mais de uma esfera sofre dano apenas uma vez."),
        sp("5e-palavra-poder-matar","Palavra de Poder: Matar",9,"Encantamento","1 ação","18 m","V","Instantânea","Bardo, Feiticeiro, Bruxo, Mago","Você profere uma palavra que tenta encerrar a vida de uma criatura visível.",rules="Se o alvo tiver 100 PV ou menos, morre instantaneamente. Acima desse limite, não sofre efeito."),
        sp("5e-parar-tempo","Parar o Tempo",9,"Transmutação","1 ação","Pessoal","V","Instantânea","Feiticeiro, Mago","Você interrompe brevemente o fluxo do tempo para todas as criaturas, exceto você.",rules="Você realiza 1d4 + 1 turnos consecutivos, usando ações e deslocamento normalmente. A magia termina se uma ação sua ou qualquer efeito criado por você afetar outra criatura ou um objeto vestido ou carregado por outra pessoa. Também termina se você se afastar mais de 305 m do local em que a conjurou."),
        sp("5e-erguer-mortos","Erguer os Mortos",5,"Necromancia","1 hora","Toque","V, S, M (diamante de pelo menos 500 PO, consumido)","Instantânea","Bardo, Clérigo, Paladino","Você canaliza energia vital para restaurar uma criatura que morreu recentemente. A magia pode trazer o alvo de volta à vida, mas o retorno é exigente e não apaga automaticamente as consequências da morte, ferimentos ou condições que ainda afetem o corpo.",damage="A criatura retorna com 1 PV.",rules="O alvo deve estar morto há no máximo 10 dias e não pode ter sido morto-vivo ao morrer. Neutraliza venenos que o afetavam no momento da morte.")
    )
}


private fun nextSpellBatch(edition: String): List<LibrarySpell> {
    val source = if (edition == "5.5e") "SRD 5.2.1 (2024), resumo mecânico em português" else "SRD 5.1 (2014), resumo mecânico em português"
    fun sp(
        id: String, name: String, level: Int, school: String, time: String, range: String,
        components: String, duration: String, classes: String, description: String,
        area: String? = null, damage: String? = null, save: String? = null,
        attack: String? = null, mechanics: String? = null, higher: String? = null
    ) = LibrarySpell(
        id = id, name = name, level = level, school = school, castingTime = time,
        range = range, components = components, duration = duration, classes = classes,
        description = description, source = source, areaOfEffect = area,
        damageOrHealing = damage, savingThrow = save, attack = attack,
        mechanics = mechanics, higherLevels = higher
    )

    return if (edition == "5.5e") listOf(
        sp("55-respingos-acidos", "Respingos Ácidos", 0, "Evocação", "1 ação", "18 m",
            "V, S", "Instantânea", "Feiticeiro, Mago",
            "Você cria uma bolha ácida em um ponto dentro do alcance; ela explode e atinge todas as criaturas próximas.",
            area = "Esfera de 1,5 m de raio centrada em um ponto dentro do alcance.",
            damage = "1d6 de dano ácido.",
            save = "Destreza; falha: sofre 1d6 de dano ácido.",
            mechanics = "Cada criatura na esfera faz seu próprio teste de resistência de Destreza. A magia não seleciona uma ou duas criaturas individualmente: ela afeta todas as criaturas dentro da esfera.",
            higher = "2d6 no nível 5, 3d6 no nível 11 e 4d6 no nível 17."),
        sp("55-olho-arcano", "Olho Arcano", 4, "Adivinhação", "1 ação", "9 m",
            "V, S, M (um pouco de pelo de morcego)", "Concentração, até 1 hora", "Mago",
            "Você cria um olho mágico invisível que observa lugares distantes.",
            mechanics = "O olho flutua e pode mover-se até 9 m por turno. Você recebe informações visuais por ele e enxerga no escuro a até 9 m. Barreiras sólidas impedem sua passagem."),
        sp("55-tranca-arcana", "Tranca Arcana", 2, "Abjuração", "1 ação", "Toque",
            "V, S, M (pó de ouro de 25 PO)", "Até ser dissipada", "Mago",
            "Você protege magicamente uma porta, janela, portão ou recipiente fechado. O objeto torna-se mais difícil de abrir e pode reconhecer criaturas autorizadas, enquanto tentativas de violar a proteção são dificultadas pela força do encantamento.",
            mechanics = "A CD para arrombar ou abrir à força aumenta em 10. Você e criaturas designadas podem abri-la normalmente. Arrombar suprime o efeito por 10 minutos."),
        sp("55-augurio", "Augúrio", 2, "Adivinhação", "1 minuto (ritual)", "Pessoal",
            "V, S, M (varetas, ossos ou cartas valendo 25 PO)", "Instantânea",
            "Clérigo, Druida, Mago",
            "Você recebe um presságio sobre uma ação que pretende realizar em até 30 minutos.",
            mechanics = "A resposta indica Weal (bom resultado), Woe (mau resultado), Weal and Woe (ambos) ou Nothing (sem resultado especialmente bom ou ruim). Conjurações repetidas antes de um descanso longo podem produzir leituras aleatórias."),
        sp("55-desventura", "Perdição", 1, "Encantamento", "1 ação", "9 m",
            "V, S, M (uma gota de sangue)", "Concentração, até 1 minuto", "Bardo, Clérigo, Bruxo",
            "Até três criaturas que você possa ver ficam marcadas por azar.",
            save = "Carisma; falha: o alvo subtrai 1d4 de jogadas de ataque e testes de resistência.",
            mechanics = "A penalidade se aplica às jogadas de ataque e aos testes de resistência enquanto a magia durar.",
            higher = "Afeta uma criatura adicional por nível do espaço acima do 1º."),
        sp("55-banimento", "Banimento", 4, "Abjuração", "1 ação", "9 m",
            "V, S, M (um item desagradável ao alvo)", "Concentração, até 1 minuto",
            "Clérigo, Paladino, Feiticeiro, Bruxo, Mago",
            "Você tenta remover uma criatura que possa ver do plano em que se encontra, enviando-a temporariamente para um semiplano inofensivo ou para seu plano de origem. O efeito pode retirar um inimigo decisivo do combate ou devolver uma criatura extraplanar ao lugar de onde veio.",
            save = "Carisma; falha: o alvo é banido.",
            mechanics = "Uma criatura nativa de outro plano retorna ao seu plano natal. Uma criatura nativa do plano atual é enviada a um semiplano inofensivo e fica Incapacitada. Se a Concentração durar toda a duração, o banimento se torna permanente para uma criatura de outro plano. Uma criatura nativa do plano em que a magia foi conjurada retorna quando a magia termina."),
        sp("55-sinal-de-esperanca", "Sinal de Esperança", 3, "Abjuração", "1 ação", "9 m",
            "V, S", "Concentração, até 1 minuto", "Clérigo",
            "Você concede esperança e resistência espiritual a criaturas escolhidas.",
            mechanics = "Escolha qualquer número de criaturas que possa ver dentro do alcance. Elas têm Vantagem em testes de resistência de Sabedoria e contra a morte, e recuperam o máximo possível de PV sempre que receberem cura."),
                sp("55-tentaculos-negros", "Tentáculos Negros", 4, "Conjuração", "1 ação", "27 m",
            "V, S, M (um tentáculo de polvo ou lula)", "Concentração, até 1 minuto", "Mago",
            "Tentáculos negros cobrem o solo e agarram criaturas numa área.",
            area = "Quadrado de 6 m de lado.",
            damage = "3d6 de dano contundente quando a criatura falha no teste de resistência.",
            save = "Força; falha: sofre dano e fica Contida.",
            mechanics = "A área é Terreno Difícil. Cada criatura na área faz o teste quando a magia surge, ao entrar nela ou ao terminar o turno nela; cada criatura só faz esse teste uma vez por turno. Em falha, sofre 3d6 de dano contundente e fica Contida até a magia terminar. Uma criatura Contida pode usar uma ação para fazer um teste de Força (Atletismo) contra sua CD de magia e encerrar a condição em sucesso."),
        sp("55-murchar", "Murchar", 4, "Necromancia", "1 ação", "9 m",
            "V, S", "Instantânea", "Druida, Feiticeiro, Bruxo, Mago",
            "Energia necrótica resseca a vitalidade de uma criatura visível.",
            damage = "8d8 de dano necrótico.",
            save = "Constituição; metade do dano em sucesso.",
            mechanics = "Uma criatura do tipo Planta faz o teste com Desvantagem. Uma Planta não mágica que não seja criatura murcha e morre automaticamente.",
            higher = "+1d8 por nível do espaço acima do 4º."),
        sp("55-piscar", "Piscar", 3, "Transmutação", "1 ação", "Pessoal",
            "V, S", "1 minuto", "Feiticeiro, Mago",
            "Você desloca seu corpo intermitentemente para o Plano Etéreo e retorna ao Plano Material de maneira imprevisível. Essa oscilação dificulta que inimigos o atinjam e pode fazer você desaparecer por instantes, embora não permita escolher livremente o momento de cada retorno.",
            mechanics = "Ao final de cada turno seu, role 1d20. Com 11 ou mais, desaparece até o início do próximo turno e surge no Plano Etéreo. No início do próximo turno, retorna a um espaço desocupado a até 3 m do ponto de onde desapareceu."),
        sp("55-desfoque", "Desfoque", 2, "Ilusão", "1 ação", "Pessoal",
            "V", "Concentração, até 1 minuto", "Feiticeiro, Mago",
            "Seu corpo fica visualmente distorcido, dificultando que criaturas acertem você.",
            mechanics = "Jogadas de ataque contra você têm Desvantagem. Uma criatura que não dependa da visão, como uma que use Visão às Cegas, não sofre essa penalidade."),
        sp("55-invocar-relampago", "Invocar Relâmpago", 3, "Conjuração", "1 ação", "36 m",
            "V, S", "Concentração, até 10 minutos", "Druida",
            "Uma nuvem de tempestade surge acima de você e dispara raios em pontos escolhidos.",
            area = "Nuvem cilíndrica de 18 m de raio e 3 m de altura; cada raio atinge criaturas a até 1,5 m do ponto escolhido.",
            damage = "3d10 de dano elétrico por raio.",
            save = "Destreza; metade do dano em sucesso.",
            mechanics = "Como ação, você chama outro raio no mesmo ponto ou em outro ponto sob a nuvem. Ao ar livre durante uma tempestade, o dano aumenta em 1d10.",
            higher = "+1d10 por nível do espaço acima do 3º."),
        sp("55-clarividencia", "Clarividência", 3, "Adivinhação", "10 minutos", "1,5 km",
            "V, S, M (foco de pelo menos 100 PO)", "Concentração, até 10 minutos",
            "Bardo, Clérigo, Feiticeiro, Mago",
            "Você cria um sensor invisível em um local familiar ou que consiga descrever com precisão. Por meio dele, pode observar ou escutar o ambiente à distância, usando a percepção remota para investigar uma sala, vigiar uma passagem ou reconhecer perigos antes de chegar.",
            mechanics = "Você escolhe ouvir ou ver através do sensor. Ele permanece no local durante a duração, não pode ser atacado nem interagir com o ambiente e só transmite o sentido escolhido. O sensor pode ser percebido por uma criatura capaz de vê-lo ou detectá-lo."),
        sp("55-nuvem-mortifera", "Nuvem Mortífera", 5, "Conjuração", "1 ação", "36 m",
            "V, S", "Concentração, até 10 minutos", "Feiticeiro, Mago",
            "Você cria uma nuvem tóxica de gás amarelo-esverdeado que se espalha pelo espaço e obscurece a visão. Criaturas expostas ao vapor sofrem os efeitos do veneno, enquanto a nuvem pode avançar pelo ambiente conforme as condições do vento.",
            area = "Esfera de 6 m de raio que se desloca 3 m para longe de você no início de cada turno.",
            damage = "5d8 de dano de veneno quando uma criatura começa o turno na nuvem.",
            save = "Constituição; metade do dano em sucesso.",
            mechanics = "A nuvem é Pesadamente Obscurecida e mais pesada que o ar. Um vento forte a dispersa.",
            higher = "+1d8 por nível do espaço acima do 5º."),
        sp("55-leque-colorido", "Leque de Cores", 1, "Ilusão", "1 ação", "Pessoal",
            "V, S, M (pó colorido ou areia)", "Instantânea", "Bardo, Feiticeiro, Mago",
            "Você libera um clarão de cores intensas em um cone diante de si. A explosão luminosa sobrecarrega a visão das criaturas próximas e pode deixá-las incapacitadas de enxergar por um breve período, criando uma oportunidade para escapar ou avançar.",
            area = "Cone de 4,5 m.",
            mechanics = "Role 6d10. O total é a quantidade de PV atuais de criaturas que a magia pode afetar, começando pela criatura com menos PV. Criaturas afetadas ficam Cegas até o final do próximo turno do conjurador."),
        sp("55-comunhao", "Comunhão", 5, "Adivinhação", "1 minuto (ritual)", "Pessoal",
            "V, S, M (incenso e água benta ou profana)", "1 minuto", "Clérigo",
            "Você entra em contato com sua divindade ou um representante divino e faz perguntas.",
            mechanics = "Faça até três perguntas que possam ser respondidas com Sim ou Não. Você recebe uma resposta verdadeira dentro do conhecimento da entidade contatada. Conjurações repetidas antes de um Descanso Longo podem resultar em ausência de resposta."),
        sp("55-comunhao-com-natureza", "Comunhão com a Natureza", 5, "Adivinhação", "1 minuto (ritual)", "Pessoal",
            "V, S", "Instantânea", "Druida, Patrulheiro",
            "Você se conecta aos espíritos da natureza para aprender sobre a região ao redor.",
            area = "Até 4,8 km ao ar livre; raio de 90 m em cavernas e outros ambientes naturais subterrâneos. A magia não funciona onde a natureza foi substituída por construções, como castelos ou povoados.",
            mechanics = "Escolha até três fatos entre localizações de povoados, portais planares, uma criatura de ND 10 ou superior entre os tipos especificados, o tipo predominante de planta, mineral ou Besta, e corpos d'água. Você aprende esses fatos sobre a área da magia."),
                sp("55-conjurar-animais", "Conjurar Animais", 3, "Conjuração", "1 ação", "18 m",
            "V, S", "Concentração, até 10 minutos", "Druida, Patrulheiro",
            "Espíritos da natureza surgem como uma matilha espectral e intangível de animais em um espaço desocupado que você possa ver dentro do alcance.",
            area = "Matilha Grande em espaço desocupado dentro do alcance.",
            damage = "3d10 de dano cortante.",
            save = "Destreza; falha: dano total.",
            mechanics = "A matilha é intangível. Quando você se move em seu turno, também pode mover a matilha até 9 m para um espaço desocupado que possa ver. Quando a matilha se move para até 3 m de uma criatura que você possa ver, ou quando uma criatura visível entra em um espaço a até 3 m dela ou termina o turno ali, você pode forçar essa criatura a fazer o teste de Destreza. Cada criatura só faz o teste uma vez por turno. Você tem Vantagem em testes de resistência de Força enquanto estiver a até 1,5 m da matilha.",
            higher = "+1d10 de dano por nível do espaço acima do 3º."),
                sp("55-contramagica", "Contramágica", 3, "Abjuração", "1 reação, quando vê uma criatura a até 18 m conjurando uma magia com componente V, S ou M", "18 m",
            "S", "Instantânea", "Feiticeiro, Bruxo, Mago",
            "Você tenta interromper uma criatura no processo de conjurar uma magia.",
            save = "Constituição; falha: a magia se dissipa sem efeito.",
            mechanics = "Em caso de falha, a magia é interrompida e a ação, ação bônus ou Reação usada para conjurá-la é desperdiçada. Se a magia interrompida foi conjurada usando um espaço, esse espaço não é gasto."),
        sp("55-fogo-das-fadas", "Fogo das Fadas", 1, "Evocação", "1 ação", "18 m",
            "V", "Concentração, até 1 minuto", "Bardo, Druida",
            "Você cobre uma área com luzes coloridas que delineiam criaturas e objetos. Os alvos que não resistirem passam a emitir brilho, tornando mais difícil esconder sua posição e permitindo que aliados os localizem mesmo quando tentam se ocultar ou aproveitar a escuridão.",
            area = "Cubo de 6 m.",
            save = "Destreza; falha: o alvo fica delineado por luz.",
            mechanics = "Ataques contra uma criatura delineada têm Vantagem se o atacante puder vê-la. O alvo não recebe benefício da condição Invisível."),
        sp("55-pressentir-futuro", "Pressentir o Futuro", 9, "Adivinhação", "1 minuto", "Toque",
            "V, S, M (uma pena de beija-flor)", "8 horas", "Bardo, Druida, Bruxo, Mago",
            "Você toca uma criatura voluntária e concede a ela uma visão sobrenatural do futuro próximo.",
            mechanics = "O alvo não pode ser Surpreendido e tem Vantagem em jogadas de ataque, testes de habilidade e testes de resistência. Outras criaturas têm Desvantagem nas jogadas de ataque contra o alvo.")
    ) else listOf(
        sp("5e-banimento", "Banimento", 4, "Abjuração", "1 ação", "18 m",
            "V, S, M (um item desagradável ao alvo)", "Concentração, até 1 minuto",
            "Clérigo, Paladino, Feiticeiro, Bruxo, Mago",
            "Você tenta enviar uma criatura que possa ver para outro plano.",
            save = "Carisma; falha: o alvo é banido.",
            mechanics = "Uma criatura nativa do plano atual é enviada a um semiplano inofensivo e fica Incapacitada; permanece lá até a magia terminar, quando reaparece no espaço que deixou ou no espaço desocupado mais próximo. Uma criatura nativa de outro plano retorna ao seu plano natal; se a magia terminar antes de 1 minuto, reaparece no espaço que deixou ou no espaço desocupado mais próximo. Se a Concentração durar o minuto completo, a criatura extraplanar não retorna.",
            higher = "Com espaço de 5º círculo ou superior, afeta uma criatura adicional para cada nível do espaço acima do 4º."),
        sp("5e-sinal-de-esperanca", "Sinal de Esperança", 3, "Abjuração", "1 ação", "9 m",
            "V, S", "Concentração, até 1 minuto", "Clérigo",
            "Você concede esperança e resistência espiritual a criaturas escolhidas.",
            mechanics = "Escolha qualquer número de criaturas que possa ver dentro do alcance. Elas têm Vantagem em testes de resistência de Sabedoria e contra a morte, e recuperam o máximo possível de PV sempre que receberem cura."),
        sp("5e-maldicao", "Maldição", 3, "Necromancia", "1 ação", "Toque",
            "V, S", "Concentração, até 1 minuto", "Bardo, Clérigo, Mago",
            "Você toca uma criatura e a envolve em uma maldição escolhida entre os efeitos disponíveis na magia. A influência pode prejudicar ataques, resistências ou capacidades do alvo, transformando uma criatura perigosa em um adversário menos eficiente enquanto a maldição permanecer ativa.",
            save = "Sabedoria; falha: o alvo fica amaldiçoado.",
            damage = "Uma opção causa 1d8 de dano necrótico adicional sempre que você acerta o alvo com um ataque.",
            mechanics = "Escolha uma habilidade para impor Desvantagem em testes e testes de resistência, impor Desvantagem nas jogadas de ataque contra você, forçar teste de Sabedoria no início do turno para perder a ação em falha ou causar 1d8 de dano necrótico adicional nos seus ataques."),
        sp("5e-tentaculos-negros", "Tentáculos Negros", 4, "Conjuração", "1 ação", "27 m",
            "V, S, M (um tentáculo de polvo ou lula)", "Concentração, até 1 minuto", "Mago",
            "Tentáculos negros cobrem o solo e agarram criaturas numa área.",
            area = "Quadrado de 6 m de lado; a área é Terreno Difícil.",
            damage = "3d6 de dano de concussão em falha no teste de Destreza.",
            save = "Destreza; falha: sofre dano e fica Impedido.",
            mechanics = "Uma criatura que entre na área pela primeira vez em um turno ou comece seu turno nela faz o teste de Destreza. Em falha, sofre o dano e fica Impedida pelos tentáculos até a magia terminar. Uma criatura Impedida pode usar uma ação para fazer um teste de Força ou Destreza contra sua CD de magia; em sucesso, liberta-se."),
        sp("5e-murchar", "Murchar", 4, "Necromancia", "1 ação", "9 m",
            "V, S", "Instantânea", "Druida, Feiticeiro, Bruxo, Mago",
            "Energia necrótica resseca a vitalidade de uma criatura visível.",
            damage = "8d8 de dano necrótico.",
            save = "Constituição; metade em sucesso.",
            mechanics = "Uma criatura Planta tem Desvantagem no teste. Uma Planta não mágica que não seja criatura murcha e morre automaticamente.",
            higher = "+1d8 por nível do espaço acima do 4º."),
        sp("5e-piscar", "Piscar", 3, "Transmutação", "1 ação", "Pessoal",
            "V, S", "1 minuto", "Feiticeiro, Mago",
            "Você desloca seu corpo intermitentemente para o Plano Etéreo e retorna ao Plano Material de maneira imprevisível. Essa oscilação dificulta que inimigos o atinjam e pode fazer você desaparecer por instantes, embora não permita escolher livremente o momento de cada retorno.",
            mechanics = "Ao final de cada turno seu, role 1d20. Com 11 ou mais, desaparece do plano atual e surge no Plano Etéreo; se já estiver no Plano Etéreo, a magia falha e a conjuração é desperdiçada. No início do próximo turno e quando a magia termina enquanto você está no Plano Etéreo, retorna a um espaço desocupado que possa ver a até 3 m do espaço de onde desapareceu. Se não houver espaço livre nesse alcance, surge no espaço desocupado mais próximo, escolhido aleatoriamente em caso de empate. Você pode encerrar a magia usando uma ação. Enquanto está no Plano Etéreo, vê e ouve o Plano Material em tons de cinza até 18 m; só pode afetar e ser afetado por criaturas no Plano Etéreo. Criaturas fora dele não podem perceber nem interagir com você, salvo se tiverem uma capacidade que permita isso."),
        sp("5e-desfoque", "Desfoque", 2, "Ilusão", "1 ação", "Pessoal",
            "V", "Concentração, até 1 minuto", "Feiticeiro, Mago",
            "Seu corpo fica visualmente distorcido, dificultando que criaturas acertem você.",
            mechanics = "Jogadas de ataque contra você têm Desvantagem. Uma criatura que não dependa da visão não sofre essa penalidade."),
        sp("5e-invocar-relampago", "Invocar Relâmpago", 3, "Conjuração", "1 ação", "36 m",
            "V, S", "Concentração, até 10 minutos", "Druida",
            "Uma nuvem de tempestade surge acima de você e dispara raios em pontos escolhidos.",
            area = "Nuvem cilíndrica de 18 m de raio e 3 m de altura; cada raio atinge criaturas a até 1,5 m do ponto escolhido.",
            damage = "3d10 de dano elétrico por raio.",
            save = "Destreza; metade em sucesso.",
            mechanics = "Como ação, chama outro raio no mesmo ponto ou em outro sob a nuvem. Ao ar livre durante tempestade, o dano aumenta em 1d10.",
            higher = "+1d10 por nível acima do 3º."),
        sp("5e-clarividencia", "Clarividência", 3, "Adivinhação", "10 minutos", "1,6 km",
            "V, S, M (foco de pelo menos 100 PO: chifre com joias para audição ou olho de vidro para visão)", "Concentração, até 10 minutos",
            "Bardo, Clérigo, Feiticeiro, Mago",
            "Você cria um sensor invisível em um local familiar ou que consiga descrever com precisão. Por meio dele, pode observar ou escutar o ambiente à distância, usando a percepção remota para investigar uma sala, vigiar uma passagem ou reconhecer perigos antes de chegar.",
            mechanics = "Você cria um sensor invisível em um local familiar (que já visitou ou viu) ou em um local evidente, mesmo que desconhecido, como atrás de uma porta, ao redor de uma esquina ou em um bosque. O sensor permanece no lugar durante a duração e não pode ser atacado nem receber interação. Ao conjurar, escolha visão ou audição; você usa esse sentido como se estivesse no espaço do sensor e pode trocar entre eles usando uma ação. Uma criatura que consiga ver o sensor, como alguém sob Ver o Invisível ou Visão Verdadeira, vê um orbe luminoso e intangível do tamanho de um punho."),
        sp("5e-leque-colorido", "Leque de Cores", 1, "Ilusão", "1 ação", "Pessoal",
            "V, S, M (pó colorido ou areia)", "Instantânea", "Feiticeiro, Mago",
            "Você libera um clarão de cores intensas em um cone diante de si. A explosão luminosa sobrecarrega a visão das criaturas próximas e pode deixá-las incapacitadas de enxergar por um breve período, criando uma oportunidade para escapar ou avançar.",
            area = "Cone de 4,5 m.",
            mechanics = "Role 6d10. O total é a quantidade de PV atuais de criaturas que a magia pode afetar, começando pela criatura com menos PV. Criaturas afetadas ficam Cegas até o final do próximo turno."),
        sp("5e-comunhao", "Comunhão", 5, "Adivinhação", "1 minuto (ritual)", "Pessoal",
            "V, S, M (incenso e um frasco de água benta ou profana)", "1 minuto", "Clérigo",
            "Você entra em contato com sua divindade ou representante divino e faz perguntas.",
            mechanics = "Você contata sua divindade ou um representante divino e faz até três perguntas que possam ser respondidas com Sim ou Não; deve fazê-las antes do fim da magia. Recebe uma resposta correta para cada pergunta. Seres divinos não são necessariamente oniscientes: uma pergunta além do conhecimento da entidade pode receber a resposta Incerto. Quando uma resposta de uma palavra puder induzir a erro ou contrariar os interesses da entidade, o Mestre pode responder com uma frase curta. Se conjurar a magia duas ou mais vezes antes de concluir seu próximo Descanso Longo, há uma chance cumulativa de 25% para cada conjuração após a primeira de não receber resposta; o Mestre faz essa rolagem em segredo."),
        sp("5e-comunhao-com-natureza", "Comunhão com a Natureza", 5, "Adivinhação", "1 minuto (ritual)", "Pessoal",
            "V, S", "Instantânea", "Druida, Patrulheiro",
            "Você se conecta aos espíritos da natureza para aprender sobre a região ao redor.",
            area = "Até 4,8 km ao ar livre; raio de 90 m em cavernas e outros ambientes naturais subterrâneos. A magia não funciona onde a natureza foi substituída por construções, como masmorras ou povoados.",
            mechanics = "Escolha até três fatos: terreno e corpos d'água; plantas, minerais, animais ou povos predominantes; celestiais, feéricos, ínferos, elementais ou mortos-vivos poderosos; influências de outros planos; ou edifícios. Você aprende os fatos escolhidos sobre a área da magia."),
        sp("5e-compulsao", "Compulsão", 4, "Encantamento", "1 ação", "9 m",
            "V, S", "Concentração, até 1 minuto", "Bardo",
            "Você força criaturas de sua escolha que possam ouvir você a se mover em uma direção.",
            save = "Sabedoria; criaturas que não podem ser Enfeitiçadas têm sucesso automático; em sucesso, não são afetadas; em falha, usam o máximo possível de deslocamento na direção indicada.",
            mechanics = "Criaturas escolhidas que você possa ver no alcance e que possam ouvir você fazem um teste de resistência de Sabedoria; uma criatura incapaz de ser Enfeitiçada tem sucesso automático. Enquanto a magia durar, você pode usar uma Ação Bônus em cada turno para escolher uma direção horizontal. Cada alvo afetado deve usar o máximo possível do próprio deslocamento para seguir essa direção no próximo turno, podendo realizar sua ação antes de se mover. Depois de se mover, pode repetir o teste de Sabedoria para encerrar o efeito. A criatura não é obrigada a entrar em um perigo obviamente mortal, como fogo ou um abismo, mas provoca Ataques de Oportunidade ao se mover na direção indicada."),
        sp("5e-conjurar-animais", "Conjurar Animais", 3, "Conjuração", "1 ação", "18 m",
            "V, S", "Concentração, até 1 hora", "Druida, Patrulheiro",
            "Você invoca espíritos que assumem a forma de bestas e lutam sob seu comando.",
            mechanics = "Espíritos feéricos assumem formas de bestas e surgem em espaços desocupados que você possa ver no alcance. Escolha uma opção: uma besta de ND 2 ou menor; duas bestas de ND 1 ou menor; quatro bestas de ND 1/2 ou menor; ou oito bestas de ND 1/4 ou menor. Cada besta também é considerada Feérica e desaparece ao chegar a 0 PV ou quando a magia termina. As criaturas são amistosas a você e seus companheiros. Role iniciativa para elas como um grupo, que tem seus próprios turnos. Elas obedecem a quaisquer comandos verbais que você der, sem exigir ação; sem comandos, defendem-se de criaturas hostis, mas não realizam ações.",
            higher = "Com espaço de 5º círculo, escolha duas vezes a quantidade de criaturas indicada pela opção. Com espaço de 7º círculo, escolha três vezes a quantidade. Com espaço de 9º círculo, escolha quatro vezes a quantidade."),
        sp("5e-conjurar-elemental", "Conjurar Elemental", 5, "Conjuração", "1 minuto", "27 m",
            "V, S, M (incenso queimando para ar, argila mole para terra, enxofre e fósforo para fogo, ou água e areia para água)", "Concentração, até 1 hora", "Druida, Mago",
            "Você invoca um elemental em um espaço desocupado dentro do alcance.",
            mechanics = "Escolha uma área de ar, terra, fogo ou água que preencha um cubo de 3 m dentro do alcance. Um elemental apropriado à área escolhida, de ND 5 ou menor, aparece em um espaço desocupado a até 3 m dela. Ele desaparece ao chegar a 0 PV ou quando a magia termina. O elemental é amistoso a você e seus companheiros, rola iniciativa e possui seus próprios turnos. Obedece aos comandos verbais que você emitir, sem exigir ação; sem comandos, defende-se de criaturas hostis, mas não realiza ações. Se sua Concentração for quebrada, o elemental não desaparece: você perde o controle, ele se torna hostil e pode atacar. Um elemental sem controle não pode ser dispensado e desaparece uma hora depois de ter sido invocado. O Mestre possui as estatísticas do elemental.",
            higher = "Ao conjurar com espaço de 6º círculo ou superior, o ND máximo do elemental aumenta em 1 para cada nível do espaço acima do 5º."),
        sp("5e-conjurar-seres-floresta", "Conjurar Seres da Floresta", 4, "Conjuração", "1 ação", "18 m",
            "V, S, M (baga de azevinho por criatura)", "Concentração, até 1 hora", "Druida, Patrulheiro",
            "Você invoca criaturas feéricas em espaços desocupados que possa ver.",
            mechanics = "Escolha uma criatura feérica de ND 2 ou menor, duas de ND 1 ou menor, quatro de ND 1/2 ou menor ou oito de ND 1/4 ou menor. Elas rolam iniciativa e obedecem a comandos verbais."),
        sp("5e-contato-outro-plano", "Contato com Outro Plano", 5, "Adivinhação", "1 minuto (ritual)", "Pessoal",
            "V", "1 minuto", "Bruxo, Mago",
            "Você contata mentalmente uma entidade de outro plano em busca de conhecimento.",
            save = "Inteligência CD 15; falha: 6d6 de dano psíquico e Insano até terminar um descanso longo.",
            mechanics = "Faça até cinco perguntas; para cada uma, a entidade responde com uma palavra, como Sim, Não, Talvez, Nunca, Irrelevante ou Incerto."),
        sp("5e-criar-comida-agua", "Criar Comida e Água", 3, "Conjuração", "1 ação", "9 m",
            "V, S", "Instantânea", "Clérigo, Paladino",
            "Você cria alimento e água suficientes para sustentar um grupo.",
            damage = "Cria 22,5 kg de comida e 114 litros de água.",
            mechanics = "A comida é simples, mas nutritiva, e a água é limpa. Quantidade suficiente para quinze humanoides ou cinco montarias por 24 horas."),
        sp("5e-criar-destruir-agua", "Criar ou Destruir Água", 1, "Transmutação", "1 ação", "9 m",
            "V, S, M (gota de água ou grãos de areia)", "Instantânea", "Clérigo, Druida",
            "Você manipula a água dentro do alcance, fazendo surgir água limpa em recipientes ou na forma de chuva, ou removendo a umidade de uma quantidade determinada. A magia é útil para abastecer uma expedição, apagar pequenas reservas de água ou alterar rapidamente as condições de um ambiente.",
            area = "Até 38 litros em recipiente aberto ou chuva/neblina em cubo de 9 m.",
            mechanics = "Ao criar, a água aparece no recipiente ou cai como chuva. Ao destruir, remove o mesmo volume ou dissipa neblina."),
                sp("55-animar-objetos","Animar Objetos",5,"Transmutação","1 ação","36 m","V, S","Concentração, até 1 minuto","Bardo, Feiticeiro, Mago","Você anima objetos não mágicos e os transforma em Constructos aliados que agem sob seu comando.",area="Quantidade máxima igual ao seu modificador de conjuração: Médio ou menor conta como 1; Grande, 2; Enorme, 3. O objeto não pode ser usado, carregado, fixado a uma superfície ou Colossal.",damage="Esmagar: Pequeno/Médio ou menor 1d4 + 3; Grande 2d6 + 3 + modificador de conjuração; Enorme 2d12 + 3 + modificador de conjuração, dano de Força.",attack="Ataque corpo a corpo; bônus igual ao seu modificador de ataque mágico, alcance 1,5 m.",mechanics="Cada objeto cria pernas e usa o bloco de estatísticas Objeto Animado; CA 15, deslocamento 9 m, PV 10 (Médio ou menor), 20 (Grande) ou 40 (Enorme), Imunidades a dano de veneno e psíquico e às condições Enfeitiçado, Exaustão, Amedrontado, Paralisado e Envenenado. Sentidos: Percepção às Cegas 9 m e Percepção passiva 6; compreende os idiomas que você conhece. Atributos: For 16 (+3), Des 10 (+0), Con 10 (+0), Int 3 (-4), Sab 3 (-4), Car 1 (-5); Bônus de Proficiência igual ao seu. São aliados seus e de seus aliados, compartilham sua iniciativa e agem imediatamente depois de você. Com uma ação bônus, comande mentalmente qualquer quantidade deles a até 150 m, emitindo a mesma ordem para todos ou ordens específicas. Sem comando, usam Esquivar e só se movem para evitar dano. Ao chegar a 0 PV, cada um retorna à forma de objeto e o dano excedente é transferido ao objeto.",higher="O dano de Pancada aumenta por nível acima do 5º: +1d4 para objeto Médio ou menor, +1d6 para Grande ou +1d12 para Enorme."),
                sp("55-animar-mortos","Animar Mortos",3,"Necromancia","1 minuto","3 m","V, S, M (gota de sangue, pedaço de carne e pitada de pó de osso)","Instantânea","Clérigo, Mago","Você anima uma pilha de ossos ou cadáver de um Humanoide Médio ou Pequeno como morto-vivo.",mechanics="Ossos se tornam um Esqueleto; um cadáver se torna um Zumbi. Em cada um de seus turnos, você pode usar uma ação bônus para comandar mentalmente qualquer criatura criada por esta magia que esteja a até 18 m; pode comandar várias ao mesmo tempo, dando a mesma ordem. Você define a ação e o movimento do próximo turno ou dá uma ordem geral. Sem ordens, a criatura usa Esquivar e só se move para evitar dano; uma ordem continua sendo seguida até a tarefa terminar. A criatura obedece por 24 horas; depois disso, deixa de seguir comandos. Para manter o controle por mais 24 horas, conjure a magia nela novamente antes do fim do prazo; isso reafirma o controle de até quatro criaturas animadas por esta magia, em vez de criar uma nova.",higher="Você anima ou reafirma o controle sobre duas criaturas mortas-vivas adicionais por nível do espaço acima do 3º; cada uma deve vir de um cadáver ou pilha de ossos diferente."),
                sp("55-encontrar-montaria","Encontrar Montaria",2,"Conjuração","1 ação","9 m","V, S","Instantânea","Paladino","Você invoca um ser sobrenatural que aparece como uma montaria leal em um espaço desocupado dentro do alcance.",mechanics="A montaria usa o bloco Montaria Sobrenatural e parece um animal Grande e montável à sua escolha. Escolha o tipo Celestial, Feérico ou Corruptor. Ela é aliada sua e de seus aliados, compartilha sua iniciativa e, enquanto você a monta, funciona como montaria controlada. Se você ficar Incapacitado, ela age imediatamente após seu turno e passa a agir por conta própria para protegê-lo. Desaparece ao chegar a 0 PV ou quando você morre, deixando no espaço tudo o que vestia ou carregava. Ao conjurar novamente, você escolhe recuperar a montaria desaparecida ou invocar outra. CA 10 + nível do espaço; PV 5 + 10 por nível, com um Dado de Vida d10 por nível; deslocamento 18 m e voo 18 m com espaço de 4º círculo ou superior. For 18 (+4), Des 12 (+1), Con 14 (+2), Int 6 (-2), Sab 12 (+1), Car 8 (-1); Percepção passiva 11; telepatia a 1,6 km somente com você. Vínculo Vital: quando você recupera PV por uma magia de 1º círculo ou superior, a montaria recupera a mesma quantidade se estiver a até 1,5 m. Pancada Sobrenatural: ataque corpo a corpo com bônus igual ao seu ataque mágico, alcance 1,5 m; causa 1d8 + nível do espaço de dano Radiante (Celestial), Psíquico (Feérico) ou Necrótico (Corruptor). Ação bônus especial, recuperada após Descanso Longo: Celestial cura uma criatura a até 1,5 m em 2d8 + nível do espaço PV; Feérico teleporta você e a montaria até 18 m; Corruptor força uma criatura que veja a até 18 m a fazer teste de Sabedoria contra sua CD de magia ou ficar Amedrontada até o fim do seu próximo turno.",higher="O nível do espaço usado define as estatísticas: CA 10 + nível do espaço; PV 5 + 10 por nível, com um Dado de Vida d10 por nível. Com espaço de 4º círculo ou superior, a montaria também recebe deslocamento de voo de 18 m.")
    )
}


private fun nextSpellBatch2(edition: String): List<LibrarySpell> {
    val source = if (edition == "5.5e") "SRD 5.2.1 (2024), resumo mecânico em português" else "SRD 5.1 (2014), resumo mecânico em português"
    fun s(id:String,n:String,l:Int,school:String,time:String,range:String,comp:String,dur:String,classes:String,desc:String,
          area:String?=null,damage:String?=null,save:String?=null,rules:String?=null,up:String?=null)=LibrarySpell(
        id=id,name=n,level=l,school=school,castingTime=time,range=range,components=comp,duration=dur,classes=classes,
        description=desc,source=source,areaOfEffect=area,damageOrHealing=damage,savingThrow=save,mechanics=rules,higherLevels=up
    )
    return if(edition=="5.5e") listOf(
        s("55-bencao","Bênção",1,"Encantamento","1 ação","9 m","V, S, M (gota de água benta)","Concentração, até 1 minuto","Clérigo, Paladino","Você invoca uma proteção divina e escolhe até três criaturas dentro do alcance para receber sua bênção. A influência sagrada acompanha os beneficiados e os ajuda a superar momentos decisivos, tornando seus ataques e resistências mais confiáveis.",rules="Sempre que o alvo fizer uma jogada de ataque ou teste de resistência, pode rolar 1d4 e somar ao resultado.",up="Afeta uma criatura adicional por nível do espaço acima do 1º."),
        s("55-comando","Comando",1,"Encantamento","1 ação","18 m","V","Instantânea","Bardo, Clérigo, Paladino","Você profere uma palavra de comando a uma criatura que possa ver dentro do alcance.",save="Sabedoria; falha: o alvo segue o comando no próximo turno.",rules="Escolha uma palavra: Aproximar (move-se pela rota mais curta e direta até você, encerrando o turno ao chegar a 1,5 m); Largar (solta o que segura e encerra o turno); Fugir (usa o turno para se afastar pelo meio mais rápido disponível); Deitar (fica Caído e encerra o turno); Parar (não se move e não realiza ação nem ação bônus).",up="Afeta uma criatura adicional por nível do espaço acima do 1º."),
        s("55-santuario","Santuário",1,"Abjuração","1 ação bônus","9 m","V, S, M (fragmento de vidro de um espelho)","1 minuto","Clérigo","Você protege uma criatura dentro do alcance contra ataques e magias que causam dano.",save="Sabedoria; falha: o atacante deve escolher outro alvo ou perde o ataque ou a magia.",rules="Uma criatura que escolha o protegido como alvo de uma jogada de ataque ou de uma magia que cause dano deve fazer o teste. A magia não protege contra efeitos de área. Cada criatura só faz esse teste uma vez por turno. O efeito termina se o protegido fizer uma jogada de ataque, conjurar uma magia ou causar dano."),
        s("55-passo-longo","Passos Largos",1,"Transmutação","1 ação","Toque","V, S, M (pitada de terra)","1 hora","Bardo, Druida, Patrulheiro, Mago","Você toca uma criatura e aumenta seu deslocamento em 3 m durante a duração.",rules="O aumento se aplica ao deslocamento da criatura até o fim da magia.",up="Você pode escolher uma criatura adicional por nível do espaço acima do 1º."),
        s("55-bom-fruto","Bom Fruto",1,"Transmutação","1 ação","Toque","V, S, M (ramo de visco)","Instantânea","Druida, Patrulheiro","Você faz surgir até dez frutos encantados, cada um carregado com uma pequena reserva de energia restauradora. Os frutos podem ser distribuídos ao grupo, consumidos quando necessário e também oferecem alimento suficiente para sustentar uma criatura durante um dia.",damage="Cada fruto restaura 1 PV.",rules="Uma criatura pode usar uma ação para comer um fruto, que também fornece nutrição suficiente para um dia."),
        s("55-sem-rastros","Passos sem Pegadas",2,"Abjuração","1 ação","Pessoal","V, S, M (cinzas de visco queimado)","Concentração, até 1 hora","Druida, Patrulheiro","Você irradia uma aura que oculta os passos de você e de seus companheiros.",area="Emanação de 9 m a partir de você.",rules="Enquanto estiver na Emanação, você e cada criatura que escolher recebem +10 nos testes de Destreza (Furtividade) e não deixam rastros."),
        s("55-localizar-objeto","Localizar Objeto",2,"Adivinhação","1 ação","Pessoal","V, S, M (galho bifurcado)","Concentração, até 10 minutos","Bardo, Clérigo, Druida, Paladino, Patrulheiro, Mago","Você descreve ou nomeia um objeto familiar e sente a direção de sua localização se ele estiver a até 300 m.",rules="Se o objeto estiver em movimento, você também sente a direção em que se desloca. A magia pode localizar um objeto específico que você conheça e tenha visto de perto, a até 9 m, ao menos uma vez; alternativamente, localiza o objeto mais próximo de um tipo descrito. Qualquer espessura de chumbo que bloqueie um caminho direto entre você e o objeto impede a localização."),
        s("55-protecao-veneno","Proteção contra Veneno",2,"Abjuração","1 ação","Toque","V, S","1 hora","Clérigo, Druida, Patrulheiro","Você toca uma criatura e neutraliza o veneno que já esteja agindo em seu corpo. Depois, uma proteção residual fortalece o organismo do alvo contra novas toxinas e reduz a ameaça de danos causados por venenos durante a duração.",rules="Se o alvo estiver Envenenado, neutralize o veneno. Durante a duração, tem Vantagem em testes para evitar ou encerrar Envenenado e Resistência a dano de veneno."),
        s("55-silencio","Silêncio",2,"Ilusão","1 ação ou ritual","36 m","V, S","Concentração, até 10 minutos","Bardo, Clérigo, Patrulheiro","Você cria uma esfera na qual nenhum som pode ser criado ou atravessar.",area="Esfera de 6 m de raio.",rules="Criaturas e objetos inteiramente na esfera são imunes a dano trovejante e ficam surdos. Não é possível conjurar magias com componente verbal na área."),
        s("55-crescimento-espinhos","Crescer Espinhos",2,"Transmutação","1 ação","45 m","V, S, M (sete espinhos afiados)","Concentração, até 10 minutos","Druida, Patrulheiro","O solo se transforma em terreno coberto de espinhos camuflados.",area="Círculo de 6 m de raio.",damage="2d4 de dano perfurante para cada 1,5 m percorrido na área.",rules="A área se torna Terreno Difícil. Uma criatura que não tenha visto a magia ser conjurada precisa superar Percepção contra sua CD para reconhecer o perigo."),
        s("55-respiracao-aquatica","Respirar na Água",3,"Transmutação","1 ação ou ritual","9 m","V, S, M (pequeno caniço ou palha)","24 horas","Druida, Patrulheiro, Mago","Você concede a até dez criaturas voluntárias a capacidade de respirar debaixo d'água.",rules="As criaturas afetadas mantêm também seu modo normal de respiração."),
        s("55-caminhar-aguas","Caminhar Sobre as Águas",3,"Transmutação","1 ação ou ritual","9 m","V, S, M (rolha)","1 hora","Clérigo, Druida, Patrulheiro, Feiticeiro","Você concede a até dez criaturas voluntárias a capacidade de se mover sobre a superfície de líquidos.",rules="A superfície de água, ácido, lama, neve, areia movediça ou lava é tratada como chão sólido; atravessar lava ainda pode causar dano do calor. O alvo pode usar uma ação bônus para passar da superfície para dentro do líquido ou retornar à superfície. Se cair no líquido, atravessa a superfície e fica submerso normalmente."),
        s("55-muralha-vento","Muralha de Vento",3,"Evocação","1 ação","36 m","V, S, M (pequeno leque e pena)","Concentração, até 1 minuto","Druida, Patrulheiro","Uma parede de vento forte ergue-se do chão e pode ser moldada como uma trajetória contínua.",area="Muralha de até 15 m de comprimento, 4,5 m de altura e 30 cm de espessura, em trajeto contínuo pelo solo.",damage="4d8 de dano contundente; metade em sucesso.",save="Força; metade do dano em sucesso.",rules="Quando aparece, cada criatura na área faz o teste de resistência. O vento mantém neblina, fumaça e outros gases afastados. Criaturas voadoras Pequenas ou menores e objetos não atravessam a parede; materiais leves e soltos são arremessados para cima. Flechas, virotes e outros projéteis comuns disparados contra alvos atrás da parede são desviados para cima e erram automaticamente. Pedras arremessadas por gigantes, projéteis de máquinas de cerco e semelhantes não são afetados. Criaturas em forma gasosa não conseguem atravessar."),
        s("55-liberdade-movimento","Liberdade de Movimento",4,"Abjuração","1 ação","Toque","V, S, M (tira de couro)","1 hora","Bardo, Clérigo, Druida, Patrulheiro","Você protege uma criatura voluntária contra restrições de movimento.",rules="O deslocamento não é reduzido por Terreno Difícil; magias e efeitos não reduzem o deslocamento nem deixam o alvo Paralisado ou Contido. Ele pode gastar 1,5 m de deslocamento para escapar de restrições não mágicas."),
        s("55-pele-de-pedra","Pele-Rocha",4,"Abjuração","1 ação","Toque","V, S, M (pó de diamante de 100 PO, consumido)","Concentração, até 1 hora","Druida, Patrulheiro, Feiticeiro, Mago","Você reveste a pele de uma criatura voluntária com resistência pétrea.",rules="O alvo recebe Resistência a dano de concussão, perfurante e cortante de ataques não mágicos."),
        s("55-videncia","Vidência",5,"Adivinhação","10 minutos","Pessoal","V, S, M (foco de pelo menos 1.000 PO)","Concentração, até 10 minutos","Bardo, Clérigo, Druida, Bruxo, Mago","Você cria um sensor invisível em um local ou perto de criatura específica.",save="Sabedoria; o alvo recebe modificadores conforme familiaridade e conexão com você.",rules="Você pode ver e ouvir através do sensor. Se o alvo superar o teste, não é afetado e não pode ser alvo desta magia por 24 horas."),
        s("55-passagem-parede","Criar Passagem",5,"Transmutação","1 ação","9 m","V, S, M (pitada de sementes de gergelim)","1 hora","Mago","Você abre uma passagem em uma superfície de madeira, gesso ou pedra, criando um caminho através de uma parede ou estrutura. A abertura permite atravessar uma barreira que normalmente exigiria ferramentas ou força física, sem precisar demolir toda a construção.",area="Abertura de até 1,5 m de largura, 2,4 m de altura e 6 m de profundidade.",rules="A abertura não compromete a estabilidade da estrutura. Quando a magia termina, criaturas e objetos ainda dentro são ejetados com segurança para espaço desocupado próximo."),
        s("55-vinculo-planar","Vínculo Planar",5,"Abjuração","1 hora","18 m","V, S, M (gema de pelo menos 1.000 PO, consumida)","24 horas","Bardo, Clérigo, Druida, Bruxo, Mago","Você tenta vincular um Celestial, Elemental, Feérico ou Corruptor ao seu serviço.",save="Carisma; falha: a criatura fica vinculada.",rules="A criatura deve permanecer no alcance durante toda a hora de conjuração. Ao fim, faz o teste de resistência; em falha, fica vinculada e deve seguir seus comandos da melhor maneira possível. Uma criatura hostil tenta distorcer as instruções para alcançar seus próprios objetivos. Se tiver sido invocada ou criada por outra magia, a duração dessa magia é estendida para igualar a do Vínculo Planar. Ao concluir suas ordens, se você estiver no mesmo plano, a criatura viaja até você para relatar; se estiver em outro plano, retorna ao local onde foi vinculada e permanece ali até o fim da magia.",up="Espaço de 6º círculo: 10 dias; 7º: 30 dias; 8º: 180 dias; 9º: 366 dias."),
        s("55-restauracao-maior","Restauração Maior",5,"Abjuração","1 ação","Toque","V, S, M (pó de diamante de 100 PO, consumido)","Instantânea","Bardo, Clérigo, Druida","Você infunde uma criatura com energia positiva para desfazer um efeito debilitante.",rules="Reduz um nível de Exaustão ou encerra um efeito que esteja Enfeitiçando ou Petrificando a criatura, uma maldição, redução de valor de habilidade ou redução do máximo de PV."),
        s("55-protecao-morte","Proteção contra a Morte",4,"Abjuração","1 ação","Toque","V, S","8 horas","Clérigo, Paladino","Você envolve uma criatura tocada em uma salvaguarda contra um destino fatal. A magia permanece à espera de um golpe decisivo e pode impedir que o beneficiado seja derrubado por um ataque letal ou por um efeito que o mataria instantaneamente.",rules="Na primeira vez em que o alvo seria reduzido a 0 PV sem ser morto instantaneamente, fica com 1 PV. Se um efeito fosse matá-lo instantaneamente sem dano, esse efeito é negado. A magia termina após ativar qualquer efeito."),
        s("55-muralha-fogo","Muralha de Fogo",4,"Evocação","1 ação","36 m","V, S, M (um pedaço de carvão)","Concentração, até 1 minuto","Druida, Feiticeiro, Mago","Você cria uma muralha opaca de fogo sobre uma superfície sólida dentro do alcance.",area="Parede de até 18 m de comprimento, 6 m de altura e 30 cm de espessura, ou muralha em anel de até 6 m de diâmetro, 6 m de altura e 30 cm de espessura.",damage="5d8 de dano de fogo; metade em sucesso na aparição.",save="Destreza; metade do dano em sucesso.",rules="Quando a muralha aparece, cada criatura na área faz o teste e sofre 5d8 de dano de fogo em falha, ou metade em sucesso. Ao conjurar, escolha um dos lados: criaturas que terminem o turno a até 3 m desse lado ou dentro da muralha sofrem 5d8 de dano. Uma criatura também sofre esse dano ao entrar na muralha pela primeira vez em um turno ou terminar o turno nela. O outro lado não causa dano.",up="+1d8 de dano por nível do espaço acima do 4º."),
        s("55-protecao-energia","Proteção contra Energia",3,"Abjuração","1 ação","Toque","V, S","Concentração, até 1 hora","Clérigo, Druida, Patrulheiro, Feiticeiro, Mago","Uma criatura voluntária recebe proteção contra um tipo de energia.",rules="Escolha ácido, frio, fogo, elétrico ou trovejante. O alvo recebe Resistência ao tipo escolhido."),
        s("55-falar-mortos","Falar com os Mortos",3,"Necromancia","1 ação","3 m","V, S, M (incenso aceso)","10 minutos","Bardo, Clérigo, Mago","Você concede aparência de vida a um cadáver e faz perguntas a ele.",rules="O cadáver responde até cinco perguntas. Só sabe o que sabia em vida e não aprende informações novas. Não pode ser alvo novamente por 10 dias."),
                s("55-circulo-magico","Círculo Mágico",3,"Abjuração","1 minuto","3 m","V, S, M (sal e prata em pó no valor de 100 PO ou mais, consumidos)","1 hora","Clérigo, Paladino, Bruxo, Mago","Você cria um cilindro de energia mágica que protege criaturas contra tipos específicos de seres planares.",area="Cilindro de 3 m de raio e 6 m de altura, centrado em um ponto no chão que você possa ver.",rules="Escolha um ou mais tipos: Celestial, Elemental, Feérico, Corruptor ou Morto-Vivo. A criatura escolhida não pode entrar voluntariamente no cilindro por meios não mágicos; se tentar entrar por teleporte ou viagem planar, deve superar um teste de Carisma. Ataques dela contra alvos dentro do cilindro têm Desvantagem, e esses alvos não podem ser Possuídos nem receber as condições Enfeitiçado ou Amedrontado por ela. Ao conjurar, você pode inverter o efeito: criaturas escolhidas não conseguem sair do cilindro, e os alvos do lado de fora recebem a proteção.",up="A duração aumenta em 1 hora por nível do espaço acima do 3º."),
        s("55-remover-maldicao","Remover Maldição",3,"Abjuração","1 ação","Toque","V, S","Instantânea","Clérigo, Paladino, Bruxo, Mago","Ao tocar uma criatura ou objeto, você encerra maldições que o afetem.",rules="Se o alvo for um objeto mágico amaldiçoado, a maldição permanece, mas a magia rompe a Sintonia com o objeto."),
        s("55-reviver","Revivificar",3,"Necromancia","1 ação","Toque","V, S, M (diamante de 300 PO, consumido)","Instantânea","Clérigo, Druida, Paladino, Patrulheiro","Você toca uma criatura que morreu no último minuto e a traz de volta.",damage="A criatura retorna com 1 PV.",rules="A magia não restaura partes do corpo que estejam faltando.")
    ) else listOf(
        s("5e-santuario","Santuário",1,"Abjuração","1 ação bônus","9 m","V, S, M (pequeno espelho de prata)","1 minuto","Clérigo","Você envolve uma criatura próxima em uma proteção que dificulta que inimigos a escolham como alvo. Quem tentar atacá-la precisa resistir à influência mágica; caso não consiga, deverá mudar de alvo ou perder a oportunidade de atacar.",save="Sabedoria; falha: o atacante escolhe outro alvo ou perde o ataque.",rules="A magia termina se o alvo atacar, conjurar magia que afete um inimigo ou causar dano."),
        s("5e-passo-longo","Passos Longos",1,"Transmutação","1 ação","Toque","V, S, M (pitada de terra)","1 hora","Druida, Patrulheiro, Mago","Você toca uma criatura e amplia magicamente a extensão de seus passos, permitindo que ela percorra mais terreno a cada movimento. O efeito é simples, mas útil em perseguições, travessias e combates nos quais alguns metros extras podem decidir a posição.",rules="O deslocamento do alvo aumenta em 3 m durante a duração."),
        s("5e-bom-fruto","Bom Fruto",1,"Transmutação","1 ação","Toque","V, S, M (ramo de visco)","Instantânea","Druida, Patrulheiro","Você faz surgir até dez frutos encantados, cada um carregado com uma pequena reserva de energia restauradora. Os frutos podem ser distribuídos ao grupo, consumidos quando necessário e também oferecem alimento suficiente para sustentar uma criatura durante um dia.",damage="Cada fruto restaura 1 PV.",rules="Uma criatura pode usar uma ação para comer um fruto, que também fornece nutrição suficiente para um dia."),
        s("5e-sem-rastros","Passos sem Pegadas",2,"Abjuração","1 ação","Pessoal","V, S, M (cinzas de visco e ramo de pinheiro)","Concentração, até 1 hora","Druida, Patrulheiro","Você envolve a si mesmo e seus companheiros em uma camada de silêncio e ocultação natural. O grupo deixa menos sinais da própria passagem e se torna mais difícil de rastrear, facilitando deslocamentos discretos por ambientes selvagens ou áreas vigiadas.",rules="Escolha criaturas a até 9 m. Elas recebem +10 em testes de Destreza (Furtividade), não podem ser rastreadas por meios não mágicos e não deixam pegadas ou vestígios."),
        s("5e-localizar-objeto","Localizar Objeto",2,"Adivinhação","1 ação","Pessoal","V, S, M (galho bifurcado)","Concentração, até 10 minutos","Bardo, Clérigo, Druida, Patrulheiro, Mago","Você sente a direção de um objeto familiar ou específico que consiga descrever.",rules="Se estiver a até 300 m, você sente sua direção. Pode localizar um objeto específico visto de perto ou o objeto mais próximo de um tipo descrito. Chumbo bloqueia a magia."),
        s("5e-protecao-veneno","Proteção contra Veneno",2,"Abjuração","1 ação","Toque","V, S","1 hora","Clérigo, Druida, Patrulheiro","Você toca uma criatura e neutraliza o veneno que já esteja agindo em seu corpo. Depois, uma proteção residual fortalece o organismo do alvo contra novas toxinas e reduz a ameaça de danos causados por venenos durante a duração.",rules="Se o alvo estiver Envenenado, neutralize o veneno. Durante a duração, tem Vantagem em testes para evitar ou encerrar Envenenado e Resistência a dano de veneno."),
        s("5e-silencio","Silêncio",2,"Ilusão","1 ação ou ritual","36 m","V, S","Concentração, até 10 minutos","Bardo, Clérigo, Patrulheiro","Você cria uma esfera na qual nenhum som pode ser criado ou atravessar.",area="Esfera de 6 m de raio.",rules="Criaturas e objetos inteiramente na esfera são imunes a dano trovejante e ficam surdos. Não é possível conjurar magias com componente verbal na área."),
        s("5e-crescimento-espinhos","Crescer Espinhos",2,"Transmutação","1 ação","45 m","V, S, M (sete espinhos afiados)","Concentração, até 10 minutos","Druida, Patrulheiro","O solo se transforma em terreno coberto de espinhos camuflados.",area="Círculo de 6 m de raio.",damage="2d4 de dano perfurante para cada 1,5 m percorrido na área.",rules="A área se torna Terreno Difícil. Uma criatura que não tenha visto a magia ser conjurada precisa superar Percepção contra sua CD para reconhecer o perigo."),
        s("5e-respiracao-aquatica","Respirar na Água",3,"Transmutação","1 ação ou ritual","9 m","V, S, M (pequeno caniço ou palha)","24 horas","Druida, Patrulheiro, Mago","Você concede a até dez criaturas voluntárias a capacidade de respirar debaixo d'água.",rules="As criaturas afetadas mantêm também seu modo normal de respiração."),
        s("5e-caminhar-aguas","Caminhar sobre as Águas",3,"Transmutação","1 ação ou ritual","9 m","V, S, M (rolha)","1 hora","Clérigo, Druida, Patrulheiro, Feiticeiro","Você permite que até dez criaturas voluntárias se movam sobre líquidos.",rules="Água, ácido, lama, neve, areia movediça e lava parecem superfícies sólidas. Uma criatura submersa ao receber a magia é levada à superfície a até 18 m por rodada."),
        s("5e-muralha-vento","Muralha de Vento",3,"Evocação","1 ação","36 m","V, S, M (pequeno leque e pena exótica)","Concentração, até 1 minuto","Druida, Patrulheiro","Você cria uma muralha de vento forte que se ergue em uma região e altera o movimento de criaturas e projéteis. A corrente de ar dificulta a passagem, dispersa gases e vapores e oferece proteção contra ataques que dependam de atravessar a barreira.",area="Muralha de até 15 m de comprimento, 4,5 m de altura e 30 cm de espessura.",rules="Afasta gases e vapores e criaturas Pequenas ou menores voadoras. Flechas, virotes e projéteis comuns são desviados para cima e erram. Projéteis mágicos não são afetados."),
        s("5e-liberdade-movimento","Liberdade de Movimento",4,"Abjuração","1 ação","Toque","V, S, M (tira de couro)","1 hora","Bardo, Clérigo, Druida, Patrulheiro","Você protege uma criatura voluntária contra restrições de movimento.",rules="O deslocamento não é reduzido por Terreno Difícil; magias e efeitos não reduzem o deslocamento nem deixam o alvo Paralisado ou Contido. Ele pode gastar 1,5 m de deslocamento para escapar de restrições não mágicas."),
        s("5e-pele-de-pedra","Pele de Pedra",4,"Abjuração","1 ação","Toque","V, S, M (pó de diamante de 100 PO)","Concentração, até 1 hora","Druida, Patrulheiro, Feiticeiro, Mago","Você reveste a pele de uma criatura voluntária com resistência pétrea.",rules="O alvo recebe Resistência a dano de concussão, perfurante e cortante de ataques não mágicos."),
        s("5e-videncia","Vidência",5,"Adivinhação","10 minutos","Pessoal","V, S, M (foco de pelo menos 1.000 PO)","Concentração, até 10 minutos","Bardo, Clérigo, Druida, Bruxo, Mago","Você cria um sensor invisível em local ou perto de criatura específica.",save="Sabedoria; o alvo recebe modificadores conforme familiaridade e conexão com você.",rules="Você pode ver e ouvir através do sensor. Se o alvo superar o teste, não é afetado e não pode ser alvo desta magia por 24 horas."),
        s("5e-passagem-parede","Criar Passagem",5,"Transmutação","1 ação","9 m","V, S, M (pitada de sementes de gergelim)","1 hora","Mago","Você abre uma passagem em uma superfície de madeira, gesso ou pedra, criando um caminho através de uma parede ou estrutura. A abertura permite atravessar uma barreira que normalmente exigiria ferramentas ou força física, sem precisar demolir toda a construção.",area="Abertura de até 1,5 m de largura, 2,4 m de altura e 6 m de profundidade.",rules="A abertura não compromete a estabilidade da estrutura. Quando a magia termina, criaturas e objetos ainda dentro são ejetados com segurança para espaço desocupado próximo."),
        s("5e-vinculo-planar","Vínculo Planar",5,"Abjuração","1 hora","18 m","V, S, M (joia de 1.000 PO, consumida)","24 horas","Bardo, Clérigo, Druida, Bruxo, Mago","Você tenta vincular um celestial, elemental, feérico ou corruptor a seu serviço.",save="Carisma; falha: a criatura fica vinculada.",rules="A criatura deve permanecer no alcance durante toda a conjuração e obedece às instruções dadas.",up="Duração de 10 dias com espaço de 6º círculo, 30 dias com 7º, 180 dias com 8º e 1 ano e 1 dia com 9º."),
        s("5e-restauracao-maior","Restauração Maior",5,"Abjuração","1 ação","Toque","V, S, M (pó de diamante de 100 PO, consumido)","Instantânea","Bardo, Clérigo, Druida","Você infunde uma criatura com energia positiva para desfazer um efeito debilitante.",rules="Reduz um nível de Exaustão ou encerra efeito que esteja Enfeitiçando ou Petrificando a criatura, uma maldição, redução de valor de habilidade ou redução do máximo de PV."),
        s("5e-protecao-morte","Proteção contra a Morte",4,"Abjuração","1 ação","Toque","V, S","8 horas","Clérigo, Paladino","Você envolve uma criatura tocada em uma salvaguarda contra um destino fatal. A magia permanece à espera de um golpe decisivo e pode impedir que o beneficiado seja derrubado por um ataque letal ou por um efeito que o mataria instantaneamente.",rules="Na primeira vez em que o alvo seria reduzido a 0 PV sem ser morto instantaneamente, fica com 1 PV. Se um efeito fosse matá-lo instantaneamente sem dano, esse efeito é negado. A magia termina após ativar qualquer efeito."),
        s("5e-muralha-fogo","Muralha de Fogo",4,"Evocação","1 ação","36 m","V, S, M (pedaço de fósforo)","Concentração, até 1 minuto","Druida, Feiticeiro, Mago","Uma parede de chamas irrompe sobre uma superfície sólida, criando uma barreira ardente que pode dividir o campo de batalha ou proteger uma passagem. A posição e a orientação da muralha determinam como ela controla o espaço e quais criaturas ficam expostas ao calor.",area="Parede de até 18 m de comprimento, 6 m de altura e 30 cm de espessura, ou anel de 6 m de diâmetro.",damage="5d8 de dano de fogo.",save="Destreza; metade em sucesso.",rules="Criaturas que entrem na parede pela primeira vez no turno ou terminem o turno nela fazem o teste. Um lado escolhido causa dano a criaturas a até 3 m dele quando entram pela primeira vez ou terminam nele."),
        s("5e-protecao-energia","Proteção contra Energia",3,"Abjuração","1 ação","Toque","V, S","Concentração, até 1 hora","Clérigo, Druida, Patrulheiro, Feiticeiro, Mago","Uma criatura voluntária recebe proteção contra um tipo de energia.",rules="Escolha ácido, frio, fogo, elétrico ou trovejante. O alvo recebe Resistência ao tipo escolhido."),
        s("5e-falar-mortos","Falar com os Mortos",3,"Necromancia","1 ação","3 m","V, S, M (incenso aceso)","10 minutos","Bardo, Clérigo, Mago","Você concede aparência de vida a um cadáver e faz perguntas a ele.",rules="O cadáver responde até cinco perguntas. Só sabe o que sabia em vida e não aprende informações novas. Não pode ser alvo novamente por 10 dias."),
        s("5e-circulo-magico","Círculo Mágico",3,"Abjuração","1 minuto","3 m","V, S, M (água benta ou profana, prata e ferro em pó de 100 PO, consumidos)","1 hora","Clérigo, Paladino, Bruxo, Mago","Você cria um cilindro mágico que impede a passagem de certos tipos de criaturas.",area="Cilindro de 3 m de raio e 6 m de altura.",rules="Escolha celestial, elemental, feérico, corruptor ou morto-vivo. A criatura escolhida não entra voluntariamente por meios não mágicos; seus ataques contra alvos dentro têm Desvantagem e não pode Enfeitiçar, Amedrontar ou Possuir alvos no círculo."),
        s("5e-remover-maldicao","Remover Maldição",3,"Abjuração","1 ação","Toque","V, S","Instantânea","Clérigo, Paladino, Bruxo, Mago","Ao tocar uma criatura ou objeto, você encerra maldições que o afetem.",rules="Se o alvo for um objeto mágico amaldiçoado, a maldição permanece, mas a magia rompe a Sintonia com o objeto."),
        s("5e-reviver","Revivificar",3,"Necromancia","1 ação","Toque","V, S, M (diamante de 300 PO, consumido)","Instantânea","Clérigo, Druida, Paladino, Patrulheiro","Você toca uma criatura que morreu no último minuto e a traz de volta.",damage="A criatura retorna com 1 PV.",rules="A magia não restaura partes do corpo que estejam faltando.")
    )
}


private fun nextSpellBatch3(edition: String): List<LibrarySpell> {
    val source = if (edition == "5.5e") "SRD 5.2.1 (2024), resumo mecânico em português" else "SRD 5.1 (2014), resumo mecânico em português"
    fun s(
        id:String,n:String,l:Int,school:String,time:String,range:String,comp:String,dur:String,classes:String,desc:String,
        area:String?=null,damage:String?=null,save:String?=null,attack:String?=null,rules:String?=null,up:String?=null
    )=LibrarySpell(
        id=id,name=n,level=l,school=school,castingTime=time,range=range,components=comp,duration=dur,classes=classes,
        description=desc,source=source,areaOfEffect=area,damageOrHealing=damage,savingThrow=save,attack=attack,mechanics=rules,higherLevels=up
    )
    return if(edition=="5.5e") listOf(
        s("55-protecao-bem-mal","Proteção contra o Bem e o Mal",1,"Abjuração","1 ação","Toque","V, S, M (frasco de água benta no valor de 25 PO ou mais, consumido)","Concentração, até 10 minutos","Clérigo, Druida, Paladino, Bruxo, Mago","Você protege uma criatura voluntária contra tipos específicos de criaturas sobrenaturais.",rules="Aberrações, Celestiais, Elementais, Fadas, Corruptores e Mortos-vivos têm Desvantagem nas jogadas de ataque contra o alvo. O alvo não pode ser Enfeitiçado, Amedrontado ou Possuído por essas criaturas. Se já estiver sob um desses efeitos, tem Vantagem em novos testes de resistência contra ele."),
        s("55-detectar-veneno-doenca","Detectar Veneno e Doença",1,"Adivinhação","1 ação ou ritual","Pessoal","V, S, M (uma folha de teixo)","Concentração, até 10 minutos","Clérigo, Druida, Paladino, Patrulheiro","Você sente a presença de venenos, criaturas venenosas ou peçonhentas e contágios mágicos próximos.",area="Raio de 9 m centrado em você.",rules="Você sente a localização e identifica o tipo de veneno, criatura ou contágio. Barreiras físicas podem bloquear a detecção."),
        s("55-purificar-alimentos","Purificar Alimentos e Bebidas",1,"Transmutação","1 ação ou ritual","3 m","V, S","Instantânea","Clérigo, Druida, Paladino","Você remove veneno e deterioração de alimentos e bebidas não mágicos.",area="Esfera de 1,5 m de raio centrada em um ponto dentro do alcance.",rules="Todos os alimentos e bebidas não mágicos na área ficam livres de veneno e deterioração."),
        s("55-escudo-fe","Escudo da Fé",1,"Abjuração","1 ação bônus","18 m","V, S, M (um pergaminho de oração)","Concentração, até 10 minutos","Clérigo, Paladino","Um campo cintilante envolve uma criatura escolhida dentro do alcance.",rules="O alvo recebe +2 de bônus na Classe de Armadura durante a duração."),
        s("55-arma-magica","Arma Mágica",2,"Transmutação","1 ação bônus","Toque","V, S","1 hora","Paladino, Patrulheiro, Feiticeiro, Mago","Você toca uma arma não mágica e a transforma temporariamente em uma arma mágica.",rules="A arma recebe +1 nas jogadas de ataque e dano. O efeito termina antes se você conjurar esta magia novamente.",up="Espaço de 3º a 5º círculo: bônus +2. Espaço de 6º círculo ou superior: bônus +3."),
        s("55-arma-espiritual","Arma Espiritual",2,"Evocação","1 ação bônus","18 m","V, S","Concentração, até 1 minuto","Clérigo","Você cria uma força espectral flutuante com a forma de uma arma à sua escolha.",damage="1d8 + seu modificador de habilidade de conjuração de dano de força.",attack="Ataque mágico corpo a corpo contra uma criatura a até 1,5 m da arma.",rules="Ao conjurar, a arma aparece em um espaço dentro do alcance e você pode realizar imediatamente um ataque. Nos turnos seguintes, como ação bônus, mova-a até 6 m e repita o ataque contra criatura a até 1,5 m dela.",up="+1d8 de dano por nível do espaço acima do 2º."),
        s("55-restauracao-menor","Restauração Menor",2,"Abjuração","1 ação bônus","Toque","V, S","Instantânea","Bardo, Clérigo, Druida, Paladino, Patrulheiro","Você canaliza energia restauradora através do toque e remove uma condição debilitante do alvo. A magia pode devolver sentidos ou movimentos comprometidos e também neutralizar a influência de venenos, permitindo que um aliado volte a agir.",rules="Encerra uma condição entre Cego, Surdo, Paralisado ou Envenenado."),
        s("55-chama-continua","Chama Contínua",2,"Evocação","1 ação","Toque","V, S, M (pó de rubi no valor de 50 PO ou mais, consumido)","Até ser dissipada","Clérigo, Druida, Mago","Você transforma um objeto tocado em uma fonte permanente de luz mágica, semelhante à chama de uma tocha, mas sem calor, fumaça ou consumo de combustível. A luz continua ativa até ser dissipada e pode ser coberta para ocultar seu brilho.",area="Luz plena em raio de 6 m e penumbra por mais 6 m.",rules="A chama parece uma chama comum, mas não produz calor nem consome combustível. Pode ser coberta ou escondida, mas não apagada."),
        s("55-repouso-gentil","Repouso Tranquilo",2,"Necromancia","1 ação ou ritual","Toque","V, S, M (2 moedas de cobre, consumidas)","10 dias","Clérigo, Paladino, Mago","Você toca um cadáver ou restos mortais e os preserva magicamente.",rules="O alvo fica protegido contra decomposição e não pode se tornar morto-vivo. A magia também prolonga o limite de tempo para trazer o alvo de volta à vida."),
        s("55-prece-cura","Prece de Cura",2,"Abjuração","10 minutos","9 m","V","Instantânea","Clérigo, Paladino","Você pronuncia uma prece restauradora para um grupo que permanece próximo durante a conjuração.",damage="Cada criatura afetada recupera 2d8 PV.",rules="Até cinco criaturas escolhidas que permaneçam dentro do alcance durante toda a conjuração recebem os benefícios de um Descanso Curto e recuperam 2d8 PV. Uma criatura não pode receber esta magia novamente até terminar um Descanso Longo.",up="+1d8 de cura por nível do espaço acima do 2º."),
        s("55-sugestao","Sugestão",2,"Encantamento","1 ação","9 m","V, M (uma gota de mel)","Concentração, até 8 horas","Bardo, Feiticeiro, Bruxo, Mago","Você sugere uma atividade a uma criatura que possa ver, ouvir e compreender você.",save="Sabedoria; falha: o alvo fica Enfeitiçado e segue a sugestão.",rules="A atividade deve ser descrita em até 25 palavras, parecer possível e não envolver algo que obviamente causaria dano ao alvo ou a seus aliados. O alvo Enfeitiçado tenta cumprir a sugestão da melhor forma possível. A magia termina para ele se você ou seus aliados causarem dano a ele, ou quando concluir a atividade."),
        s("55-zona-verdade","Zona da Verdade",2,"Encantamento","1 ação","18 m","V, S","10 minutos","Bardo, Clérigo, Paladino","Você cria uma área encantada na qual criaturas precisam enfrentar a influência da magia ao tentar mentir deliberadamente. A zona não obriga ninguém a falar, mas dificulta afirmações falsas e pode tornar interrogatórios e negociações mais confiáveis.",area="Esfera de 4,5 m de raio centrada em um ponto dentro do alcance.",save="Carisma; falha: a criatura não pode falar uma mentira deliberada enquanto estiver na área.",rules="Uma criatura que entra na área pela primeira vez em um turno ou começa seu turno nela faz o teste. Você sabe se cada criatura teve sucesso ou falhou; a criatura afetada pode se recusar a responder ou ser evasiva."),
    ) else listOf(
        s("5e-protecao-bem-mal","Proteção contra o Bem e o Mal",1,"Abjuração","1 ação","Toque","V, S, M (água benta ou prata e ferro, consumidos conforme o foco)","Concentração, até 10 minutos","Clérigo, Druida, Paladino, Bruxo, Mago","Você protege uma criatura voluntária contra tipos específicos de criaturas sobrenaturais.",rules="Aberrações, Celestiais, Elementais, Fadas, Corruptores e Mortos-vivos têm Desvantagem nas jogadas de ataque contra o alvo. O alvo não pode ser Enfeitiçado, Amedrontado ou Possuído por essas criaturas. Se já estiver sob um desses efeitos, tem Vantagem em novos testes de resistência contra ele."),
        s("5e-detectar-veneno-doenca","Detectar Veneno e Doença",1,"Adivinhação","1 ação ou ritual","Pessoal","V, S, M (uma folha de teixo)","Concentração, até 10 minutos","Clérigo, Druida, Patrulheiro","Você sente a presença de venenos, criaturas venenosas ou peçonhentas e doenças próximas.",area="Raio de 9 m centrado em você.",rules="Você sente a localização e identifica o tipo de veneno, criatura ou doença. Barreiras físicas podem bloquear a detecção."),
        s("5e-purificar-alimentos","Purificar Alimentos e Bebidas",1,"Transmutação","1 ação ou ritual","3 m","V, S","Instantânea","Clérigo, Druida, Paladino","Você libera uma onda de energia purificadora sobre alimentos e bebidas não mágicos dentro da área escolhida. A magia remove contaminações comuns, venenos e doenças presentes nesses mantimentos, tornando-os seguros para consumo.",area="Esfera de 1,5 m de raio centrada em um ponto dentro do alcance.",rules="Todos os alimentos e bebidas não mágicos na área ficam livres de veneno e doença."),
        s("5e-escudo-fe","Escudo da Fé",1,"Abjuração","1 ação bônus","18 m","V, S, M (pequeno pergaminho com texto sagrado)","Concentração, até 10 minutos","Clérigo, Paladino","Um campo cintilante envolve uma criatura escolhida dentro do alcance.",rules="O alvo recebe +2 de bônus na Classe de Armadura durante a duração."),
        s("5e-arma-magica","Arma Mágica",2,"Transmutação","1 ação bônus","Toque","V, S","Concentração, até 1 hora","Paladino, Patrulheiro, Mago","Você toca uma arma não mágica e a transforma temporariamente em arma mágica.",rules="A arma recebe +1 nas jogadas de ataque e dano. O efeito termina se você conjurar esta magia novamente.",up="Espaço de 4º ou 5º círculo: bônus +2. Espaço de 6º círculo ou superior: bônus +3."),
        s("5e-arma-espiritual","Arma Espiritual",2,"Evocação","1 ação bônus","18 m","V, S","1 minuto","Clérigo","Você cria uma arma espectral flutuante que ataca criaturas escolhidas por você. A arma surge em um ponto próximo, move-se conforme seus comandos e golpeia usando energia mágica, permitindo pressionar inimigos sem precisar se aproximar fisicamente.",damage="1d8 + seu modificador de habilidade de conjuração de dano de força.",attack="Ataque mágico corpo a corpo contra uma criatura a até 1,5 m da arma.",rules="Ao conjurar, a arma aparece em um espaço dentro do alcance e você pode realizar imediatamente um ataque. Nos turnos seguintes, como ação bônus, mova-a até 6 m e repita o ataque contra criatura a até 1,5 m dela.",up="+1d8 de dano por cada dois níveis do espaço acima do 2º."),
        s("5e-restauracao-menor","Restauração Menor",2,"Abjuração","1 ação","Toque","V, S","Instantânea","Bardo, Clérigo, Druida, Paladino, Patrulheiro","Você toca uma criatura e encerra uma condição debilitante ou uma doença.",rules="Encerra uma doença ou uma condição entre Cego, Surdo, Paralisado ou Envenenado."),
        s("5e-chama-continua","Chama Contínua",2,"Evocação","1 ação","Toque","V, S, M (pó de rubi no valor de 50 PO, consumido)","Até ser dissipada","Clérigo, Mago","Você transforma um objeto tocado em uma fonte permanente de luz mágica, semelhante à chama de uma tocha, mas sem calor, fumaça ou consumo de combustível. A luz continua ativa até ser dissipada e pode ser coberta para ocultar seu brilho.",area="Luz plena em raio de 6 m e penumbra por mais 6 m.",rules="A chama parece uma chama comum, mas não produz calor nem consome combustível. Pode ser coberta ou escondida, mas não apagada."),
        s("5e-repouso-gentil","Repouso Tranquilo",2,"Necromancia","1 ação ou ritual","Toque","V, S, M (uma pitada de sal e uma moeda de cobre colocadas sobre cada olho do cadáver, consumidas)","10 dias","Clérigo, Mago","Você toca um cadáver ou restos mortais e os preserva magicamente.",rules="O alvo fica protegido contra decomposição e não pode se tornar morto-vivo. A magia também prolonga o limite de tempo para trazer o alvo de volta à vida."),
        s("5e-prece-cura","Prece de Cura",2,"Evocação","10 minutos","9 m","V","Instantânea","Clérigo","Você pronuncia uma prece restauradora para um grupo que permanece próximo durante a conjuração.",damage="Cada criatura afetada recupera 2d8 + seu modificador de habilidade de conjuração PV.",rules="Até seis criaturas escolhidas dentro do alcance recuperam os pontos de vida indicados.",up="+1d8 de cura por nível do espaço acima do 2º."),
        s("5e-sugestao","Sugestão",2,"Encantamento","1 ação","9 m","V, M (língua de cobra e favo de mel ou gota de óleo doce)","Concentração, até 8 horas","Bardo, Feiticeiro, Bruxo, Mago","Você sugere um curso de atividade a uma criatura que possa ver, ouvir e compreender você.",save="Sabedoria; falha: o alvo fica Enfeitiçado e segue a sugestão.",rules="A sugestão deve parecer possível e não pode envolver algo que cause dano evidente ao alvo ou a seus aliados. A magia termina se você ou seus aliados causarem dano ao alvo, ou quando ele concluir a tarefa."),
        s("5e-zona-verdade","Zona da Verdade",2,"Encantamento","1 ação","18 m","V, S","10 minutos","Bardo, Clérigo, Paladino","Você cria uma área encantada na qual criaturas precisam enfrentar a influência da magia ao tentar mentir deliberadamente. A zona não obriga ninguém a falar, mas dificulta afirmações falsas e pode tornar interrogatórios e negociações mais confiáveis.",area="Esfera de 4,5 m de raio centrada em um ponto dentro do alcance.",save="Carisma; falha: a criatura não pode falar uma mentira deliberada enquanto estiver na área.",rules="Uma criatura que entra na área pela primeira vez em um turno ou começa seu turno nela faz o teste. Você sabe se cada criatura teve sucesso ou falhou; ela pode se recusar a responder ou ser evasiva."),
        s("5e-encontrar-montaria","Encontrar Montaria",2,"Conjuração","10 minutos","9 m","V, S","Instantânea","Paladino","Você invoca um espírito que assume a forma de uma montaria extraordinariamente inteligente, forte e leal.",rules="A montaria surge em um espaço desocupado dentro do alcance e assume uma forma apropriada, como cavalo de guerra, pônei, camelo, alce ou mastim. Seu tipo é Celestial, Feérico ou Corruptor, à sua escolha. Enquanto montado, você pode fazer magias que tenham apenas você como alvo também afetarem a montaria.")
    )
}


private fun nextSpellBatch4(edition: String): List<LibrarySpell> {
    val source = if (edition == "5.5e") "SRD 5.2.1 (2024), resumo mecânico em português" else "SRD 5.1 (2014), resumo mecânico em português"
    fun s(
        id:String,n:String,l:Int,school:String,time:String,range:String,comp:String,dur:String,classes:String,desc:String,
        area:String?=null,damage:String?=null,save:String?=null,attack:String?=null,rules:String?=null,up:String?=null
    )=LibrarySpell(
        id=id,name=n,level=l,school=school,castingTime=time,range=range,components=comp,duration=dur,classes=classes,
        description=desc,source=source,areaOfEffect=area,damageOrHealing=damage,savingThrow=save,attack=attack,mechanics=rules,higherLevels=up
    )

    return if (edition == "5.5e") listOf(
        s("55-orientacao","Orientação",0,"Adivinhação","1 ação","Toque","V, S","Concentração, até 1 minuto","Clérigo, Druida",
            "Você toca uma criatura voluntária e escolhe uma perícia. Até a magia terminar, ela soma 1d4 a qualquer teste de atributo que use a perícia escolhida.",
            rules="A criatura recebe o benefício durante toda a duração enquanto você mantiver a concentração."),
        s("55-chama-sagrada","Chama Sagrada",0,"Evocação","1 ação","18 m","V, S","Instantânea","Clérigo",
            "Uma radiância semelhante a uma chama desce sobre uma criatura que você possa ver.",
            damage="1d8 de dano radiante; aumenta para 2d8 no nível 5, 3d8 no 11 e 4d8 no 17.",
            save="Destreza; falha: dano total.",
            rules="O alvo não recebe benefício de meia cobertura ou cobertura de três quartos contra este teste."),
        s("55-rajada-mistica","Raio Místico",0,"Evocação","1 ação","36 m","V, S","Instantânea","Bruxo",
            "Você lança um feixe de energia crepitante contra uma criatura ou objeto dentro do alcance.",
            damage="1d10 de dano de força por feixe.",
            attack="Ataque mágico à distância.",
            rules="Você cria dois feixes no nível 5, três no 11 e quatro no 17. Faça uma jogada de ataque separada para cada feixe e escolha o mesmo alvo ou alvos diferentes."),
        s("55-ataque-certeiro","Golpe Certeiro",0,"Adivinhação","1 ação","Pessoal","S, M (uma arma com a qual você tenha proficiência e que valha ao menos 1 PC)","Instantânea","Bardo, Feiticeiro, Bruxo, Mago",
            "Guiado por um lampejo de intuição mágica, você realiza um ataque com a arma usada na conjuração.",
            damage="Dano normal da arma ou dano radiante, à sua escolha; +1d6 radiante no nível 5, +2d6 no 11 e +3d6 no 17.",
            attack="Ataque com arma usando seu atributo de conjuração nas jogadas de ataque e dano.",
            rules="O ataque usa seu atributo de conjuração em vez de Força ou Destreza."),
        s("55-produzir-chamas","Criar Chamas",0,"Conjuração","1 ação bônus","Pessoal","V, S","10 minutos","Druida",
            "Uma chama bruxuleante aparece em sua mão, sem produzir calor nem incendiar objetos.",
            damage="1d8 de dano de fogo; aumenta para 2d8 no nível 5, 3d8 no 11 e 4d8 no 17.",
            attack="Ataque mágico à distância como ação Mágica, contra criatura ou objeto a até 18 m.",
            rules="A chama ilumina intensamente 6 m e fornece penumbra por mais 6 m. Você pode arremessá-la sem encerrar a magia."),
        s("55-amizade-animal","Amizade Animal",1,"Encantamento","1 ação","9 m","V, S, M (um bocado de comida)","24 horas","Bardo, Druida, Patrulheiro",
            "Você tenta encantar uma Besta que possa ver dentro do alcance.",
            save="Sabedoria; falha: a Besta recebe a condição Enfeitiçado.",
            rules="A magia termina se você ou um aliado causar dano ao alvo.",
            up="Você pode escolher uma Besta adicional por nível do espaço acima do 1º."),
        s("55-luz","Luz",0,"Evocação","1 ação","Toque","V, M (um vaga-lume ou musgo fosforescente)","1 hora","Bardo, Clérigo, Feiticeiro, Mago",
            "Você toca um objeto Grande ou menor que não esteja sendo vestido ou carregado por outra criatura, fazendo-o irradiar luz.",
            area="Luz plena em raio de 6 m e penumbra por mais 6 m.",
            rules="A luz pode ter a cor que você escolher. Cobrir o objeto com algo opaco bloqueia a luz. Conjurar esta magia novamente encerra a anterior."),
        s("55-salto","Salto",1,"Transmutação","1 ação bônus","Toque","V, S, M (uma perna traseira de gafanhoto)","1 minuto","Druida, Patrulheiro, Feiticeiro, Mago",
            "Você toca uma criatura voluntária e amplia sua capacidade de salto.",
            rules="Uma vez em cada um dos turnos da criatura, ela pode saltar até 9 m gastando 3 m de deslocamento.",
            up="Você pode escolher uma criatura adicional por nível do espaço acima do 1º."),
        s("55-auxilio","Auxílio",2,"Abjuração","1 ação","9 m","V, S, M (uma tira de tecido branco)","8 horas","Bardo, Clérigo, Druida, Paladino, Patrulheiro",
            "Você reforça a vitalidade de até três criaturas dentro do alcance.",
            damage="Cada alvo aumenta seus PV atuais e seu máximo de PV em 5.",
            rules="O aumento permanece durante 8 horas.",
            up="O aumento de PV de cada alvo cresce em 5 por nível do espaço acima do 2º."),
        s("55-ver-invisibilidade","Ver o Invisível",2,"Adivinhação","1 ação","Pessoal","V, S, M (uma pitada de talco)","1 hora","Bardo, Feiticeiro, Mago",
            "Você passa a enxergar criaturas e objetos com a condição Invisível como se estivessem visíveis.",
            rules="Você também enxerga o Plano Etéreo; criaturas e objetos nele aparecem fantasmagóricos."),
        s("55-invisibilidade","Invisibilidade",2,"Ilusão","1 ação","Toque","V, S, M (um cílio em goma arábica)","Concentração, até 1 hora","Bardo, Feiticeiro, Bruxo, Mago",
            "Você toca uma criatura e a envolve em um véu mágico que a torna invisível, junto com o que veste e carrega. O alvo pode se deslocar sem ser visto, mas determinadas ações ofensivas ou a conjuração de outra magia podem encerrar o efeito antes do tempo.",
            rules="A magia termina imediatamente após o alvo realizar uma jogada de ataque, causar dano ou conjurar uma magia.",
            up="Você pode escolher uma criatura adicional por nível do espaço acima do 2º."),
        s("55-aceleracao","Celeridade",3,"Transmutação","1 ação","9 m","V, S, M (uma raspa de raiz de alcaçuz)","Concentração, até 1 minuto","Feiticeiro, Mago",
            "Você concede velocidade sobrenatural a uma criatura voluntária que possa ver.",
            rules="O deslocamento do alvo dobra, ele recebe +2 na CA, tem Vantagem em testes de resistência de Destreza e ganha uma ação adicional em cada turno. Essa ação só pode ser usada para Atacar (um ataque), Disparada, Desengajar, Esconder-se ou Utilizar. Quando a magia termina, o alvo fica Incapacitado até o fim do próximo turno."),
        s("55-lentidao","Lentidão",3,"Transmutação","1 ação","36 m","V, S, M (uma gota de melaço)","Concentração, até 1 minuto","Bardo, Feiticeiro, Mago",
            "Você altera o fluxo do tempo em torno de até seis criaturas escolhidas dentro de um Cubo de 12 m.",
            area="Cubo de 12 m.",
            save="Sabedoria; falha: o alvo sofre os efeitos da magia.",
            rules="O deslocamento do alvo é reduzido à metade, ele sofre -2 na CA e nos testes de resistência de Destreza e não pode usar Reações. No turno, pode realizar uma ação ou uma ação bônus, não ambas, e só pode fazer um ataque. Magias com componente Somático têm 25% de chance de falhar."),
        s("55-vinculo-protetor","Vínculo Protetor",2,"Abjuração","1 ação","Toque","V, S, M (dois anéis de platina de pelo menos 50 PO cada, usados por você e pelo alvo)","1 hora","Clérigo, Paladino",
            "Você cria um vínculo místico com uma criatura voluntária que toca.",
            rules="Enquanto o alvo estiver a até 18 m de você, recebe +1 na CA e nos testes de resistência e Resistência a todo dano. Sempre que sofrer dano, você sofre a mesma quantidade. A magia termina se você chegar a 0 PV ou se ficarem separados por mais de 18 m; conjurá-la novamente em qualquer um dos dois também a encerra.")
    ) else listOf(
        s("5e-orientacao","Orientação",0,"Adivinhação","1 ação","Toque","V, S","Concentração, até 1 minuto","Clérigo, Druida",
            "Você toca uma criatura voluntária. Antes do fim da magia, ela pode rolar 1d4 e somar o resultado a um teste de atributo.",
            rules="A criatura pode rolar o d4 antes ou depois de realizar o teste. Depois de usar o benefício, a magia termina."),
        s("5e-chama-sagrada","Chama Sagrada",0,"Evocação","1 ação","18 m","V, S","Instantânea","Clérigo",
            "Uma radiância semelhante a uma chama desce sobre uma criatura que você possa ver.",
            damage="1d8 de dano radiante; aumenta para 2d8 no nível 5, 3d8 no 11 e 4d8 no 17.",
            save="Destreza; falha: dano total.",
            rules="O alvo não recebe benefício de cobertura contra este teste."),
        s("5e-rajada-mistica","Rajada Mística",0,"Evocação","1 ação","36 m","V, S","Instantânea","Bruxo",
            "Um feixe de energia crepitante atinge uma criatura dentro do alcance.",
            damage="1d10 de dano de força.",
            attack="Ataque mágico à distância.",
            rules="Você cria feixes adicionais no nível 5, 11 e 17: dois, três e quatro feixes, respectivamente."),
        s("5e-clava-magica","Bordão Místico",0,"Transmutação","1 ação bônus","Toque","V, S, M (visco, folha de trevo e uma clava ou bordão)","1 minuto","Druida",
            "A madeira de uma clava ou bordão que você segura é imbuída pelo poder da natureza.",
            damage="O dado de dano da arma passa a ser d8.",
            rules="Você pode usar seu atributo de conjuração em vez de Força nas jogadas de ataque e dano com a arma. Ela se torna mágica se ainda não for. A magia termina se você soltar a arma ou conjurá-la novamente."),
        s("5e-resistencia","Resistência",0,"Abjuração","1 ação","Toque","V, S, M (uma pequena capa)","Concentração, até 1 minuto","Clérigo, Druida",
            "Você toca uma criatura voluntária e lhe concede proteção momentânea contra um perigo.",
            rules="Uma vez antes do fim da magia, o alvo pode rolar 1d4 e somar o resultado a um teste de resistência. Pode rolar antes ou depois de realizar o teste; em seguida, a magia termina."),
        s("5e-produzir-chamas","Criar Chamas",0,"Conjuração","1 ação","Pessoal","V, S","10 minutos","Druida",
            "Uma chama bruxuleante aparece em sua mão sem ferir você ou seu equipamento.",
            damage="1d8 de dano de fogo; aumenta para 2d8 no nível 5, 3d8 no 11 e 4d8 no 17.",
            attack="Ataque mágico à distância contra criatura a até 9 m.",
            rules="A chama ilumina intensamente 3 m e fornece penumbra por mais 3 m. Você pode arremessá-la como uma ação; ao fazê-lo, a magia termina."),
        s("5e-falar-com-animais","Falar com Animais",1,"Adivinhação","1 ação ou ritual","Pessoal","V, S","Concentração, até 10 minutos","Bardo, Druida, Patrulheiro",
            "Você ganha a capacidade de compreender e se comunicar verbalmente com Bestas durante a duração.",
            rules="O conhecimento e a inteligência das Bestas limitam o que elas podem comunicar, mas podem fornecer informações sobre locais próximos e acontecimentos recentes. Você tem Vantagem em testes de Carisma para influenciá-las."),
        s("5e-servo-invisivel","Servo Invisível",1,"Conjuração","1 ação ou ritual","18 m","V, S, M (um pedaço de barbante e um pouco de madeira)","1 hora","Bardo, Bruxo, Mago",
            "Você cria uma força invisível, sem forma e sem mente, que executa tarefas simples sob suas ordens.",
            rules="O servo tem CA 10, Força 2 e 1 PV; não pode atacar. Ele pode realizar tarefas simples, carregar objetos e se mover até 4,5 m por rodada. Se ficar a mais de 18 m de você, a magia termina."),
        s("5e-localizar-animais-plantas","Localizar Animais ou Plantas",2,"Adivinhação","1 ação ou ritual","Pessoal","V, S, M (um pouco de pelo de cão de caça)","Instantânea","Bardo, Druida, Patrulheiro",
            "Você descreve ou nomeia uma espécie específica de Besta, criatura Planta ou planta não mágica.",
            rules="Você sente a direção e a distância até a criatura ou planta mais próxima daquele tipo em um raio de 8 km, se houver alguma."),
        s("5e-ver-invisibilidade","Ver o Invisível",2,"Adivinhação","1 ação","Pessoal","V, S, M (uma pitada de talco)","1 hora","Bardo, Feiticeiro, Mago",
            "Você enxerga criaturas e objetos invisíveis como se fossem visíveis.",
            rules="Você também enxerga o Plano Etéreo; criaturas e objetos nele aparecem fantasmagóricos."),
        s("5e-vinculo-protetor","Vínculo Protetor",2,"Abjuração","1 ação","Toque","V, S, M (dois anéis de platina de pelo menos 50 PO cada, usados por você e pelo alvo)","1 hora","Clérigo",
            "Você protege uma criatura voluntária que toca e cria uma conexão mística entre vocês.",
            rules="Enquanto o alvo estiver a até 18 m de você, recebe +1 na CA e nos testes de resistência e Resistência a todo dano. Sempre que sofrer dano, você sofre a mesma quantidade. A magia termina se você chegar a 0 PV, se ficarem separados por mais de 18 m ou se for conjurada novamente em qualquer um dos dois; você também pode encerrá-la com uma ação."),
        s("5e-emaranhar","Emaranhar",1,"Conjuração","1 ação","27 m","V, S","Concentração, até 1 minuto","Druida, Patrulheiro",
            "Plantas agarradoras brotam do chão em um quadrado e tentam prender as criaturas na área.",
            area="Quadrado de 6 m; o solo torna-se Terreno Difícil.",
            save="Força; falha: condição Contido.",
            rules="Uma criatura Contida pode usar sua ação para fazer um teste de Força contra sua CD de magia. Em sucesso, liberta-se."),
        s("5e-encontrar-familiar","Encontrar Familiar",1,"Conjuração","1 hora (ritual)","3 m","V, S, M (carvão, incenso e ervas no valor de 10 PO, consumidos)","Instantânea","Mago",
            "Você invoca um espírito que assume a forma de um animal escolhido e passa a servi-lo como familiar.",
            rules="O familiar age independentemente e obedece aos seus comandos. A até 30 m, vocês podem se comunicar telepaticamente. Com uma ação, você pode ver e ouvir pelos sentidos dele até o início do próximo turno. O familiar pode entregar magias de toque.")
    )
}



private fun nextSpellBatch5(edition: String): List<LibrarySpell> {
    val source = if (edition == "5.5e") "SRD 5.2.1 (2024), resumo mecânico em português" else "SRD 5.1 (2014), resumo mecânico em português"
    fun s(id:String,n:String,l:Int,school:String,time:String,range:String,comp:String,dur:String,classes:String,desc:String,
          area:String?=null,damage:String?=null,save:String?=null,attack:String?=null,rules:String?=null,up:String?=null)=LibrarySpell(
        id=id,name=n,level=l,school=school,castingTime=time,range=range,components=comp,duration=dur,classes=classes,
        description=desc,source=source,areaOfEffect=area,damageOrHealing=damage,savingThrow=save,attack=attack,mechanics=rules,higherLevels=up
    )
    return if (edition == "5.5e") listOf(
        s("55-bordao-magico","Bordão Místico",0,"Transmutação","1 ação bônus","Pessoal","V, S, M (visco)","1 minuto","Druida","Você imbui uma clava ou bordão que segura com o poder da natureza.",damage="Dado de dano da arma passa a ser d8; pode causar dano de Força ou do tipo normal da arma.",attack="Ataque corpo a corpo com arma usando seu atributo de conjuração.",rules="Você pode usar seu atributo de conjuração no lugar de Força nas jogadas de ataque e dano. A arma se torna mágica se ainda não for. A magia termina se você conjurá-la novamente ou soltar a arma.",up="O dado de dano muda para d10 no nível 5, d12 no 11 e 2d6 no 17."),
        s("55-raio-guiador","Raio Guia",1,"Evocação","1 ação","36 m","V, S","1 rodada","Clérigo","Você lança um raio de luz contra uma criatura dentro do alcance.",damage="4d6 de dano radiante.",attack="Ataque mágico à distância.",rules="O próximo ataque feito contra o alvo antes do fim do seu próximo turno tem Vantagem.",up="O dano aumenta em 1d6 por nível do espaço acima do 1º."),
        s("55-casca-arvore","Pele de Árvore",2,"Transmutação","1 ação bônus","Toque","V, S, M (um punhado de casca de árvore)","1 hora","Druida, Patrulheiro","Você toca uma criatura voluntária e sua pele assume a aparência e a resistência da casca de uma árvore.",rules="A CA do alvo passa a ser 17 caso seja menor que 17. A magia não exige Concentração."),
        s("55-raio-enfraquecimento","Raio do Enfraquecimento",2,"Necromancia","1 ação","18 m","V, S","Concentração, até 1 minuto","Bruxo, Mago","Um feixe de energia debilitante dispara de você em direção a uma criatura.",save="Constituição; em sucesso, o alvo tem Desvantagem na próxima jogada de ataque que fizer até o início do próximo turno. Em falha, sofre os efeitos completos.",rules="Em falha, o alvo tem Desvantagem em Testes de D20 baseados em Força e subtrai 1d8 de todas as jogadas de dano. Repete o teste no fim de cada turno, encerrando a magia em sucesso."),
        s("55-truque-corda","Corda Extradimensional",2,"Transmutação","1 ação","Toque","V, S, M (um segmento de corda)","1 hora","Mago","Você faz uma ponta de uma corda subir até ficar perpendicular ao chão; um portal invisível abre-se na extremidade.",rules="O portal conduz a um espaço extradimensional que comporta até oito criaturas Médias. A corda pode ser puxada para dentro ou deixada cair. Quem estiver no espaço pode observar o exterior por uma abertura invisível."),
        s("55-falar-plantas","Falar com Plantas",3,"Transmutação","1 ação","Pessoal","V, S","10 minutos","Bardo, Druida, Patrulheiro","Você concede consciência limitada e movimento às plantas em uma emanação ao seu redor.",area="Emanação de 9 m centrada em você.",rules="As plantas podem comunicar eventos recentes e obedecer comandos simples. Você pode transformar terreno difícil causado por plantas em terreno normal ou o inverso. Criaturas Planta na área podem se comunicar com você."),
        s("55-imagem-maior","Imagem Maior",3,"Ilusão","1 ação","36 m","V, S, M (um pouco de lã)","Concentração, até 10 minutos","Bardo, Feiticeiro, Mago","Você cria a imagem de um objeto, criatura ou outro fenômeno visível que não seja maior que um cubo de 6 m.",area="Cubo de 6 m.",rules="A ilusão inclui sons, cheiros e temperatura apropriados. Você pode usar uma ação Mágica para mover a imagem dentro do alcance. A interação física revela a ilusão; uma criatura pode usar a ação Estudar e fazer Investigação contra sua CD para identificá-la."),
        s("55-invisibilidade-maior","Invisibilidade Maior",4,"Ilusão","1 ação","Toque","V, S","Concentração, até 1 minuto","Bardo, Feiticeiro, Mago","Você torna uma criatura tocada invisível por meio de uma ilusão que acompanha seus movimentos. A proteção é especialmente útil para infiltração e combate, pois não se desfaz quando o alvo ataca, causa dano ou conjura magias.",rules="A invisibilidade não termina quando o alvo ataca, causa dano ou conjura magia."),
        s("55-terreno-alucinogeno","Terreno Alucinógeno",4,"Ilusão","10 minutos","90 m","V, S, M (uma pedra, um galho e um pouco de planta verde)","24 horas","Bardo, Druida, Bruxo, Mago","Você faz um terreno natural parecer, soar e cheirar como outro tipo de terreno natural.",area="Cubo de 45 m.",rules="Estruturas, equipamentos e criaturas não mudam de aparência. Uma criatura que examine a ilusão pode usar uma ação para fazer Investigação contra sua CD de magia; em sucesso, percebe a ilusão."),
        s("55-esfera-resiliente","Esfera Resiliente",4,"Abjuração","1 ação","9 m","V, S, M (uma esfera de cristal)","Concentração, até 1 minuto","Mago","Uma esfera de força cintilante envolve uma criatura ou objeto de tamanho Grande ou menor.",area="Esfera de 1,5 m de raio.",save="Destreza; falha: o alvo fica preso dentro da esfera.",rules="Nada físico pode atravessar a barreira, e nenhum dano pode atravessá-la. A esfera é imune a todo dano; a criatura dentro pode respirar normalmente, mas não pode sair por meios físicos."),
        s("55-tempestade-gelo","Tempestade Glacial",4,"Evocação","1 ação","90 m","V, S, M (uma pitada de poeira e algumas gotas de água)","Instantânea","Druida, Feiticeiro, Mago","Você convoca uma tempestade de granizo que desaba sobre uma região, combinando impacto físico e frio intenso. As pedras de gelo atingem criaturas e superfícies na área, enquanto a precipitação transforma o terreno e dificulta a movimentação.",area="Cilindro de 6 m de raio e 12 m de altura.",damage="2d8 de dano de concussão e 4d6 de dano de frio.",save="Destreza; metade do dano em sucesso.",rules="O chão da área fica coberto por gelo e granizo, tornando-se Terreno Difícil até o fim do seu próximo turno."),
        s("55-sonho","Sonho",5,"Ilusão","1 minuto","Especial","V, S, M (um punhado de areia)","8 horas","Bardo, Bruxo, Mago","Você escolhe uma criatura que conhece no mesmo plano e envia um mensageiro para entrar em seus sonhos.",rules="Você ou uma criatura voluntária tocada entra em transe e conversa com o alvo adormecido por meio de seus sonhos. O mensageiro pode moldar o cenário. Uma versão aterrorizante pode transmitir uma mensagem de até dez palavras; o alvo faz um teste de Sabedoria e, em falha, não recebe benefício do descanso e sofre 3d6 de dano psíquico ao despertar."),
        s("55-circulo-teletransporte","Círculo de Teleporte",5,"Conjuração","1 minuto","3 m","V, M (tintas raras no valor de 50 PO, consumidas)","1 rodada","Bardo, Feiticeiro, Bruxo, Mago","Você desenha no chão um círculo de sigilos que conecta sua localização a um círculo de teletransporte permanente de sua escolha cuja sequência conhece.",area="Círculo de 1,5 m de raio.",rules="Um portal permanece aberto até o fim do seu próximo turno. Qualquer criatura que entre nele surge a até 1,5 m do círculo de destino. Você aprende duas sequências de círculos permanentes e pode criar um novo círculo permanente conjurando esta magia no mesmo local diariamente por 365 dias."),
        s("55-golpe-brilhante","Golpe Brilhante",2,"Transmutação","1 ação bônus, imediatamente após acertar um alvo com arma corpo a corpo ou Ataque Desarmado","Pessoal","V","1 minuto","Paladino","O golpe é envolvido por luz radiante que revela a posição do alvo.",damage="2d6 de dano radiante adicional; +1d6 por nível do espaço acima do 2º.",rules="O alvo emite Luz Plena em raio de 1,5 m, ataques contra ele têm Vantagem e ele não pode se beneficiar da condição Invisível durante a duração."),
        s("55-alterar-se","Alterar-se",2,"Transmutação","1 ação","Pessoal","V, S","Concentração, até 1 hora","Feiticeiro, Mago","Você altera sua forma física e escolhe uma das adaptações disponíveis.",rules="Adaptação Aquática: você respira debaixo d’água e recebe deslocamento de natação igual ao seu deslocamento. Mudar Aparência: altera características visuais e voz, sem mudar estatísticas ou tamanho. Armas Naturais: suas garras, presas, chifres ou cascos causam 1d6 do tipo apropriado e usam seu atributo de conjuração para ataque e dano. Como ação Mágica, você pode trocar a opção escolhida."),
        s("55-dissipar-magia","Dissipar Magia",3,"Abjuração","1 ação","36 m","V, S","Instantânea","Bardo, Clérigo, Druida, Paladino, Feiticeiro, Bruxo, Mago","Escolha uma criatura, objeto ou efeito mágico dentro do alcance. Magias de 3º círculo ou inferior terminam.",rules="Para cada magia de 4º círculo ou superior no alvo, faça um teste usando seu atributo de conjuração contra CD 10 + o círculo da magia. Em sucesso, a magia termina.")
    ) else listOf(
        s("5e-bordao-magico","Bordão Místico",0,"Transmutação","1 ação bônus","Toque","V, S, M (visco, folha de trevo e uma clava ou bordão)","1 minuto","Druida","A madeira de uma clava ou bordão que você segura é imbuída pelo poder da natureza.",damage="O dado de dano da arma passa a ser d8.",rules="Você pode usar Sabedoria em vez de Força nas jogadas de ataque e dano com a arma. Ela se torna mágica se ainda não for. A magia termina se você soltar a arma ou conjurá-la novamente."),
        s("5e-raio-guiador","Raio Guiador",1,"Evocação","1 ação","36 m","V, S","1 rodada","Clérigo","Um clarão de luz dispara contra uma criatura à sua escolha dentro do alcance.",damage="4d6 de dano radiante; +1d6 por nível do espaço acima do 1º.",attack="Ataque mágico à distância.",rules="O próximo ataque feito contra o alvo antes do fim do seu próximo turno tem Vantagem."),
        s("5e-casca-arvore","Pele de Árvore",2,"Transmutação","1 ação","Toque","V, S, M (um punhado de casca de árvore)","Concentração, até 1 hora","Druida, Patrulheiro","Você toca uma criatura voluntária e sua pele assume a aparência e a resistência da casca de uma árvore.",rules="A CA do alvo não pode ser inferior a 16, independentemente do tipo de armadura que esteja usando."),
        s("5e-raio-enfraquecimento","Raio do Enfraquecimento",2,"Necromancia","1 ação","18 m","V, S","Concentração, até 1 minuto","Bruxo, Mago","Um raio negro de energia debilitante parte de você em direção a uma criatura.",attack="Ataque mágico à distância.",rules="Em um acerto, o alvo causa apenas metade do dano com ataques de arma que usem Força. No fim de cada turno, ele pode fazer um teste de Constituição para encerrar a magia."),
        s("5e-truque-corda","Truque de Corda",2,"Transmutação","1 ação","Toque","V, S, M (extrato de milho em pó e uma tira de pergaminho trançada)","1 hora","Mago","Você faz uma corda subir até ficar perpendicular ao chão e cria um espaço extradimensional em sua extremidade.",rules="Até oito criaturas podem subir pela corda e entrar no espaço. A corda pode ser puxada para dentro; ataques e magias não atravessam a entrada."),
        s("5e-falar-plantas","Falar com Plantas",3,"Transmutação","1 ação","Pessoal","V, S","10 minutos","Bardo, Druida, Patrulheiro","Você concede às plantas em uma área limitada a capacidade de comunicação e movimento restrito.",area="Raio de 9 m centrado em você.",rules="As plantas podem comunicar acontecimentos recentes e obedecer comandos simples. Você pode transformar terreno difícil causado por plantas em terreno normal ou o inverso. Criaturas Planta na área podem se comunicar com você."),
        s("5e-imagem-maior","Imagem Maior",3,"Ilusão","1 ação","36 m","V, S, M (um pouco de lã)","Concentração, até 10 minutos","Bardo, Feiticeiro, Bruxo, Mago","Você cria a imagem de um objeto, criatura ou fenômeno visível em um cubo de até 6 m.",area="Cubo de 6 m.",rules="A ilusão inclui sons, cheiros e temperatura apropriados. Você pode usar uma ação para mover a imagem dentro do alcance. A interação física revela a ilusão; uma criatura pode usar uma ação para examiná-la e fazer Investigação contra sua CD de magia."),
        s("5e-porta-dimensional","Porta Dimensional",4,"Conjuração","1 ação","150 m","V","Instantânea","Bardo, Feiticeiro, Bruxo, Mago","Você se teletransporta da sua posição atual para outro local dentro do alcance.",rules="Pode levar uma criatura voluntária de tamanho igual ou menor que esteja a até 1,5 m de você. Se o destino estiver ocupado, ambos sofrem 4d6 de dano de força e o teletransporte falha."),
        s("5e-invisibilidade-maior","Invisibilidade Maior",4,"Ilusão","1 ação","Toque","V, S","Concentração, até 1 minuto","Bardo, Feiticeiro, Mago","Você envolve uma criatura tocada em um véu de invisibilidade avançada. Diferentemente de uma invisibilidade comum, essa proteção não se desfaz quando o beneficiado ataca, causa dano ou conjura outras magias, permitindo que continue agindo sem revelar sua posição visual.",rules="A invisibilidade permanece mesmo quando o alvo ataca ou conjura magias."),
        s("5e-terreno-alucinogeno","Terreno Alucinógeno",4,"Ilusão","10 minutos","90 m","V, S, M (uma pedra, um galho e um pouco de planta verde)","24 horas","Bardo, Bruxo, Mago","Você faz um terreno natural parecer, soar e cheirar como outro tipo de terreno natural.",area="Cubo de 45 m.",rules="Estruturas, equipamentos e criaturas não mudam de aparência. Uma criatura que examine a ilusão pode usar uma ação para fazer Investigação contra sua CD de magia; em sucesso, percebe a ilusão."),
        s("5e-esfera-resiliente","Esfera Resiliente de Otiluke",4,"Evocação","1 ação","9 m","V, S, M (uma esfera de cristal e uma hemisfera de goma-arábica)","Concentração, até 1 minuto","Mago","Uma esfera de força cintilante envolve uma criatura ou objeto de tamanho Grande ou menor.",area="Esfera de 1,5 m de raio.",save="Destreza; falha: o alvo fica preso dentro da esfera.",rules="Nada físico pode atravessar a barreira, e nenhum dano pode atravessá-la. A esfera é imune a todo dano; a criatura dentro pode respirar normalmente, mas não pode sair por meios físicos."),
        s("5e-tempestade-gelo","Tempestade de Gelo",4,"Evocação","1 ação","90 m","V, S, M (uma pitada de poeira e algumas gotas de água)","Instantânea","Druida, Feiticeiro, Mago","Você convoca uma tempestade de granizo que desaba sobre uma região, combinando impacto físico e frio intenso. As pedras de gelo atingem criaturas e superfícies na área, enquanto a precipitação transforma o terreno e dificulta a movimentação.",area="Cilindro de 6 m de raio e 12 m de altura.",damage="2d8 de dano de concussão e 4d6 de dano de frio.",save="Destreza; metade do dano em sucesso.",rules="O chão da área fica coberto por gelo e granizo, tornando-se Terreno Difícil até o fim do seu próximo turno."),
        s("5e-sonho","Sonho",5,"Ilusão","1 minuto","Especial","V, S, M (um punhado de areia, tinta e uma pena)","8 horas","Bardo, Bruxo, Mago","Você alcança a mente de uma criatura adormecida e passa a moldar a experiência que ela vive em seus sonhos. Pode transmitir uma mensagem, criar imagens tranquilizadoras ou aterrorizantes e influenciar a forma como o alvo recordará aquela noite ao despertar.",rules="Você ou uma criatura voluntária tocada entra em transe e aparece nos sonhos do alvo adormecido para conversar. Uma versão aterrorizante pode transmitir uma mensagem de até dez palavras; o alvo faz um teste de Sabedoria e, em falha, não recebe benefício do descanso e sofre 3d6 de dano psíquico ao despertar."),
        s("5e-circulo-teletransporte","Círculo de Teletransporte",5,"Conjuração","1 minuto","3 m","V, M (giz e tintas raras com pedras preciosas no valor de 50 PO, consumidos)","1 rodada","Bardo, Feiticeiro, Bruxo, Mago","Você desenha no chão um círculo de sigilos que conecta sua posição a um círculo de teletransporte permanente cuja sequência conhece.",area="Círculo de 3 m de diâmetro.",rules="Um portal permanece aberto até o fim do seu próximo turno. Qualquer criatura que entre nele surge a até 1,5 m do círculo de destino. Você aprende duas sequências de círculos permanentes e pode criar um novo círculo permanente conjurando esta magia no mesmo local diariamente por um ano."),
        s("5e-lentidao","Lentidão",3,"Transmutação","1 ação","36 m","V, S, M (uma gota de melaço)","Concentração, até 1 minuto","Bardo, Feiticeiro, Mago","Você altera o fluxo do tempo em torno de até seis criaturas em um cubo de 12 m.",area="Cubo de 12 m.",save="Sabedoria; falha: efeitos da magia.",rules="O deslocamento do alvo é reduzido à metade, sofre -2 na CA e em testes de resistência de Destreza e não pode usar Reações. No turno, pode realizar uma ação ou uma ação bônus, não ambas, e só pode fazer um ataque. Magias com componente Somático têm 25% de chance de falhar.")
    )
}


private fun nextSpellBatch6(edition: String): List<LibrarySpell> {
    val source = if (edition == "5.5e") "SRD 5.2.1 (2024), resumo mecânico em português" else "SRD 5.1 (2014), resumo mecânico em português"
    fun s(id:String,n:String,l:Int,school:String,time:String,range:String,comp:String,dur:String,classes:String,desc:String,
          area:String?=null,damage:String?=null,save:String?=null,attack:String?=null,rules:String?=null,up:String?=null)=LibrarySpell(
        id=id,name=n,level=l,school=school,castingTime=time,range=range,components=comp,duration=dur,classes=classes,
        description=desc,source=source,areaOfEffect=area,damageOrHealing=damage,savingThrow=save,attack=attack,mechanics=rules,higherLevels=up
    )
    return if (edition == "5.5e") listOf(
        s("55-formas-animais","Formas Animais",8,"Transmutação","1 ação","9 m","V, S","24 horas","Druida",
            "Sua magia transforma criaturas voluntárias que você possa ver em Bestas.",
            rules="Escolha qualquer número de criaturas voluntárias dentro do alcance. Cada alvo assume a forma de uma Besta Grande ou menor, com ND 4 ou inferior. A transformação não altera a personalidade do alvo; ele usa as estatísticas da forma escolhida, mantendo alinhamento e personalidade."),
        s("55-involucro-antivida","Cúpula Antivida",5,"Abjuração","1 ação","Pessoal","V, S","Concentração, até 1 hora","Druida",
            "Uma barreira móvel de energia impede a aproximação de criaturas vivas.",
            area="Emanação de 3 m centrada em você.",
            rules="Criaturas que não sejam Mortos-vivos ou Constructos não conseguem atravessar a barreira nem alcançar você através dela. A barreira se move com você; criaturas que já estejam dentro da área quando a magia é conjurada não são empurradas para fora."),
        s("55-campo-antimagia","Campo Antimagia",8,"Abjuração","1 ação","Pessoal","V, S, M (uma pitada de ferro em pó ou limalha)","Concentração, até 1 hora","Clérigo, Mago",
            "Uma esfera de antimagia suprime a energia mágica ao seu redor.",
            area="Emanação de 3 m centrada em você.",
            rules="Magias e efeitos mágicos são suprimidos dentro da área, assim como propriedades mágicas de itens. A área se move com você. Magias não podem atravessar a barreira, e criaturas invocadas ou criadas por magia desaparecem temporariamente enquanto estiverem nela."),
        s("55-antipatia-simpatia","Antipatia/Simpatia",8,"Encantamento","1 hora","18 m","V, S, M (alume embebido em vinagre para antipatia ou uma gota de mel para simpatia)","10 dias","Bardo, Druida, Mago",
            "A magia atrai ou repele criaturas de um tipo escolhido em relação a um alvo ou local.",
            area="Criatura, objeto ou área cúbica de até 60 m.",
            save="Sabedoria; sucesso: a criatura fica imune a esta conjuração por 1 minuto.",
            rules="Simpatia: criaturas do tipo escolhido ficam Enfeitiçadas e devem se aproximar. Antipatia: ficam Amedrontadas e devem se afastar. Uma criatura afetada repete o teste a cada 24 horas e sempre que terminar seu turno a mais de 18 m do alvo."),
        s("55-espada-arcana","Espada Arcana",7,"Evocação","1 ação","18 m","V, S, M (uma espada em miniatura de platina, no valor de 250 PO)","Concentração, até 1 minuto","Bardo, Mago",
            "Você cria uma espada de força que flutua no ar e ataca criaturas à sua ordem.",
            damage="3d10 de dano de força.",
            attack="Ataque mágico corpo a corpo.",
            rules="Como ação bônus, você pode mover a espada até 6 m e ordenar que ataque uma criatura a até 1,5 m dela."),
        s("55-projecao-astral","Projeção Astral",9,"Necromancia","1 hora","3 m","V, S, M (jacintho de 1.000 PO e barra de prata entalhada de 100 PO por criatura)","Especial","Clérigo, Bruxo, Mago",
            "Você e até oito criaturas voluntárias projetam suas formas astrais para o Plano Astral.",
            rules="O corpo físico permanece inconsciente em estado de animação suspensa, enquanto a forma astral viaja. Um cordão prateado conecta cada forma ao corpo; se for cortado, a alma e o corpo morrem. Ao retornar ao corpo, a criatura desperta."),
        s("55-despertar","Despertar",5,"Transmutação","8 horas","Toque","V, S, M (uma ágata de 1.000 PO, consumida)","Instantânea","Bardo, Druida",
            "Você concede inteligência despertada a uma Besta ou Planta, transformando-a em uma criatura capaz de compreender e se comunicar. A mudança altera profundamente sua relação com o mundo e permite que o alvo desenvolva pensamentos e personalidade próprios.",
            rules="O alvo recebe Inteligência 10, a capacidade de falar um idioma que você conhece e pode compreender. Uma Besta fica Enfeitiçada por você por 30 dias ou até você ou seus aliados a ferirem."),
        s("55-aura-magica-nystul","Aura Mágica do Arcanista",2,"Ilusão","1 ação","Toque","V, S, M (um pequeno quadrado de seda)","24 horas","Mago",
            "Você altera a aura mágica percebida de uma criatura ou objeto.",
            rules="Você pode mascarar a aura para parecer não mágica, mudar sua escola ou alterar como efeitos que detectam tipos de criaturas ou alinhamentos percebem o alvo. Conjurar a magia diariamente por 30 dias no mesmo alvo torna o efeito permanente."),
        s("55-maldicao","Danação",3,"Necromancia","1 ação","Toque","V, S","Concentração, até 1 minuto","Bardo, Clérigo, Mago",
            "Você toca uma criatura e a envolve com uma maldição debilitante.",
            save="Sabedoria; falha: a criatura fica Amaldiçoada.",
            rules="Escolha uma habilidade: o alvo tem Desvantagem em testes e testes de resistência feitos com ela; ou ataques contra ele têm Vantagem; ou o alvo tem Desvantagem em testes de resistência para manter Concentração; ou, em cada turno, você causa 1d8 de dano necrótico adicional ao acertá-lo com um ataque ou magia.",
            up="Com espaço de 4º círculo, a duração passa a 10 minutos; 5º ou 6º, 8 horas; 7º ou 8º, 24 horas; 9º, até ser dissipada."),
        s("55-cegueira-surdez","Cegueira/Surdez",2,"Transmutação","1 ação","9 m","V","1 minuto","Bardo, Clérigo, Feiticeiro, Mago",
            "Você priva uma criatura que possa ver de um dos sentidos escolhidos.",
            save="Constituição; falha: o alvo fica Cego ou Surdo, à sua escolha.",
            rules="O alvo repete o teste de resistência no final de cada um dos seus turnos, encerrando a magia em sucesso.",
            up="Você pode escolher uma criatura adicional por nível do espaço acima do 2º."),
        s("55-clone","Clone",8,"Necromancia","1 hora","Toque","V, S, M (diamante de pelo menos 1.000 PO e recipiente de 2.000 PO)","Instantânea; o clone amadurece em 120 dias","Mago",
            "Você cria uma duplicata inerte de uma criatura viva para servir como receptáculo para sua alma.",
            rules="Após 120 dias, o clone amadurece. Se a criatura original morrer e sua alma estiver livre e disposta, ela se transfere para o clone, que desperta com as memórias e capacidades da criatura original, mas sem equipamento."),
                s("55-conjurar-celestial","Conjurar Celestial",7,"Conjuração","1 ação","27 m","V, S","Concentração, até 10 minutos","Clérigo",
            "Você conjura um espírito das Planícies Superiores, que se manifesta como uma coluna de luz radiante.",
            area="Cilindro de 3 m de raio e 12 m de altura, centrado em um ponto dentro do alcance.",
            damage="Luz Solarizante: 6d12 de dano radiante. Luz Curativa: cura 4d12 + seu modificador de conjuração.",
            save="Destreza; metade do dano radiante em sucesso.",
            rules="Para cada criatura que você possa ver no cilindro quando a magia surge, escolha Luz Curativa (recupera 4d12 + seu modificador de conjuração PV) ou Luz Solarizante (teste de Destreza; falha: 6d12 radiante, sucesso: metade). O cilindro emite Luz Plena. Quando você se move em seu turno, também pode mover o cilindro até 9 m. Sempre que o cilindro se move para o espaço de uma criatura visível ou uma criatura visível entra nele ou termina o turno ali, você pode banhá-la em uma das luzes. Uma criatura só pode ser afetada uma vez por turno.",
            up="+1d12 para a cura e para o dano por nível do espaço acima do 7º."),
        s("55-conjurar-feerico","Conjurar Feérico",6,"Conjuração","1 ação","18 m","V, S","Concentração, até 10 minutos","Druida",
            "Você invoca um espírito Médio do Feywild em um espaço desocupado que possa ver dentro do alcance. Ele assume a aparência de uma criatura Feérica à sua escolha.",
            area="Espírito Médio em espaço desocupado dentro do alcance.",
            damage="3d12 + seu modificador de conjuração de dano psíquico.",
            attack="Ataque mágico corpo a corpo contra uma criatura a até 1,5 m do espírito.",
            rules="Quando o espírito aparece, você pode realizar um ataque mágico corpo a corpo contra uma criatura a até 1,5 m dele. Em acerto, o alvo sofre 3d12 + seu modificador de conjuração de dano psíquico e fica Amedrontado até o início do seu próximo turno; você e o espírito são fontes do medo. Em turnos posteriores, como ação bônus, teleporte o espírito para um espaço desocupado que possa ver a até 9 m do espaço que ele deixou e realize o ataque contra uma criatura a até 1,5 m dele.",
            up="+2d12 de dano por nível do espaço acima do 6º."),

    ) else listOf(
        s("5e-mensageiro-animal","Mensageiro Animal",2,"Encantamento","1 ação ou ritual","9 m","V, S, M (um bocado de comida)","24 horas","Bardo, Druida, Patrulheiro",
            "Você usa uma Besta Miúda para levar uma mensagem a um local ou pessoa que descreve.",
            rules="A Besta percorre até 40 km em 24 horas se voar, ou 25 km se não puder voar. Ao encontrar o destinatário, transmite a mensagem com sua voz e retorna ao local em que você conjurou a magia."),
        s("5e-formas-animais","Formas Animais",8,"Transmutação","1 ação","9 m","V, S","Concentração, até 24 horas","Druida",
            "Sua magia transforma criaturas voluntárias que você possa ver em Bestas.",
            rules="Escolha qualquer número de criaturas voluntárias dentro do alcance. Cada alvo assume a forma de uma Besta Grande ou menor, com ND 4 ou inferior. A transformação não altera a personalidade do alvo; ele usa as estatísticas da forma escolhida, mantendo alinhamento e personalidade."),
        s("5e-involucro-antivida","Cúpula Antivida",5,"Abjuração","1 ação","Pessoal","V, S","Concentração, até 1 hora","Druida",
            "Uma barreira móvel de energia impede a aproximação de criaturas vivas.",
            area="Emanação de 3 m centrada em você.",
            rules="Criaturas que não sejam Mortos-vivos ou Constructos não conseguem atravessar a barreira nem alcançar você através dela. A barreira se move com você; criaturas que já estejam dentro da área quando a magia é conjurada não são empurradas para fora."),
        s("5e-campo-antimagia","Campo Antimagia",8,"Abjuração","1 ação","Pessoal","V, S, M (uma pitada de ferro em pó ou limalha)","Concentração, até 1 hora","Clérigo, Mago",
            "Uma esfera de antimagia suprime a energia mágica ao seu redor.",
            area="Emanação de 3 m centrada em você.",
            rules="Magias e efeitos mágicos são suprimidos dentro da área, assim como propriedades mágicas de itens. A área se move com você. Magias não podem atravessar a barreira, e criaturas invocadas ou criadas por magia desaparecem temporariamente enquanto estiverem nela."),
        s("5e-antipatia-simpatia","Antipatia/Simpatia",8,"Encantamento","1 hora","18 m","V, S, M (alume embebido em vinagre para antipatia ou uma gota de mel para simpatia)","10 dias","Bardo, Druida, Mago",
            "A magia atrai ou repele criaturas de um tipo escolhido em relação a um alvo ou local.",
            area="Criatura, objeto ou área cúbica de até 60 m.",
            save="Sabedoria; sucesso: a criatura fica imune a esta conjuração por 1 minuto.",
            rules="Simpatia: criaturas do tipo escolhido ficam Enfeitiçadas e devem se aproximar. Antipatia: ficam Amedrontadas e devem se afastar. Uma criatura afetada repete o teste a cada 24 horas e sempre que terminar seu turno a mais de 18 m do alvo."),
        s("5e-olho-arcano","Olho Arcano",4,"Adivinhação","1 ação","9 m","V, S, M (um pouco de pelo de morcego)","Concentração, até 1 hora","Mago",
            "Você cria um sensor mágico invisível que pode observar à distância.",
            rules="O olho tem Visão no Escuro de 9 m e pode se mover até 9 m por rodada. Você recebe mentalmente informações visuais; ele pode atravessar aberturas de até 2,5 cm, mas não atravessa barreiras sólidas."),
        s("5e-tranca-arcana","Tranca Arcana",2,"Abjuração","1 ação","Toque","V, S, M (pó de ouro no valor de 25 PO, consumido)","Até ser dissipada","Mago",
            "Você toca uma porta, janela, portão, baú ou outra entrada e a tranca magicamente.",
            rules="O objeto fica trancado. Você e criaturas designadas ao conjurar podem abri-lo normalmente. A magia também aumenta em 10 a CD para abrir a fechadura ou arrombar o objeto."),
        s("5e-espada-arcana","Espada Arcana",7,"Evocação","1 ação","18 m","V, S, M (uma espada em miniatura de platina, no valor de 250 PO)","Concentração, até 1 minuto","Bardo, Mago",
            "Você cria uma espada de força que flutua no ar e ataca criaturas à sua ordem.",
            damage="3d10 de dano de força.",
            attack="Ataque mágico corpo a corpo.",
            rules="Como ação bônus, você pode mover a espada até 6 m e ordenar que ataque uma criatura a até 1,5 m dela."),
        s("5e-projecao-astral","Projeção Astral",9,"Necromancia","1 hora","3 m","V, S, M (jacintho de 1.000 PO e barra de prata entalhada de 100 PO por criatura)","Especial","Clérigo, Bruxo, Mago",
            "Você e até oito criaturas voluntárias projetam suas formas astrais para o Plano Astral.",
            rules="O corpo físico permanece inconsciente em estado de animação suspensa, enquanto a forma astral viaja. Um cordão prateado conecta cada forma ao corpo; se for cortado, a alma e o corpo morrem. Ao retornar ao corpo, a criatura desperta."),
        s("5e-despertar","Despertar",5,"Transmutação","8 horas","Toque","V, S, M (uma ágata de 1.000 PO, consumida)","Instantânea","Bardo, Druida",
            "Você concede inteligência despertada a uma Besta ou Planta, transformando-a em uma criatura capaz de compreender e se comunicar. A mudança altera profundamente sua relação com o mundo e permite que o alvo desenvolva pensamentos e personalidade próprios.",
            rules="O alvo recebe Inteligência 10, a capacidade de falar um idioma que você conhece e pode compreender. Uma Besta fica Enfeitiçada por você por 30 dias ou até você ou seus aliados a ferirem."),
        s("5e-mao-de-bigby","Mão Arcana",5,"Evocação","1 ação","36 m","V, S, M (casca de ovo e luva de couro de cobra)","Concentração, até 1 minuto","Mago",
            "Você cria uma mão grande e translúcida de força em um espaço desocupado que possa ver.",
            damage="4d8 de dano de força com Punho Cerrado; 2d6 + seu modificador de habilidade de conjuração com Mão Esmagadora.",
            rules="A mão pode bloquear, empurrar, agarrar, golpear e fornecer cobertura. Como ação bônus, você pode movê-la até 18 m e comandá-la a executar uma das opções."),
        s("5e-augurio","Augúrio",2,"Adivinhação","1 minuto (ritual)","Pessoal","V, S, M (varetas, ossos, cartas ou objetos marcados no valor de 25 PO)","Instantânea","Clérigo, Druida, Mago",
            "Você consulta entidades sobrenaturais sobre o resultado de um curso de ação específico que pretende realizar nas próximas 30 minutos.",
            rules="Você recebe uma resposta de Bem, Mal, Bem e Mal ou Nada. A magia não leva em conta possíveis mudanças de circunstâncias. Conjurá-la mais de uma vez antes de terminar um Descanso Longo aumenta a chance de resposta aleatória."),
        s("5e-conjurar-celestial","Conjurar Celestial",7,"Conjuração","1 ação","27 m","V, S","Concentração, até 1 hora","Clérigo",
            "Você invoca um ser Celestial de ND 4 ou inferior, que aparece em um espaço desocupado dentro do alcance.",
            rules="O Celestial desaparece quando seus pontos de vida chegam a 0 ou quando a magia termina. Ele é amigável a você e seus companheiros e obedece aos seus comandos verbais.")
    )
}


private fun nextSpellBatch7(edition: String): List<LibrarySpell> {
    val source = if (edition == "5.5e") "SRD 5.2.1 (2024), resumo mecânico em português" else "SRD 5.1 (2014), resumo mecânico em português"
    fun s(id:String,n:String,l:Int,school:String,time:String,range:String,comp:String,dur:String,classes:String,desc:String,
          area:String?=null,damage:String?=null,save:String?=null,attack:String?=null,rules:String?=null,up:String?=null)=LibrarySpell(
        id=id,name=n,level=l,school=school,castingTime=time,range=range,components=comp,duration=dur,classes=classes,
        description=desc,source=source,areaOfEffect=area,damageOrHealing=damage,savingThrow=save,attack=attack,mechanics=rules,higherLevels=up
    )
    return if (edition == "5.5e") listOf(
        s("55-sentido-da-besta","Sentido da Besta",2,"Adivinhação","1 ação (ritual)","Toque","S","Concentração, até 1 hora","Druida, Patrulheiro",
            "Você toca uma Besta voluntária e percebe o que ela percebe até a magia terminar.",
            rules="Enquanto estiver no mesmo plano de existência, você pode usar sua ação para ver pelos olhos da Besta e ouvir pelo que ela ouve, recebendo os benefícios de quaisquer sentidos especiais que ela possua. Durante esse período, você fica Cego e Surdo em relação aos seus próprios sentidos."),
        s("55-farol-esperanca","Sinal de Esperança",3,"Abjuração","1 ação","9 m","V, S","Concentração, até 1 minuto","Clérigo",
            "Sua magia concede esperança e vitalidade a qualquer número de criaturas escolhidas dentro do alcance.",
            area="Qualquer número de criaturas que você possa ver dentro do alcance.",
            rules="Os alvos têm Vantagem em testes de resistência de Sabedoria e em testes de resistência contra a morte. Além disso, recuperam o número máximo possível de pontos de vida sempre que receberem cura."),
        s("55-duelo-compelido","Duelo Compelido",1,"Encantamento","1 ação bônus","9 m","V","Concentração, até 1 minuto","Paladino",
            "Você desafia uma criatura e tenta obrigar sua atenção a permanecer voltada para você. A magia dificulta que o alvo ataque outros adversários ou se afaste, criando uma oportunidade para proteger aliados e controlar a posição do confronto.",
            save="Sabedoria; falha: o alvo fica marcado pelo desafio.",
            rules="O alvo tem Desvantagem nas jogadas de ataque contra criaturas que não sejam você e deve realizar um teste de Sabedoria sempre que tentar se mover para um espaço a mais de 9 m de você. O efeito termina se você atacar outra criatura, conjurar uma magia hostil contra outra criatura ou se um aliado seu causar dano ao alvo."),
        s("55-detectar-magia","Detectar Magia",1,"Adivinhação","1 ação (ritual)","Pessoal","V, S","Concentração, até 10 minutos","Bardo, Clérigo, Druida, Paladino, Patrulheiro, Feiticeiro, Mago",
            "Você amplia sua percepção para identificar a presença de energia mágica ao seu redor. A aura de uma criatura, objeto ou efeito encantado pode ser percebida, e uma análise mais atenta revela informações sobre a natureza arcana daquilo que está sob sua observação.",
            area="Emanação de 9 m centrada em você.",
            rules="Você sente a presença de magia e pode usar sua ação para ver uma aura tênue ao redor de qualquer criatura ou objeto visível que contenha magia, além de aprender sua escola, se houver. A magia é bloqueada por 30 cm de pedra, 2,5 cm de metal comum, uma folha fina de chumbo ou 90 cm de madeira ou terra."),
        s("55-visao-noturna","Visão no Escuro",2,"Transmutação","1 ação","Toque","V, S, M (uma cenoura seca)","8 horas","Druida, Patrulheiro, Feiticeiro, Mago",
            "Você toca uma criatura voluntária e concede a ela Visão no Escuro.",
            rules="O alvo recebe Visão no Escuro com alcance de 45 m."),
        s("55-luz-dia","Luz do Dia",3,"Evocação","1 ação","18 m","V, S","1 hora","Clérigo, Druida, Paladino, Patrulheiro, Feiticeiro",
            "Você faz a luz solar se espalhar a partir de um ponto dentro do alcance ou de um objeto que não esteja sendo vestido ou carregado.",
            area="Esfera de 18 m de raio ou Emanação de 18 m a partir do objeto escolhido; Penumbra por mais 18 m.",
            rules="A área produz Luz Plena equivalente à luz solar. Ao conjurar sobre um objeto, a luz preenche a Emanação originada nele; cobrir o objeto com algo opaco, como uma tigela ou elmo, bloqueia a luz. Se a área se sobrepuser à Escuridão criada por magia de 3º círculo ou inferior, essa outra magia é dissipada."),
        s("55-aprimorar-habilidade","Aprimorar Atributo",2,"Transmutação","1 ação","Toque","V, S, M (pelo ou pena de uma Besta)","Concentração, até 1 hora","Bardo, Clérigo, Druida, Patrulheiro, Feiticeiro, Mago",
            "Você toca uma criatura e escolhe Força, Destreza, Inteligência, Sabedoria ou Carisma. Durante a duração, o alvo tem Vantagem em testes de atributo que usem o atributo escolhido.",
            rules="Escolha Força, Destreza, Inteligência, Sabedoria ou Carisma. O alvo tem Vantagem em testes de atributo que usem o atributo escolhido durante a duração. Constituição não é uma opção para esta magia.",
            up="+1 criatura por nível do espaço acima do 2º; você pode escolher um atributo diferente para cada alvo."),
        s("55-ampliar-reduzir","Aumentar/Reduzir",2,"Transmutação","1 ação","9 m","V, S, M (uma pitada de ferro em pó)","Concentração, até 1 minuto","Bardo, Druida, Feiticeiro, Mago",
            "Você aumenta ou reduz em uma categoria o tamanho de uma criatura ou objeto que possa ver dentro do alcance. Um objeto alvo não pode estar sendo vestido nem carregado.",
            save="Constituição; apenas uma criatura involuntária pode fazer a salvaguarda. Sucesso: a magia não tem efeito.",
            damage="Aumentar: +1d4 de dano ao acertar com armas aumentadas ou Ataques Desarmados. Reduzir: -1d4 de dano nesses ataques (mínimo 1).",
            rules="Um objeto alvo não pode estar sendo vestido nem carregado. Tudo o que uma criatura afetada estiver vestindo ou carregando muda de tamanho junto com ela. Qualquer item que ela solte volta imediatamente ao tamanho normal; armas arremessadas e munições voltam ao tamanho normal logo após acertarem ou errarem. Aumentar: o alvo cresce uma categoria de tamanho e tem Vantagem em testes de Força e salvaguardas de Força; seus ataques com armas aumentadas e Ataques Desarmados causam 1d4 de dano adicional ao acertar. Reduzir: o alvo diminui uma categoria de tamanho e tem Desvantagem em testes de Força e salvaguardas de Força; seus ataques com armas reduzidas e Ataques Desarmados causam 1d4 de dano a menos ao acertar (mínimo 1)."),
        s("55-detectar-armadilhas","Encontrar Armadilhas",2,"Adivinhação","1 ação","36 m","V, S","Instantânea","Clérigo, Druida, Patrulheiro",
            "Você sente a presença de armadilhas dentro do alcance e na linha de visão.",
            rules="A magia revela que existe uma armadilha em um objeto ou área visível, mas não revela a localização exata nem a natureza da armadilha."),
        s("55-lamina-flamejante","Lâmina Flamejante",2,"Evocação","1 ação bônus","Pessoal","V, S, M (folha de sumagre)","Concentração, até 10 minutos","Druida, Feiticeiro",
            "Uma lâmina de fogo vivo toma forma em sua mão livre, projetando luz e calor enquanto você a controla. Ela pode ser usada em combate como uma arma mágica corpo a corpo, e seus golpes deixam queimaduras intensas em quem for atingido.",
            damage="3d6 de dano de fogo.",
            attack="Ataque mágico corpo a corpo.",
            rules="A lâmina emite luz plena em 3 m e penumbra por mais 3 m. Quando você usa a ação de Magia para atacar com ela, faz um ataque mágico corpo a corpo; ao acertar, causa 3d6 de dano de fogo. A lâmina pode ser solta ou empunhada, mas não é uma arma."),
        s("55-marca-incandescente","Golpe Marcador",2,"Evocação","1 ação bônus","Pessoal","V","Concentração, até 1 minuto","Paladino",
            "A próxima vez que você acertar uma criatura com um ataque com arma antes do fim da magia, o ataque causa dano radiante adicional e revela o alvo.",
            damage="2d6 de dano radiante adicional.",
            rules="O alvo emite luz plena em 1,5 m e penumbra por mais 3 m, não pode ficar Invisível e ataques contra ele não sofrem Desvantagem por estar invisível. A luz revela o alvo até a magia terminar.")
    ) else listOf(
        s("5e-sentido-da-besta","Sentido da Besta",2,"Adivinhação","1 ação (ritual)","Toque","S","Concentração, até 1 hora","Druida, Patrulheiro",
            "Você toca uma Besta voluntária e percebe o que ela percebe até a magia terminar.",
            rules="Enquanto estiver no mesmo plano de existência, você pode usar sua ação para ver pelos olhos da Besta e ouvir pelo que ela ouve, recebendo os benefícios de quaisquer sentidos especiais que ela possua. Durante esse período, você fica Cego e Surdo em relação aos seus próprios sentidos."),
        s("5e-farol-esperanca","Sinal de Esperança",3,"Abjuração","1 ação","9 m","V, S","Concentração, até 1 minuto","Clérigo",
            "Sua magia concede esperança e vitalidade a qualquer número de criaturas escolhidas dentro do alcance.",
            area="Qualquer número de criaturas que você possa ver dentro do alcance.",
            rules="Os alvos têm Vantagem em testes de resistência de Sabedoria e em testes de resistência contra a morte. Além disso, recuperam o número máximo possível de pontos de vida sempre que receberem cura."),
        s("5e-duelo-compelido","Duelo Compelido",1,"Encantamento","1 ação bônus","9 m","V","Concentração, até 1 minuto","Paladino",
            "Você desafia uma criatura e tenta obrigar sua atenção a permanecer voltada para você. A magia dificulta que o alvo ataque outros adversários ou se afaste, criando uma oportunidade para proteger aliados e controlar a posição do confronto.",
            save="Sabedoria; falha: o alvo fica marcado pelo desafio.",
            rules="O alvo tem Desvantagem nas jogadas de ataque contra criaturas que não sejam você e deve realizar um teste de Sabedoria sempre que tentar se mover para um espaço a mais de 9 m de você. O efeito termina se você atacar outra criatura, conjurar uma magia hostil contra outra criatura ou se um aliado seu causar dano ao alvo."),
        s("5e-detectar-magia","Detectar Magia",1,"Adivinhação","1 ação (ritual)","Pessoal","V, S","Concentração, até 10 minutos","Bardo, Clérigo, Druida, Paladino, Patrulheiro, Feiticeiro, Mago",
            "Você amplia sua percepção para identificar a presença de energia mágica ao seu redor. A aura de uma criatura, objeto ou efeito encantado pode ser percebida, e uma análise mais atenta revela informações sobre a natureza arcana daquilo que está sob sua observação.",
            area="Emanação de 9 m centrada em você.",
            rules="Você sente a presença de magia e pode usar sua ação para ver uma aura tênue ao redor de qualquer criatura ou objeto visível que contenha magia, além de aprender sua escola, se houver. A magia é bloqueada por 30 cm de pedra, 2,5 cm de metal comum, uma folha fina de chumbo ou 90 cm de madeira ou terra."),
        s("5e-visao-noturna","Visão no Escuro",2,"Transmutação","1 ação","Toque","V, S, M (uma pitada de cenoura seca ou ágata)","8 horas","Druida, Patrulheiro, Feiticeiro, Mago",
            "Você toca uma criatura voluntária e concede a ela Visão no Escuro.",
            rules="O alvo recebe Visão no Escuro com alcance de 18 m."),
        s("5e-luz-dia","Luz do Dia",3,"Evocação","1 ação","18 m","V, S","1 hora","Clérigo, Druida, Patrulheiro",
            "Um objeto que você toca irradia luz solar em uma esfera brilhante.",
            area="Esfera de 18 m de raio de luz plena e mais 18 m de penumbra.",
            rules="A luz é considerada luz solar. Se o objeto estiver coberto, a luz é bloqueada. Se a área se sobrepuser a uma área de escuridão criada por magia de 3º círculo ou inferior, a magia que criou a escuridão é dissipada."),
        s("5e-aprimorar-habilidade","Aprimorar Habilidade",2,"Transmutação","1 ação","Toque","V, S, M (pelo ou pena de uma Besta)","Concentração, até 1 hora","Bardo, Clérigo, Druida, Feiticeiro",
            "Você toca uma criatura e escolhe um dos seis aprimoramentos mágicos; o alvo recebe os benefícios da opção escolhida.",
            rules="Resistência do Urso: Vantagem em testes de Constituição e 2d6 PV temporários. Força do Touro: Vantagem em testes de Força e capacidade de carga dobrada. Graça do Gato: Vantagem em testes de Destreza e não sofre dano em quedas de até 6 m se não estiver Incapacitado. Esplendor da Águia: Vantagem em testes de Carisma. Astúcia da Raposa: Vantagem em testes de Inteligência. Sabedoria da Coruja: Vantagem em testes de Sabedoria.",
            up="Com um espaço de 3º círculo ou superior, você pode escolher uma criatura adicional para cada nível do espaço acima do 2º."),
        s("5e-ampliar-reduzir","Ampliar/Reduzir",2,"Transmutação","1 ação","9 m","V, S, M (uma pitada de ferro em pó)","Concentração, até 1 minuto","Feiticeiro, Mago",
            "Você altera magicamente o tamanho de uma criatura ou objeto que possa ver dentro do alcance.",
            save="Constituição; criatura voluntária pode escolher falhar.",
            rules="Ampliar: o alvo dobra suas dimensões e tem Vantagem em testes de Força e testes de resistência de Força; seus ataques com armas causam 1d4 de dano adicional. Reduzir: o alvo tem metade das dimensões, Desvantagem em testes e testes de resistência de Força, e seus ataques com armas causam 1d4 de dano a menos."),
        s("5e-detectar-armadilhas","Detectar Armadilhas",2,"Adivinhação","1 ação","36 m","V, S","Instantânea","Clérigo, Druida, Patrulheiro",
            "Você sente a presença de armadilhas dentro do alcance e na linha de visão.",
            rules="A magia revela que existe uma armadilha em um objeto ou área visível, mas não revela a localização exata nem a natureza da armadilha."),
        s("5e-lamina-flamejante","Lâmina Flamejante",2,"Evocação","1 ação bônus","Pessoal","V, S, M (folha de sumagre)","Concentração, até 10 minutos","Druida, Feiticeiro",
            "Uma lâmina de fogo vivo toma forma em sua mão livre, projetando luz e calor enquanto você a controla. Ela pode ser usada em combate como uma arma mágica corpo a corpo, e seus golpes deixam queimaduras intensas em quem for atingido.",
            damage="3d6 de dano de fogo.",
            attack="Ataque mágico corpo a corpo.",
            rules="A lâmina emite luz plena em 3 m e penumbra por mais 3 m. Quando você usa a ação para atacar com ela, faz um ataque mágico corpo a corpo; ao acertar, causa 3d6 de dano de fogo. A lâmina pode ser solta ou empunhada, mas não é uma arma."),
        s("5e-marca-incandescente","Marca da Punição",2,"Evocação","1 ação bônus","Pessoal","V","Concentração, até 1 minuto","Paladino",
            "A próxima vez que você acertar uma criatura com um ataque com arma antes do fim da magia, o ataque causa dano radiante adicional e revela o alvo.",
            damage="2d6 de dano radiante adicional.",
            rules="O alvo emite luz plena em 1,5 m e penumbra por mais 3 m, não pode ficar Invisível e ataques contra ele não sofrem Desvantagem por estar invisível. A luz revela o alvo até a magia terminar.")
    )
}


private fun nextSpellBatch8(edition: String): List<LibrarySpell> {
    val source = if (edition == "5.5e") "SRD 5.2.1 (2024), resumo mecânico em português" else "SRD 5.1 (2014), resumo mecânico em português"
    fun s(id:String,n:String,l:Int,school:String,time:String,range:String,comp:String,dur:String,classes:String,desc:String,
          area:String?=null,damage:String?=null,save:String?=null,attack:String?=null,rules:String?=null,up:String?=null)=LibrarySpell(
        id=id,name=n,level=l,school=school,castingTime=time,range=range,components=comp,duration=dur,classes=classes,
        description=desc,source=source,areaOfEffect=area,damageOrHealing=damage,savingThrow=save,attack=attack,mechanics=rules,higherLevels=up
    )
    return if (edition == "5.5e") listOf(
        s("55-escalada-aranha","Escalada de Aranha",2,"Transmutação","1 ação","Toque","V, S, M (uma gota de betume e uma aranha)","Concentração, até 1 hora","Feiticeiro, Bruxo, Mago","Você concede a uma criatura voluntária a capacidade de se mover por superfícies verticais e tetos.",rules="O alvo ganha deslocamento de escalada igual ao seu deslocamento de caminhada e pode se mover por paredes e tetos, inclusive de cabeça para baixo, sem usar as mãos."),
        s("55-nuvem-adagas","Nuvem de Adagas",2,"Conjuração","1 ação","18 m","V, S, M (uma lasca de vidro)","Concentração, até 1 minuto","Bardo, Feiticeiro, Bruxo, Mago","Você cria uma nuvem de lâminas giratórias que ocupa um cubo de espaço. As adagas cortam criaturas que entram na área pela primeira vez em um turno ou que começam o turno dentro dela.",area="Cubo de 1,5 m",damage="4d4 de dano cortante",rules="Uma criatura sofre o dano quando entra na área pela primeira vez em um turno ou começa seu turno nela. A área é preenchida por lâminas mágicas."),
        s("55-enviar-mensagem","Remeter",3,"Adivinhação","1 ação","Ilimitado (mesmo plano)","V, S, M (um pequeno fio de cobre)","1 rodada","Bardo, Clérigo, Mago","Você envia uma mensagem mental curta a uma criatura conhecida.",rules="A mensagem pode conter até 25 palavras. O alvo ouve mentalmente a mensagem e pode responder imediatamente, também por pensamento. Há 5% de chance de falha quando o alvo está em outro plano."),
        s("55-controlar-agua","Controlar Água",4,"Transmutação","1 ação","90 m","V, S, M (uma gota de água e uma pitada de poeira)","Concentração, até 10 minutos","Druida, Feiticeiro, Mago","Você assume o controle de uma massa de água e altera seu movimento ou formato dentro da área da magia. Pode criar ondas, mudar o curso de uma corrente, separar a água em regiões ou provocar uma elevação, usando o líquido como ferramenta para modificar o ambiente.",area="Cubo de até 30 m",rules="Ao conjurar, escolha um efeito: Inundação eleva o nível da água; Dividir Água abre uma passagem; Redirecionar Fluxo muda a direção do curso; ou Redemoinho cria um vórtice que pode arrastar criaturas e embarcações. Você pode usar uma ação para mudar o efeito enquanto a magia durar."),
        s("55-escudo-fogo","Escudo de Fogo",4,"Evocação","1 ação","Pessoal","V, S, M (fósforo ou um vagalume)","10 minutos","Druida, Feiticeiro, Mago","Chamas mágicas envolvem você e oferecem proteção contra frio ou fogo.",damage="2d8 de dano de fogo ou frio",rules="Escolha um escudo quente ou frio. O escudo quente concede Resistência a dano de frio; o frio concede Resistência a dano de fogo. Uma criatura que acerte você com um ataque corpo a corpo a até 1,5 m sofre 2d8 de dano do tipo correspondente ao escudo."),
        s("55-localizar-criatura","Localizar Criatura",4,"Adivinhação","1 ação","Pessoal","V, S, M (um pouco de pelo de um cão de caça)","Concentração, até 1 hora","Bardo, Druida, Paladino, Patrulheiro, Mago","Você percebe a direção de uma criatura específica que conhece.",rules="Descreva ou nomeie uma criatura familiar a você. Enquanto ela estiver a até 300 m, você sabe a direção em que se encontra. A magia não localiza a criatura se água corrente com pelo menos 3 m de largura bloquear o caminho direto, nem se ela estiver a pelo menos 30 cm de chumbo ou 90 cm de madeira ou terra."),
                        s("55-dominar-pessoa","Dominar Pessoa",5,"Encantamento","1 ação","18 m","V, S","Concentração, até 1 minuto","Bardo, Feiticeiro, Mago","Você tenta enfeitiçar um Humanoide que possa ver dentro do alcance.",save="Sabedoria; o alvo tem Vantagem se você ou seus aliados estiverem lutando contra ele.",rules="Em falha, o alvo fica Enfeitiçado. Sempre que sofrer dano, repete o teste de resistência, encerrando a magia em sucesso. Enquanto vocês estiverem no mesmo plano, você mantém um elo telepático. No seu turno, pode usar esse elo para emitir comandos sem gastar ação; o alvo faz o melhor possível para obedecer em seu turno. Se concluir uma ordem e não receber outra, age e se move como quiser, priorizando a própria proteção. Você pode comandar o alvo a usar uma Reação, mas também deve gastar sua própria Reação para isso.",up="Com espaço de 6º círculo, a duração máxima passa a 10 minutos; com 7º, 1 hora; com 8º ou superior, 8 horas."),
        s("55-passo-arvores","Passo Arbóreo",5,"Conjuração","1 ação","Pessoal","V, S","Concentração, até 1 minuto","Druida, Patrulheiro","Você passa a viajar entre árvores vivas como se elas fossem portais naturais.",rules="Uma vez por turno, você pode gastar 1,5 m de deslocamento para entrar em uma árvore viva e sair de outra árvore da mesma espécie e de tamanho suficiente para comportá-lo, a até 150 m. Você aparece em um espaço desocupado a até 1,5 m dela. Ao terminar dentro de uma árvore, é expelido para o espaço desocupado mais próximo.")
    ) else listOf(
        s("5e-escalada-aranha","Escalada de Aranha",2,"Transmutação","1 ação","Toque","V, S, M (uma gota de betume e uma aranha)","Concentração, até 1 hora","Feiticeiro, Bruxo, Mago","Você concede a uma criatura voluntária a capacidade de se mover por superfícies verticais e tetos.",rules="O alvo ganha deslocamento de escalada igual ao seu deslocamento de caminhada e pode se mover por paredes e tetos, inclusive de cabeça para baixo, sem usar as mãos."),
        s("5e-nuvem-adagas","Nuvem de Adagas",2,"Conjuração","1 ação","18 m","V, S, M (uma lasca de vidro)","Concentração, até 1 minuto","Bardo, Feiticeiro, Bruxo, Mago","Você cria uma nuvem de adagas giratórias em um espaço escolhido.",area="Cubo de 1,5 m",damage="4d4 de dano cortante",rules="Uma criatura sofre o dano quando entra na área pela primeira vez em um turno ou começa seu turno nela. A área é preenchida por lâminas mágicas."),
        s("5e-enviar-mensagem","Enviar Mensagem",3,"Adivinhação","1 ação","Ilimitado (mesmo plano)","V, S, M (um pequeno fio de cobre)","1 rodada","Bardo, Clérigo, Mago","Você envia uma mensagem mental curta a uma criatura conhecida.",rules="A mensagem pode conter até 25 palavras. O alvo ouve mentalmente a mensagem e pode responder imediatamente, também por pensamento. Há 5% de chance de falha quando o alvo está em outro plano."),
        s("5e-controlar-agua","Controlar Água",4,"Transmutação","1 ação","90 m","V, S, M (uma gota de água e uma pitada de poeira)","Concentração, até 10 minutos","Druida, Feiticeiro, Mago","Você assume o controle de uma massa de água e altera seu movimento ou formato dentro da área da magia. Pode criar ondas, mudar o curso de uma corrente, separar a água em regiões ou provocar uma elevação, usando o líquido como ferramenta para modificar o ambiente.",area="Cubo de até 30 m",rules="Ao conjurar, escolha um efeito: Inundação eleva o nível da água; Dividir Água abre uma passagem; Redirecionar Fluxo muda a direção do curso; ou Redemoinho cria um vórtice que pode arrastar criaturas e embarcações. Você pode usar uma ação para mudar o efeito enquanto a magia durar."),
        s("5e-escudo-fogo","Escudo de Fogo",4,"Evocação","1 ação","Pessoal","V, S, M (fósforo ou um vagalume)","10 minutos","Mago","Chamas mágicas envolvem você e oferecem proteção contra frio ou fogo.",damage="2d8 de dano de fogo ou frio",rules="Escolha um escudo quente ou frio. O escudo quente concede Resistência a dano de frio; o frio concede Resistência a dano de fogo. Uma criatura que acerte você com um ataque corpo a corpo a até 1,5 m sofre 2d8 de dano do tipo correspondente ao escudo."),
        s("5e-localizar-criatura","Localizar Criatura",4,"Adivinhação","1 ação","Pessoal","V, S, M (um pouco de pelo de um cão de caça)","Concentração, até 1 hora","Bardo, Druida, Paladino, Patrulheiro, Mago","Você percebe a direção de uma criatura específica que conhece.",rules="Descreva ou nomeie uma criatura familiar a você. Enquanto ela estiver a até 300 m, você sabe a direção em que se encontra. A magia não localiza a criatura se água corrente com pelo menos 3 m de largura bloquear o caminho direto, nem se ela estiver a pelo menos 30 cm de chumbo ou 90 cm de madeira ou terra."),
        s("5e-dominar-pessoa","Dominar Pessoa",5,"Encantamento","1 ação","18 m","V, S","Concentração, até 1 minuto","Bardo, Feiticeiro, Mago","Você tenta subjugar magicamente a vontade de um Humanoide que possa ver.",save="Sabedoria; sucesso encerra a magia",rules="Em uma falha, o alvo fica Enfeitiçado e você estabelece um elo telepático enquanto estiverem no mesmo plano. Você pode emitir comandos mentalmente sem gastar uma ação. O alvo tem Vantagem no teste se você ou seus aliados estiverem lutando contra ele. Sempre que sofrer dano, repete o teste, encerrando a magia em caso de sucesso.",up="Com espaço de 6º círculo, a duração máxima passa a 10 minutos; com 7º, 1 hora; com 8º ou superior, 8 horas."),
        s("5e-passo-arvores","Passo Arbóreo",5,"Conjuração","1 ação","Pessoal","V, S","Concentração, até 1 minuto","Druida, Patrulheiro","Você passa a viajar entre árvores vivas como se elas fossem portais naturais.",rules="Uma vez por turno, você pode gastar 1,5 m de deslocamento para entrar em uma árvore viva e sair de outra árvore da mesma espécie e de tamanho suficiente para comportá-lo, a até 150 m. Você aparece em um espaço desocupado a até 1,5 m dela. Ao terminar dentro de uma árvore, é expelido para o espaço desocupado mais próximo.")
    )
}


private fun nextSpellBatch9(edition: String): List<LibrarySpell> {
    val source = if (edition == "5.5e") "SRD 5.2.1 (2024), resumo mecânico em português" else "SRD 5.1 (2014), resumo mecânico em português"
    fun s(id:String,n:String,l:Int,school:String,time:String,range:String,comp:String,dur:String,classes:String,desc:String,
          area:String?=null,damage:String?=null,save:String?=null,attack:String?=null,rules:String?=null,up:String?=null)=LibrarySpell(
        id=id,name=n,level=l,school=school,castingTime=time,range=range,components=comp,duration=dur,classes=classes,
        description=desc,source=source,areaOfEffect=area,damageOrHealing=damage,savingThrow=save,attack=attack,mechanics=rules,higherLevels=up
    )
    return if (edition == "5.5e") listOf(
        s("55-glifo-protecao","Glifo de Proteção",3,"Abjuração","1 hora","Toque","V, S, M (incenso e pó de diamante no valor de 200 PO, consumidos)","Até ser dissipado ou disparado","Bardo, Clérigo, Mago","Você inscreve um glifo mágico que protege uma superfície ou objeto.",area="Glifo inscrito em superfície ou objeto",damage="Explosão: 5d8 de dano (tipo escolhido)",save="Destreza; sucesso reduz o dano à metade",rules="Ao conjurar, escolha um glifo explosivo ou um glifo de magia. O gatilho pode ser definido por condições observáveis. Quando ativado, o glifo explode em uma esfera de 6 m de raio; criaturas na área fazem o teste de resistência. Um glifo de magia pode armazenar uma magia preparada de até 3º círculo que tenha como alvo uma criatura ou área."),
        s("55-nao-deteccao","Indetectável",3,"Abjuração","1 ação","Toque","V, S, M (uma pitada de pó de diamante no valor de 25 PO)","8 horas","Bardo, Patrulheiro, Mago","Você oculta uma criatura ou objeto contra efeitos de adivinhação.",rules="O alvo não pode ser localizado por magias de adivinhação nem percebido por sensores mágicos de espionagem. A magia protege uma criatura voluntária ou um objeto que caiba inteiramente em uma esfera de 3 m de diâmetro."),
        s("55-crescimento-plantas","Crescimento de Plantas",3,"Transmutação","1 ação ou 8 horas","45 m","V, S","Instantânea","Bardo, Druida, Patrulheiro","Você estimula a vegetação de uma região por meio de energia natural. As plantas podem crescer e se tornar densas, dificultando a passagem, ou receber uma bênção de fertilidade que melhora a produção agrícola, conforme a modalidade escolhida ao conjurar.",area="Vegetação em um círculo de 30 m de raio ou região agrícola de até 800 m de raio",rules="Conjuração de 1 ação: plantas em um círculo de 30 m de raio tornam a área difícil de atravessar; cada 1,5 m de movimento custa 6 m. Conjuração de 8 horas: plantas em uma região ampla ficam mais produtivas durante um ano, gerando o dobro da colheita normal."),
        s("55-nuvem-fetida","Nuvem Fétida",3,"Conjuração","1 ação","27 m","V, S, M (um ovo podre ou folhas de repolho)","Concentração, até 1 minuto","Bardo, Feiticeiro, Mago","Você cria uma nuvem nauseante que obscurece a visão e incapacita quem não resistir.",area="Esfera de 6 m de raio",save="Constituição; falha impede a criatura de realizar ações enquanto estiver na nuvem",rules="A nuvem se espalha ao redor de um ponto escolhido. Uma criatura que comece seu turno na área deve realizar o teste de resistência; em uma falha, passa o turno cambaleando e vomitando, sem conseguir realizar ações. Criaturas que não precisam respirar ou são imunes a veneno têm sucesso automático."),
        s("55-pequena-cabana","Pequeno Refúgio",3,"Evocação","1 minuto (ritual)","Pessoal","V, S, M (uma pequena conta de cristal)","8 horas","Bardo, Mago","Uma cúpula imóvel de força protege você e seus companheiros durante um descanso.",area="Hemisfério de 3 m de raio",rules="A cúpula acomoda até nove criaturas de tamanho Médio ou menor. O interior permanece seco e confortável. Criaturas e objetos que estavam dentro quando a magia foi conjurada podem atravessar a barreira livremente; os demais não podem entrar. Magias e ataques não atravessam a cúpula. A magia termina se você sair da área."),
        s("55-idiomas","Línguas",3,"Adivinhação","1 ação","Toque","V, M (um pequeno modelo de zigurate)","1 hora","Bardo, Clérigo, Bruxo, Mago","Você concede a uma criatura a capacidade de compreender idiomas falados.",rules="O alvo compreende o significado literal de qualquer idioma falado que ouvir. Além disso, qualquer criatura que conheça pelo menos um idioma e possa ouvir o alvo entende o que ele diz."),
        s("55-confusao","Confusão",4,"Encantamento","1 ação","27 m","V, S, M (três cascas de noz)","Concentração, até 1 minuto","Bardo, Druida, Feiticeiro, Mago","Você distorce a percepção das criaturas em uma área, tornando suas ações imprevisíveis.",area="Esfera de 3 m de raio",save="Sabedoria; sucesso evita o efeito",rules="Criaturas na área fazem o teste de resistência quando a magia surge ou quando começam seu turno nela. Em uma falha, não podem realizar Reações e rolam 1d10 no início de cada turno para determinar seu comportamento, podendo permanecer imóveis, mover-se aleatoriamente ou atacar uma criatura ao alcance."),
        s("55-geas","Missão",5,"Encantamento","1 minuto","18 m","V","30 dias","Bardo, Clérigo, Druida, Paladino, Mago","Você impõe uma ordem mágica a uma criatura que possa ouvir e compreender você.",save="Sabedoria; sucesso encerra a magia",damage="5d10 de dano psíquico (no máximo uma vez por dia)",rules="Em uma falha, a criatura fica Enfeitiçada por você e deve cumprir uma ordem específica. Se agir diretamente contra ela, sofre 5d10 de dano psíquico, no máximo uma vez por dia. A ordem não pode exigir uma ação suicida evidente. A magia pode ser encerrada por Remover Maldição, Restauração Maior ou Desejo."),
        s("55-conhecimento-lendario","Conhecimento Lendário",5,"Adivinhação","10 minutos","Pessoal","V, S, M (incenso no valor de 250 PO e uma tira de marfim no valor de 50 PO)","Instantânea","Bardo, Clérigo, Mago","Você revela informações lendárias sobre uma pessoa, lugar ou objeto importante.",rules="Se o alvo tiver importância lendária, você aprende fatos significativos sobre ele. Quanto mais informações você já possuir, mais precisas e detalhadas serão as respostas. Se o alvo não tiver relevância lendária, a magia não revela informação útil."),
        s("55-enganar","Despistar",5,"Ilusão","1 ação","Pessoal","S","Concentração, até 1 hora","Bardo, Mago","Você se torna invisível e cria uma cópia ilusória que pode agir à distância.",rules="Você fica Invisível e, ao mesmo tempo, uma cópia ilusória sua aparece onde você estava. Você pode ver e ouvir através dela e movê-la até o dobro do seu deslocamento usando uma ação. A cópia é intangível e não pode atacar nem interagir fisicamente."),
        s("55-modificar-memoria","Modificar Memória",5,"Encantamento","1 ação","9 m","V, S","Concentração, até 1 minuto","Bardo, Mago","Você altera a lembrança de uma criatura que possa ver, escolhendo um acontecimento recente e modificando a forma como ela o recorda. A magia pode apagar detalhes, substituir partes da experiência ou criar uma interpretação diferente, mas não controla todas as memórias do alvo.",save="Sabedoria; sucesso impede a alteração",rules="Em uma falha, o alvo fica Enfeitiçado e Incapacitado enquanto você altera sua lembrança de um evento ocorrido nas últimas 24 horas, que tenha durado até 10 minutos. Você pode apagar, alterar ou criar uma lembrança coerente. A magia termina se o alvo sofrer dano ou se você não mantiver a concentração pelo tempo necessário."),
        s("55-vinculo-telepatico","Ligação Telepática",5,"Adivinhação","1 ação (ritual)","9 m","V, S, M (cascas de ovos de duas espécies diferentes)","1 hora","Mago","Você estabelece uma ligação mental entre um grupo de criaturas voluntárias, permitindo que compartilhem pensamentos e mensagens sem falar. O vínculo facilita a coordenação à distância e permite que os participantes mantenham comunicação mesmo quando não conseguem se ouvir.",rules="Escolha até oito criaturas voluntárias dentro do alcance. Enquanto estiverem no mesmo plano de existência, podem comunicar-se telepaticamente entre si, independentemente da distância. A magia funciona mesmo que as criaturas não compartilhem um idioma, desde que cada uma tenha Inteligência 3 ou superior.")
    ) else listOf(
        s("5e-glifo-protecao","Glifo de Vigilância",3,"Abjuração","1 hora","Toque","V, S, M (incenso e pó de diamante no valor de 200 PO, consumidos)","Até ser dissipado ou disparado","Bardo, Clérigo, Mago","Você inscreve um glifo mágico que protege uma superfície ou objeto.",area="Glifo inscrito em superfície ou objeto",damage="Explosão: 5d8 de dano (tipo escolhido)",save="Destreza; sucesso reduz o dano à metade",rules="Ao conjurar, escolha um glifo explosivo ou um glifo de magia. O gatilho pode ser definido por condições observáveis. Quando ativado, o glifo explode em uma esfera de 6 m de raio; criaturas na área fazem o teste de resistência. Um glifo de magia pode armazenar uma magia preparada de até 3º círculo que tenha como alvo uma criatura ou área."),
        s("5e-nao-deteccao","Dificultar Detecção",3,"Abjuração","1 ação","Toque","V, S, M (uma pitada de pó de diamante no valor de 25 PO)","8 horas","Bardo, Patrulheiro, Mago","Você oculta uma criatura ou objeto contra efeitos de adivinhação.",rules="O alvo não pode ser localizado por magias de adivinhação nem percebido por sensores mágicos de espionagem. A magia protege uma criatura voluntária ou um objeto que caiba inteiramente em uma esfera de 3 m de diâmetro."),
        s("5e-crescimento-plantas","Crescimento de Plantas",3,"Transmutação","1 ação ou 8 horas","45 m","V, S","Instantânea","Bardo, Druida, Patrulheiro","Você estimula a vegetação de uma região por meio de energia natural. As plantas podem crescer e se tornar densas, dificultando a passagem, ou receber uma bênção de fertilidade que melhora a produção agrícola, conforme a modalidade escolhida ao conjurar.",area="Vegetação em um círculo de 30 m de raio ou região agrícola de até 800 m de raio",rules="Conjuração de 1 ação: plantas em um círculo de 30 m de raio tornam a área difícil de atravessar; cada 1,5 m de movimento custa 6 m. Conjuração de 8 horas: plantas em uma região ampla ficam mais produtivas durante um ano, gerando o dobro da colheita normal."),
        s("5e-nuvem-fetida","Névoa Fétida",3,"Conjuração","1 ação","27 m","V, S, M (um ovo podre ou folhas de repolho)","Concentração, até 1 minuto","Bardo, Feiticeiro, Mago","Você cria uma nuvem nauseante que obscurece a visão e incapacita quem não resistir.",area="Esfera de 6 m de raio",save="Constituição; falha impede a criatura de realizar ações enquanto estiver na nuvem",rules="A nuvem se espalha ao redor de um ponto escolhido. Uma criatura que comece seu turno na área deve realizar o teste de resistência; em uma falha, passa o turno cambaleando e vomitando, sem conseguir realizar ações. Criaturas que não precisam respirar ou são imunes a veneno têm sucesso automático."),
        s("5e-pequena-cabana","Pequena Cabana",3,"Evocação","1 minuto (ritual)","Pessoal","V, S, M (uma pequena conta de cristal)","8 horas","Bardo, Mago","Uma cúpula imóvel de força protege você e seus companheiros durante um descanso.",area="Hemisfério de 3 m de raio",rules="A cúpula acomoda até nove criaturas de tamanho Médio ou menor. O interior permanece seco e confortável. Criaturas e objetos que estavam dentro quando a magia foi conjurada podem atravessar a barreira livremente; os demais não podem entrar. Magias e ataques não atravessam a cúpula. A magia termina se você sair da área."),
        s("5e-idiomas","Idiomas",3,"Adivinhação","1 ação","Toque","V, M (um pequeno modelo de zigurate)","1 hora","Bardo, Clérigo, Bruxo, Mago","Você concede a uma criatura a capacidade de compreender idiomas falados.",rules="O alvo compreende o significado literal de qualquer idioma falado que ouvir. Além disso, qualquer criatura que conheça pelo menos um idioma e possa ouvir o alvo entende o que ele diz."),
        s("5e-confusao","Confusão",4,"Encantamento","1 ação","27 m","V, S, M (três cascas de noz)","Concentração, até 1 minuto","Bardo, Druida, Feiticeiro, Mago","Você distorce a percepção das criaturas em uma área, tornando suas ações imprevisíveis.",area="Esfera de 3 m de raio",save="Sabedoria; sucesso evita o efeito",rules="Criaturas na área fazem o teste de resistência quando a magia surge ou quando começam seu turno nela. Em uma falha, não podem realizar Reações e rolam 1d10 no início de cada turno para determinar seu comportamento, podendo permanecer imóveis, mover-se aleatoriamente ou atacar uma criatura ao alcance."),
        s("5e-geas","Missão",5,"Encantamento","1 minuto","18 m","V","30 dias","Bardo, Clérigo, Druida, Paladino, Mago","Você impõe uma ordem mágica a uma criatura que possa ouvir e compreender você.",save="Sabedoria; sucesso encerra a magia",damage="5d10 de dano psíquico (no máximo uma vez por dia)",rules="Em uma falha, a criatura fica Enfeitiçada por você e deve cumprir uma ordem específica. Se agir diretamente contra ela, sofre 5d10 de dano psíquico, no máximo uma vez por dia. A ordem não pode exigir uma ação suicida evidente. A magia pode ser encerrada por Remover Maldição, Restauração Maior ou Desejo."),
        s("5e-conhecimento-lendario","Conhecimento Lendário",5,"Adivinhação","10 minutos","Pessoal","V, S, M (incenso no valor de 250 PO e uma tira de marfim no valor de 50 PO)","Instantânea","Bardo, Clérigo, Mago","Você revela informações lendárias sobre uma pessoa, lugar ou objeto importante.",rules="Se o alvo tiver importância lendária, você aprende fatos significativos sobre ele. Quanto mais informações você já possuir, mais precisas e detalhadas serão as respostas. Se o alvo não tiver relevância lendária, a magia não revela informação útil."),
        s("5e-enganar","Despistar",5,"Ilusão","1 ação","Pessoal","S","Concentração, até 1 hora","Bardo, Mago","Você se torna invisível e cria uma cópia ilusória que pode agir à distância.",rules="Você fica Invisível e, ao mesmo tempo, uma cópia ilusória sua aparece onde você estava. Você pode ver e ouvir através dela e movê-la até o dobro do seu deslocamento usando uma ação. A cópia é intangível e não pode atacar nem interagir fisicamente."),
        s("5e-modificar-memoria","Modificar Memória",5,"Encantamento","1 ação","9 m","V, S","Concentração, até 1 minuto","Bardo, Mago","Você altera a lembrança de uma criatura que possa ver, escolhendo um acontecimento recente e modificando a forma como ela o recorda. A magia pode apagar detalhes, substituir partes da experiência ou criar uma interpretação diferente, mas não controla todas as memórias do alvo.",save="Sabedoria; sucesso impede a alteração",rules="Em uma falha, o alvo fica Enfeitiçado e Incapacitado enquanto você altera sua lembrança de um evento ocorrido nas últimas 24 horas, que tenha durado até 10 minutos. Você pode apagar, alterar ou criar uma lembrança coerente. A magia termina se o alvo sofrer dano ou se você não mantiver a concentração pelo tempo necessário."),
        s("5e-vinculo-telepatico","Ligação Telepática",5,"Adivinhação","1 ação (ritual)","9 m","V, S, M (cascas de ovos de duas espécies diferentes)","1 hora","Mago","Você estabelece uma ligação mental entre um grupo de criaturas voluntárias, permitindo que compartilhem pensamentos e mensagens sem falar. O vínculo facilita a coordenação à distância e permite que os participantes mantenham comunicação mesmo quando não conseguem se ouvir.",rules="Escolha até oito criaturas voluntárias dentro do alcance. Enquanto estiverem no mesmo plano de existência, podem comunicar-se telepaticamente entre si, independentemente da distância. A magia funciona mesmo que as criaturas não compartilhem um idioma, desde que cada uma tenha Inteligência 3 ou superior.")
    )
}


private fun nextSpellBatch10(edition: String): List<LibrarySpell> {
    val source = if (edition == "5.5e") "SRD 5.2.1 (2024), resumo mecânico em português" else "SRD 5.1 (2014), resumo mecânico em português"
    fun s(id:String,n:String,l:Int,school:String,time:String,range:String,comp:String,dur:String,classes:String,desc:String,
          area:String?=null,damage:String?=null,save:String?=null,attack:String?=null,rules:String?=null,up:String?=null)=LibrarySpell(
        id=id,name=n,level=l,school=school,castingTime=time,range=range,components=comp,duration=dur,classes=classes,
        description=desc,source=source,areaOfEffect=area,damageOrHealing=damage,savingThrow=save,attack=attack,mechanics=rules,higherLevels=up
    )
    return if (edition == "5.5e") listOf(
        s("55-riso-horrivel-tasha","Riso Horrível de Tasha",0,"Evocação","1 ação","9 m","V, S, M (uma tortinha e uma pena)","1 minuto","Bardo, Paladino, Bruxo, Mago","Uma criatura que você vê precisa resistir a uma explosão de riso mágico.",save="Sabedoria; falha: Caído e Incapacitado",rules="Em uma falha, o alvo fica Caído e Incapacitado pela duração, rindo compulsivamente se for capaz. No fim de cada turno e sempre que sofrer dano, repete o teste; tem Vantagem no teste provocado por dano. Em um sucesso, a magia termina. Por ser truque, não consome espaço de magia."),
        s("55-arrombar","Arrombar",2,"Transmutação","1 ação","18 m","V","Instantânea","Bardo, Feiticeiro, Mago","Você abre magicamente uma porta, caixa, corrente ou outro objeto trancado que possa ver.",rules="Um objeto mantido fechado por fechadura mundana, emperrado ou bloqueado é destrancado, desemperrado ou desbloqueado. Se possuir várias fechaduras, apenas uma é aberta. Tranca Arcana é suprimida por 10 minutos. Um estrondo audível a até 90 m emana do objeto."),
        s("55-toque-vampirico","Toque Vampírico",3,"Necromancia","1 ação","Pessoal","V, S","Concentração, até 1 minuto","Feiticeiro, Bruxo, Mago","Sua mão envolta em sombras drena a força vital de uma criatura ao alcance.",damage="3d6 de dano necrótico; você recupera metade do dano causado",attack="Ataque mágico corpo a corpo",rules="Ao acertar, você causa 3d6 de dano necrótico e recupera Pontos de Vida iguais à metade do dano necrótico causado. Até a magia terminar, você pode repetir o ataque como uma ação Mágica em seus turnos.",up="O dano aumenta em 1d6 para cada círculo do espaço acima do 3º."),
        s("55-olhar-maligno","Olhar Voraz",6,"Necromancia","1 ação","Pessoal","V, S","Concentração, até 1 minuto","Bardo, Feiticeiro, Bruxo, Mago","Seus olhos se tornam um vazio sombrio capaz de afligir criaturas que você observa.",save="Sabedoria; falha sofre o efeito escolhido",rules="Escolha uma criatura que possa ver a até 18 m. Escolha um efeito: Sono deixa o alvo Inconsciente; Pânico deixa o alvo Amedrontado e obriga-o a fugir; Náusea deixa o alvo Envenenado. Em cada turno, você pode usar uma ação Mágica para afetar outra criatura, mas não pode escolher novamente uma criatura que tenha resistido a esta conjuração."),
        s("55-transformar-em-pedra","Carne para Pedra",6,"Transmutação","1 ação","18 m","V, S, M (uma pena de cocatriz)","Concentração, até 1 minuto","Druida, Feiticeiro, Mago","Você tenta transformar o corpo de uma criatura em pedra, começando por endurecer sua carne e limitar seus movimentos. Se o efeito avançar sem ser interrompido, o alvo pode ficar completamente petrificado, tornando-se uma estátua até que a condição seja removida.",save="Constituição; falha restringe o alvo; três falhas adicionais o petrificam",rules="Em uma falha inicial, o alvo fica Contido e repete o teste no fim de cada turno. Três sucessos encerram a magia; três falhas o deixam Petrificado pela duração. Os resultados não precisam ser consecutivos. Se você mantiver a Concentração por toda a duração, a Petrificação permanece até ser encerrada por Restauração Maior ou magia semelhante. Em um sucesso inicial, o deslocamento do alvo é 0 até o início do seu próximo turno. Constructos têm sucesso automático."),
        s("55-labia","Loquacidade",8,"Encantamento","1 ação","Pessoal","V","1 hora","Bardo, Bruxo","Sua fala se torna sobrenaturalmente convincente e impossível de desmascarar por magia comum.",rules="Quando fizer um teste de Carisma, você pode substituir o resultado do d20 por 15. Além disso, qualquer magia que determine se você está dizendo a verdade indica que está falando a verdade."),
        s("55-sugestao-em-massa","Sugestão em Massa",6,"Encantamento","1 ação","18 m","V, M (língua de serpente)","24 horas","Bardo, Feiticeiro, Mago","Você apresenta uma instrução plausível a até doze criaturas que possam ouvir e compreender você.",area="Até 12 criaturas à sua escolha",save="Sabedoria; falha: Enfeitiçado e segue a sugestão",rules="Descreva uma atividade em até 25 palavras. A instrução deve parecer possível e não pode exigir dano evidente aos alvos ou aliados deles. Cada alvo que falhar fica Enfeitiçado e segue a ordem da melhor maneira possível, até completar a tarefa ou a magia terminar. O efeito acaba para um alvo se você ou seus aliados causarem dano a ele.",up="A duração aumenta para 10 dias com espaço de 7º círculo, 30 dias com 8º e 366 dias com 9º."),
        s("55-regeneracao","Regeneração",7,"Transmutação","1 minuto","Toque","V, S, M (uma roda de orações)","1 hora","Bardo, Clérigo, Druida","Você envolve uma criatura em energia restauradora que recompõe tecidos e recupera partes danificadas do corpo. A magia devolve vitalidade ao longo de sua duração e pode regenerar membros ou outras partes perdidas, oferecendo uma recuperação muito além de um simples tratamento de ferimentos.",damage="Cura 4d8 + 15 PV; depois recupera 1 PV no início de cada turno",rules="O alvo recupera 4d8 + 15 Pontos de Vida. Durante a duração, recupera 1 Ponto de Vida no início de cada turno. Partes do corpo decepadas voltam a crescer após 2 minutos."),
        s("55-polimorfia-verdadeira","Polimorfia Total",9,"Transmutação","1 ação","9 m","V, S, M (uma gota de mercúrio, goma-arábica e um fio de fumaça)","Concentração, até 1 hora","Bardo, Bruxo, Mago","Você transforma uma criatura ou objeto não mágico em outra forma.",save="Sabedoria; criatura involuntária evita a transformação em um sucesso",rules="Escolha uma criatura ou objeto não mágico visível. Uma criatura pode ser transformada em outra criatura ou objeto não mágico; um objeto pode ser transformado em criatura. A nova forma de criatura não pode ter ND superior ao ND ou nível do alvo. As estatísticas são substituídas pelas da nova forma, preservadas as exceções da magia. Se mantiver Concentração durante toda a hora, a transformação permanece até ser dissipada."),
        s("55-teletransporte","Teleporte",7,"Conjuração","1 ação","3 m","V","Instantânea","Bardo, Feiticeiro, Mago","Você e seus aliados são transportados instantaneamente para um destino conhecido no mesmo plano.",area="Você e até 8 criaturas voluntárias, ou um objeto Grande ou menor",rules="Escolha até oito criaturas voluntárias visíveis dentro do alcance, ou um único objeto visível que não esteja sendo carregado por uma criatura não voluntária. O destino deve ser conhecido e estar no mesmo plano. O Mestre rola 1d100 na tabela de Teletransporte; familiaridade com o destino determina se a chegada é precisa, desviada, em área semelhante ou sofre contratempo."),
        s("55-aparencia","Aparência",5,"Ilusão","1 ação","9 m","V, S","8 horas","Bardo, Feiticeiro, Mago","Você altera a aparência de várias criaturas à sua escolha dentro do alcance.",area="Criaturas visíveis à sua escolha em um raio de 9 m",save="Carisma; sucesso evita a ilusão",rules="Você pode dar a mesma aparência ou aparências diferentes aos alvos, alterando corpo e equipamento, sem mudar o arranjo básico dos membros. A ilusão não resiste a inspeção física. Uma criatura pode usar a ação Estudar e vencer um teste de Inteligência (Investigação) contra sua CD de magia para perceber o disfarce."),
        s("55-palavra-recordacao","Palavra de Recordação",6,"Conjuração","1 ação","1,5 m","V","Instantânea","Clérigo","Você transporta a si mesmo e companheiros voluntários para um santuário previamente designado.",area="Você e até 5 criaturas voluntárias a até 1,5 m",rules="Você e até cinco criaturas voluntárias próximas são transportados para o santuário que você designou ao conjurar esta magia anteriormente naquele local. Todos aparecem no espaço desocupado mais próximo do ponto escolhido. Sem um santuário previamente preparado, a magia não produz efeito.")
    ) else listOf(
        s("5e-riso-horrivel-tasha","Riso Histérico",1,"Encantamento","1 ação","9 m","V, S, M (pequenas tortas e uma pena)","Concentração, até 1 minuto","Bardo, Mago","Uma criatura que você vê é acometida por um riso incontrolável.",save="Sabedoria; falha: Caído e Incapacitado",rules="Em uma falha, o alvo fica Caído e Incapacitado, rindo compulsivamente se for capaz. No fim de cada turno e sempre que sofrer dano, repete o teste; tem Vantagem no teste provocado por dano. Em um sucesso, a magia termina. Criaturas com Inteligência 4 ou inferior não são afetadas."),
        s("5e-arrombar","Arrombar",2,"Transmutação","1 ação","18 m","V","Instantânea","Bardo, Feiticeiro, Mago","Você abre magicamente uma porta, caixa, corrente ou outro objeto trancado que possa ver.",rules="Um objeto mantido fechado por fechadura mundana, emperrado ou bloqueado é destrancado, desemperrado ou desbloqueado. Se possuir várias fechaduras, apenas uma é aberta. Tranca Arcana é suprimida por 10 minutos. Um estrondo audível a até 90 m emana do objeto."),
        s("5e-toque-vampirico","Toque Vampírico",3,"Necromancia","1 ação","Pessoal","V, S","Concentração, até 1 minuto","Bruxo, Mago","Sua mão envolta em sombras drena a força vital de uma criatura ao alcance.",damage="3d6 de dano necrótico; você recupera metade do dano causado",attack="Ataque mágico corpo a corpo",rules="Ao acertar, você causa 3d6 de dano necrótico e recupera Pontos de Vida iguais à metade do dano necrótico causado. Até a magia terminar, você pode repetir o ataque em seus turnos usando sua ação.",up="O dano aumenta em 1d6 para cada círculo do espaço acima do 3º."),
        s("5e-olhar-maligno","Olhar Voraz",6,"Necromancia","1 ação","Pessoal","V, S","Concentração, até 1 minuto","Bardo, Bruxo, Mago","Seus olhos se tornam um vazio sombrio capaz de afligir criaturas que você observa.",save="Sabedoria; falha sofre o efeito escolhido",rules="Escolha uma criatura que possa ver a até 18 m. Escolha um efeito: Sono deixa o alvo Inconsciente; Pânico deixa o alvo Amedrontado e obriga-o a fugir; Náusea deixa o alvo Envenenado. Em cada turno, você pode usar sua ação para afetar outra criatura, mas não pode escolher novamente uma criatura que tenha resistido a esta conjuração."),
        s("5e-transformar-em-pedra","Carne para Pedra",6,"Transmutação","1 ação","18 m","V, S, M (uma pitada de cal, água e terra)","Concentração, até 1 minuto","Druida, Feiticeiro, Mago","Você tenta transformar o corpo de uma criatura em pedra, começando por endurecer sua carne e limitar seus movimentos. Se o efeito avançar sem ser interrompido, o alvo pode ficar completamente petrificado, tornando-se uma estátua até que a condição seja removida.",save="Constituição; falha restringe o alvo; três falhas adicionais o petrificam",rules="Em uma falha inicial, o alvo fica Contido e repete o teste no fim de cada turno. Três sucessos encerram a magia; três falhas o deixam Petrificado pela duração. Os resultados não precisam ser consecutivos. Se você mantiver Concentração por toda a duração, a Petrificação permanece até ser encerrada por Restauração Maior ou magia semelhante."),
        s("5e-labia","Loquacidade",8,"Transmutação","1 ação","Pessoal","V","1 hora","Bardo","Sua fala se torna sobrenaturalmente convincente e impossível de desmascarar por magia comum.",rules="Quando fizer um teste de Carisma, você pode substituir o resultado do d20 por 15. Além disso, qualquer magia que determine se você está dizendo a verdade indica que está falando a verdade."),
        s("5e-sugestao-em-massa","Sugestão em Massa",6,"Encantamento","1 ação","18 m","V, M (língua de serpente)","24 horas","Bardo, Feiticeiro, Bruxo, Mago","Você apresenta uma instrução plausível a até doze criaturas que possam ouvir e compreender você.",area="Até 12 criaturas à sua escolha",save="Sabedoria; falha: Enfeitiçado e segue a sugestão",rules="Descreva uma atividade em até 25 palavras. A instrução deve parecer possível e não pode exigir dano evidente aos alvos ou aliados deles. Cada alvo que falhar fica Enfeitiçado e segue a ordem da melhor maneira possível, até completar a tarefa ou a magia terminar. O efeito acaba para um alvo se você ou seus aliados causarem dano a ele.",up="A duração aumenta para 10 dias com espaço de 7º círculo, 30 dias com 8º e 366 dias com 9º."),
        s("5e-regeneracao","Regeneração",7,"Transmutação","1 minuto","Toque","V, S, M (uma roda de orações)","1 hora","Bardo, Clérigo, Druida","Você envolve uma criatura em energia restauradora que recompõe tecidos e recupera partes danificadas do corpo. A magia devolve vitalidade ao longo de sua duração e pode regenerar membros ou outras partes perdidas, oferecendo uma recuperação muito além de um simples tratamento de ferimentos.",damage="Cura 4d8 + 15 PV; depois recupera 1 PV no início de cada turno",rules="O alvo recupera 4d8 + 15 Pontos de Vida. Durante a duração, recupera 1 Ponto de Vida no início de cada turno. Partes do corpo decepadas voltam a crescer após 2 minutos."),
        s("5e-polimorfia-verdadeira","Polimorfia Verdadeira",9,"Transmutação","1 ação","9 m","V, S, M (uma gota de mercúrio, goma-arábica e um fio de fumaça)","Concentração, até 1 hora","Bardo, Bruxo, Mago","Você transforma uma criatura ou objeto não mágico em outra forma.",save="Sabedoria; criatura involuntária evita a transformação em um sucesso",rules="Escolha uma criatura ou objeto não mágico visível. Uma criatura pode ser transformada em outra criatura ou objeto não mágico; um objeto pode ser transformado em criatura. A nova forma de criatura não pode ter ND superior ao ND ou nível do alvo. As estatísticas são substituídas pelas da nova forma, preservadas as exceções da magia. Se mantiver Concentração durante toda a hora, a transformação permanece até ser dissipada."),
        s("5e-teletransporte","Teletransporte",7,"Conjuração","1 ação","3 m","V","Instantânea","Bardo, Feiticeiro, Mago","Você e seus aliados são transportados instantaneamente para um destino conhecido no mesmo plano.",area="Você e até 8 criaturas voluntárias, ou um objeto Grande ou menor",rules="Escolha até oito criaturas voluntárias visíveis dentro do alcance, ou um único objeto visível que não esteja sendo carregado por uma criatura não voluntária. O destino deve ser conhecido e estar no mesmo plano. O Mestre rola 1d100 na tabela de Teletransporte; familiaridade com o destino determina se a chegada é precisa, desviada, em área semelhante ou sofre contratempo."),
        s("5e-aparencia","Aparência",5,"Ilusão","1 ação","9 m","V, S","8 horas","Bardo, Feiticeiro, Mago","Você altera a aparência de várias criaturas à sua escolha dentro do alcance.",area="Criaturas visíveis à sua escolha em um raio de 9 m",save="Carisma; sucesso evita a ilusão",rules="Você pode dar a mesma aparência ou aparências diferentes aos alvos, alterando corpo e equipamento, sem mudar o arranjo básico dos membros. A ilusão não resiste a inspeção física. Uma criatura que examine um alvo pode fazer um teste de Inteligência (Investigação) contra sua CD de magia para perceber o disfarce."),
        s("5e-palavra-recordacao","Palavra de Recordação",6,"Conjuração","1 ação","1,5 m","V","Instantânea","Clérigo","Você transporta a si mesmo e companheiros voluntários para um santuário previamente designado.",area="Você e até 5 criaturas voluntárias a até 1,5 m",rules="Você e até cinco criaturas voluntárias próximas são transportados para o santuário que você designou ao conjurar esta magia anteriormente naquele local. Todos aparecem no espaço desocupado mais próximo do ponto escolhido. Sem um santuário previamente preparado, a magia não produz efeito.")
    )
}


private fun nextSpellBatch11(edition: String): List<LibrarySpell> {
    val source = if (edition == "5.5e") "SRD 5.2.1 (2024), resumo mecânico em português" else "SRD 5.1 (2014), resumo mecânico em português"
    fun s(id:String,n:String,l:Int,school:String,time:String,range:String,comp:String,dur:String,classes:String,desc:String,
          area:String?=null,damage:String?=null,save:String?=null,attack:String?=null,rules:String?=null,up:String?=null)=LibrarySpell(
        id=id,name=n,level=l,school=school,castingTime=time,range=range,components=comp,duration=dur,classes=classes,
        description=desc,source=source,areaOfEffect=area,damageOrHealing=damage,savingThrow=save,attack=attack,mechanics=rules,higherLevels=up
    )
    return if (edition == "5.5e") listOf(
        s("55-favor-divino","Favor Divino",1,"Transmutação","1 ação bônus","Pessoal","V, S","1 minuto","Paladino","Energia radiante envolve suas armas e fortalece seus ataques.",damage="+1d4 de dano radiante adicional quando você acerta com um ataque de arma.",rules="Não exige Concentração na versão de 2024."),
        s("55-escrita-ilusoria","Escrita Ilusória",1,"Ilusão","1 minuto (ritual)","Toque","S, M (tinta no valor mínimo de 10 PO, consumida)","10 dias","Bardo, Bruxo, Mago","Você imbui um texto com uma ilusão que altera sua aparência e o significado percebido.",rules="Você e as criaturas escolhidas leem o texto normalmente. Para as demais, ele parece indecifrável ou transmite uma mensagem falsa escolhida por você. Uma criatura com Visão da Verdade consegue ler a mensagem oculta. Dissipar Magia encerra o efeito."),
        s("55-cativar","Cativar",2,"Encantamento","1 ação","18 m","V, S","Concentração, até 1 minuto","Bardo, Bruxo","Você profere palavras capazes de distrair criaturas que consegue ver no alcance.",area="Criaturas escolhidas que você possa ver a até 18 m.",save="Sabedoria; sucesso: a criatura não sofre o efeito.",rules="Em falha, a criatura sofre –10 em testes de Sabedoria (Percepção) e em Percepção Passiva pela duração. Criaturas com as quais você ou seus aliados estejam lutando são automaticamente bem-sucedidas no teste."),
        s("55-mesclar-pedra","Mesclar-se às Rochas",3,"Transmutação","1 ação (ritual)","Toque","V, S","8 horas","Clérigo, Druida, Patrulheiro","Você e o equipamento que carrega se fundem a uma superfície ou objeto de pedra grande o bastante para conter seu corpo.",rules="Enquanto fundido, você não pode ver o exterior e tem Desvantagem em testes de Sabedoria (Percepção) para ouvir o que ocorre fora. Pode conjurar magias em si mesmo. Usa 1,5 m de deslocamento para sair pelo ponto de entrada. Se a pedra sofrer destruição parcial ou mudar de forma a ponto de não comportar você, é expelido e sofre 6d6 de dano de Força; se for totalmente destruída ou transmutada, sofre 50 de dano de Força e fica Caído."),
        s("55-montaria-fantasmagorica","Montaria Fantasmagórica",3,"Ilusão","1 minuto (ritual)","9 m","V, S","1 hora","Mago","Uma criatura Grande, quase real e semelhante a um cavalo aparece em um espaço desocupado no chão.",rules="Você escolhe sua aparência; ela surge com sela, freio e rédeas. Uma criatura escolhida pode montá-la. Usa as estatísticas de um Cavalo de Montaria, mas tem deslocamento de 30 m e viaja 21 km por hora. Quando a magia termina, a montaria desaparece gradualmente e o cavaleiro tem 1 minuto para desmontar. A magia termina antes se ela sofrer qualquer dano."),
        s("55-palavra-curativa-massa","Palavra Curativa em Massa",3,"Abjuração","1 ação bônus","18 m","V","Instantânea","Bardo, Clérigo","Você pronuncia palavras restauradoras que alcançam várias criaturas feridas.",damage="Cada alvo recupera 2d4 + seu modificador de habilidade de conjuração em pontos de vida.",rules="Escolha até seis criaturas que você possa ver dentro do alcance.",up="+1d4 de cura por nível do espaço acima do 3º."),
        s("55-dissipar-bem-mal","Dissipar o Bem e o Mal",5,"Abjuração","1 ação","Pessoal","V, S, M (prata e ferro em pó)","Concentração, até 1 minuto","Clérigo, Paladino","Uma energia protetora dificulta que criaturas extraplanares atinjam você.",rules="Celestiais, Elementais, Fadas, Corruptores e Mortos-vivos têm Desvantagem nas jogadas de ataque contra você. Como ação Mágica, encerre a magia para tocar uma criatura possuída ou Enfeitiçada ou Amedrontada por um desses tipos e remover o efeito; alternativamente, escolha uma criatura desses tipos a até 1,5 m para fazer um teste de Carisma. Em falha, ela retorna ao seu plano natal."),
        s("55-praga-insetos","Praga de Insetos",5,"Conjuração","1 ação","90 m","V, S, M (um gafanhoto)","Concentração, até 10 minutos","Clérigo, Druida, Feiticeiro","Um enxame de gafanhotos ocupa uma esfera e ataca as criaturas que nela permanecem.",area="Esfera de 6 m de raio; a área fica Levemente Obscurecida e é Terreno Difícil.",damage="4d10 de dano perfurante.",save="Constituição; sucesso: metade do dano.",rules="Cada criatura na área faz o teste quando o enxame aparece e quando entra nela pela primeira vez em um turno ou termina seu turno ali. Cada criatura faz esse teste no máximo uma vez por turno.",up="+1d10 de dano por nível do espaço acima do 5º."),
        s("55-visao-verdadeira","Visão da Verdade",6,"Adivinhação","1 ação","Toque","V, S, M (pó de cogumelo em pomada para os olhos no valor mínimo de 25 PO, consumido)","1 hora","Bardo, Clérigo, Feiticeiro, Bruxo, Mago","Uma criatura voluntária tocada passa a enxergar além das aparências.",area="Visão da Verdade em um raio de 36 m.",rules="O alvo recebe Visão da Verdade pela duração."),
        s("55-proibicao","Proibição",6,"Abjuração","10 minutos (ritual)","Toque","V, S, M (pó de rubi no valor mínimo de 1.000 PO)","24 horas","Clérigo","Você protege uma grande área contra viagens mágicas e pune tipos específicos de criaturas.",area="Até 3.720 m² de piso e 9 m de altura.",damage="5d10 de dano radiante ou necrótico, à sua escolha.",rules="Criaturas não podem se teleportar para dentro da área nem entrar por portais ou viagem planar. Ao conjurar, escolha um ou mais tipos entre Aberrações, Celestiais, Elementais, Fadas, Corruptores e Mortos-vivos. Uma criatura escolhida sofre o dano ao entrar pela primeira vez em um turno ou ao começar o turno na área. Você pode definir uma senha que evita o dano. Conjurá-la diariamente no mesmo local por 30 dias torna a proteção permanente até ser dissipada."),
        s("55-guardioes-protecao","Proteger Fortaleza",6,"Abjuração","1 hora","Toque","V, S, M (bastão de prata no valor mínimo de 10 PO)","24 horas","Bardo, Mago","Você instala uma rede de defesas mágicas em uma fortaleza ou edifício.",area="Até 232 m² de piso, com altura de até 6 m.",rules="Você escolhe criaturas imunes e pode definir uma senha. Corredores ficam cobertos por névoa pesada e podem confundir direções; portas são magicamente trancadas e até dez podem parecer paredes; escadas ficam cheias de teias. Escolha também um efeito adicional: Luzes Dançantes em quatro corredores, Boca Mágica em dois locais, Nuvem Fétida em dois locais, Lufada de Vento em um corredor ou Sugestão em um quadrado de 1,5 m. Os efeitos podem ser dissipados individualmente. Conjurada diariamente na mesma área por 365 dias, a magia dura até que todos os efeitos sejam dissipados."),
        s("55-aura-sagrada","Aura Sagrada",8,"Abjuração","1 ação","Pessoal","V, S, M (relicário no valor mínimo de 1.000 PO)","Concentração, até 1 minuto","Clérigo","Uma aura de luz divina protege criaturas escolhidas ao seu redor.",area="Emanação de 9 m centrada em você.",rules="Criaturas escolhidas na aura têm Vantagem em todos os testes de resistência; outras criaturas têm Desvantagem nas jogadas de ataque contra elas. Quando um Corruptor ou Morto-vivo acerta uma criatura protegida com ataque corpo a corpo, deve passar em um teste de Constituição ou fica Cego até o fim do próximo turno."),
        s("55-contingencia","Contingência",6,"Abjuração","10 minutos","Pessoal","V, S, M (estatueta de você adornada com gemas no valor mínimo de 1.500 PO)","10 dias","Mago","Você prepara uma magia para ser ativada automaticamente quando uma condição específica ocorrer.",rules="Escolha uma magia de até 5º círculo que você possa conjurar, com tempo de conjuração de uma ação e que possa ter você como alvo. Você conjura a magia escolhida como parte de Contingência e gasta os espaços de magia de ambas, mas a magia escolhida fica suspensa até o gatilho definido ocorrer. Ela afeta apenas você. Você só pode manter uma Contingência; conjurá-la novamente encerra a anterior. A magia termina se o componente material deixar de estar com você."),
        s("55-labirinto","Labirinto",8,"Conjuração","1 ação","18 m","V, S","Concentração, até 10 minutos","Mago","Você bane uma criatura visível para um semiplano labiríntico.",save="Teste de Inteligência (Investigação) CD 20, usando a ação Estudar; sucesso: escapa.",rules="O alvo permanece no labirinto até escapar ou a magia terminar. Quando a magia termina, reaparece no espaço de onde saiu ou no espaço desocupado mais próximo."),
        s("55-semiplano","Semiplano",8,"Conjuração","1 ação","18 m","S","1 hora","Feiticeiro, Bruxo, Mago","Você cria uma porta sombria em uma superfície sólida e plana que leva a um semiplano.",area="Sala extradimensional vazia de 3 m por 3 m por 3 m.",rules="A sala é feita de madeira ou pedra, à sua escolha. Quando a magia termina, a porta desaparece; objetos ficam no semiplano e criaturas podem escolher sair pela porta no instante em que ela some. Você pode criar um novo semiplano ou conectar a porta a um semiplano conhecido criado por você ou por outra criatura."),
        s("55-muralha-espinhos","Muralha de Espinhos",6,"Conjuração","1 ação","36 m","V, S, M (um punhado de espinhos)","Concentração, até 10 minutos","Druida","Você ergue uma muralha de vegetação retorcida coberta por espinhos afiados.",area="Parede de até 18 m de comprimento, 3 m de altura e 1,5 m de espessura, ou círculo de 6 m de diâmetro, 6 m de altura e 1,5 m de espessura.",damage="7d8 de dano perfurante quando surge e 7d8 de dano cortante ao atravessá-la ou terminar o turno nela.",save="Destreza; sucesso: metade do dano.",rules="A muralha bloqueia a linha de visão. Cada 30 cm percorridos através dela custa 1,2 m de deslocamento. Uma criatura faz o teste quando a muralha surge e na primeira vez em que entra nela ou termina o turno ali.",up="+1d8 para cada tipo de dano por nível do espaço acima do 6º."),
        s("55-cura-massa","Cura Completa em Massa",9,"Abjuração","1 ação","18 m","V, S","Instantânea","Clérigo","Uma torrente de energia restauradora alcança criaturas feridas que você consegue ver.",damage="Você distribui até 700 pontos de cura entre qualquer número de criaturas no alcance.",rules="As criaturas curadas também têm as condições Cego, Surdo e Envenenado removidas."),
        s("55-enfraquecer-intelecto","Enfraquecer Intelecto",8,"Encantamento","1 ação","45 m","V, S, M (um chaveiro sem chaves)","Instantânea","Bardo, Druida, Bruxo, Mago","Você atinge a mente de uma criatura visível com uma explosão de energia psíquica.",damage="10d12 de dano psíquico; metade em sucesso.",save="Inteligência; falha: sofre o dano total e não pode conjurar magias nem realizar a ação Mágica.",rules="Em falha, o alvo repete o teste ao fim de cada período de 30 dias, encerrando o efeito em sucesso. Restauração Maior ou Curar também encerram o efeito.")
    ) else listOf(
        s("5e-favor-divino","Auxílio Divino",1,"Evocação","1 ação bônus","Pessoal","V, S","Concentração, até 1 minuto","Paladino","Sua oração envolve suas armas em energia radiante, fazendo com que seus ataques carreguem poder sagrado. Enquanto a magia durar, seus golpes corpo a corpo causam dano adicional de natureza divina, tornando cada acerto mais perigoso contra criaturas vulneráveis à luz.",damage="+1d4 de dano radiante adicional quando você acerta com um ataque de arma.",rules="A magia exige Concentração na versão de 2014."),
        s("5e-escrita-ilusoria","Escrita Ilusória",1,"Ilusão","1 minuto (ritual)","Toque","S, M (tinta à base de chumbo no valor mínimo de 10 PO, consumida)","10 dias","Bardo, Bruxo, Mago","Você escreve em um material adequado e imbui o texto com uma ilusão duradoura.",rules="Você e as criaturas escolhidas leem o texto normalmente. Para as demais, ele parece indecifrável ou transmite uma mensagem falsa, em outra caligrafia e idioma que você conheça. Uma criatura com Visão da Verdade consegue ler a mensagem oculta. Dissipar Magia encerra a escrita ilusória."),
        s("5e-cativar","Cativar",2,"Encantamento","1 ação","18 m","V, S","1 minuto","Bardo, Bruxo","Você pronuncia palavras que distraem criaturas escolhidas que possam ver e ouvir você.",area="Criaturas escolhidas que você possa ver e que possam ouvir você, a até 18 m.",save="Sabedoria; criaturas imunes à condição Enfeitiçado são bem-sucedidas automaticamente.",rules="Em falha, o alvo tem Desvantagem em testes de Sabedoria (Percepção) para perceber qualquer criatura que não seja você. Se você ou seus aliados estiverem lutando contra uma criatura, ela tem Vantagem no teste. A magia termina para o alvo se ele deixar de ouvir você; termina para você se ficar Incapacitado ou não puder falar."),
        s("5e-mesclar-pedra","Mesclar-se às Rochas",3,"Transmutação","1 ação (ritual)","Toque","V, S","8 horas","Clérigo","Você e o equipamento que carrega se fundem a uma superfície ou objeto de pedra grande o bastante para conter seu corpo.",rules="Enquanto fundido, você não pode ver o exterior e tem Desvantagem em testes de Sabedoria (Percepção) para ouvir o que ocorre fora. Pode conjurar magias em si mesmo. Usa seu deslocamento para sair pelo ponto de entrada. Se a pedra sofrer destruição parcial ou mudar de forma a ponto de não comportar você, é expelido e sofre 6d6 de dano de concussão; se for totalmente destruída ou transmutada, sofre 50 de dano de concussão e cai Caído."),
        s("5e-montaria-fantasmagorica","Montaria Fantasmagórica",3,"Ilusão","1 minuto (ritual)","9 m","V, S","1 hora","Mago","Uma criatura Grande, quase real e semelhante a um cavalo aparece em um espaço desocupado no chão.",rules="Você escolhe sua aparência; ela surge com sela, freio e rédeas. Uma criatura escolhida pode montá-la. Usa as estatísticas de um Cavalo de Montaria, mas tem deslocamento de 30 m e viaja 16 km por hora ou 21 km em ritmo acelerado. Quando a magia termina, a montaria desaparece gradualmente e o cavaleiro tem 1 minuto para desmontar. Você pode encerrá-la com uma ação; ela também termina se sofrer qualquer dano."),
        s("5e-medo","Medo",3,"Ilusão","1 ação","Pessoal","V, S, M (uma pena branca ou o coração de uma galinha)","Concentração, até 1 minuto","Bardo, Feiticeiro, Bruxo, Mago","Você projeta a imagem fantasmagórica dos piores temores das criaturas à sua frente.",area="Cone de 9 m.",save="Sabedoria; falha: a criatura larga o que estiver segurando e fica Amedrontada.",rules="Enquanto Amedrontada por esta magia, a criatura usa a ação Disparada e se afasta pelo caminho mais seguro. Se terminar o turno sem linha de visão até você, pode repetir o teste de Sabedoria; em sucesso, a magia termina para ela."),
        s("5e-palavra-curativa-massa","Palavra Curativa em Massa",3,"Evocação","1 ação bônus","18 m","V","Instantânea","Clérigo","Você pronuncia palavras restauradoras que alcançam várias criaturas feridas.",damage="Cada alvo recupera 1d4 + seu modificador de habilidade de conjuração em pontos de vida.",rules="Escolha até seis criaturas que você possa ver dentro do alcance. Não afeta mortos-vivos nem constructos.",up="+1d4 de cura por nível do espaço acima do 3º."),
        s("5e-dissipar-bem-mal","Dissipar o Bem e o Mal",5,"Abjuração","1 ação","Pessoal","V, S, M (água benta ou prata e ferro em pó)","Concentração, até 1 minuto","Clérigo, Paladino","Uma energia protetora envolve você contra criaturas extraplanares.",rules="Celestiais, Elementais, Fadas, Corruptores e Mortos-vivos têm Desvantagem nas jogadas de ataque contra você. Como ação, toque uma criatura possuída, Enfeitiçada ou Amedrontada por um desses tipos para encerrar o efeito; ou faça um ataque mágico corpo a corpo contra uma criatura desses tipos. Em acerto, ela faz um teste de Carisma ou retorna ao plano natal."),
        s("5e-praga-insetos","Praga de Insetos",5,"Conjuração","1 ação","90 m","V, S, M (açúcar, grãos de cereal e gordura)","Concentração, até 10 minutos","Clérigo, Druida, Feiticeiro","Um enxame de gafanhotos mordedores preenche a área e ataca as criaturas nela.",area="Esfera de 6 m de raio; a área fica Levemente Obscurecida e é Terreno Difícil, contornando esquinas.",damage="4d10 de dano perfurante.",save="Constituição; sucesso: metade do dano.",rules="Cada criatura na área faz o teste quando o enxame aparece e quando entra nela pela primeira vez em um turno ou termina seu turno ali.",up="+1d10 de dano por nível do espaço acima do 5º."),
        s("5e-visao-verdadeira","Visão da Verdade",6,"Adivinhação","1 ação","Toque","V, S, M (pomada ocular no valor de 25 PO, consumida)","1 hora","Bardo, Clérigo, Feiticeiro, Bruxo, Mago","Uma criatura voluntária tocada passa a enxergar as coisas como realmente são.",area="Visão da Verdade em um raio de 36 m.",rules="O alvo percebe portas secretas ocultas por magia e enxerga no Plano Etéreo dentro do alcance."),
        s("5e-proibicao","Proibição",6,"Abjuração","10 minutos (ritual)","Toque","V, S, M (água benta, incenso raro e pó de rubi no valor mínimo de 1.000 PO)","24 horas","Clérigo","Você protege uma grande área contra viagens mágicas e pune tipos específicos de criaturas.",area="Até 3.720 m² de piso e 9 m de altura.",damage="5d10 de dano radiante ou necrótico, à sua escolha.",rules="Criaturas não podem se teleportar para dentro da área nem entrar por portais ou viagem planar. Ao conjurar, escolha um ou mais tipos entre Celestiais, Elementais, Fadas, Corruptores e Mortos-vivos. Uma criatura escolhida sofre o dano ao entrar pela primeira vez em um turno ou ao começar o turno na área. Você pode definir uma senha que evita o dano. Conjurá-la diariamente no mesmo local por 30 dias torna a proteção permanente até ser dissipada."),
        s("5e-guardioes-protecao","Proteger Fortaleza",6,"Abjuração","10 minutos","Toque","V, S, M (incenso, enxofre, óleo, barbante com nós, sangue de um umber hulk e bastão de prata no valor mínimo de 10 PO)","24 horas","Bardo, Mago","Você instala uma rede de defesas mágicas em uma fortaleza ou edifício.",area="Até 232 m² de piso, com altura de até 6 m.",rules="Você escolhe criaturas imunes e pode definir uma senha. Corredores ficam cobertos por névoa pesada e podem confundir direções; portas são magicamente trancadas e até dez podem parecer paredes; escadas ficam cheias de teias. Escolha também um efeito adicional: Luzes Dançantes em quatro corredores, Boca Mágica em dois locais, Nuvem Fétida em dois locais, Lufada de Vento constante em um corredor ou Sugestão em um quadrado de 1,5 m. Cada efeito pode ser dissipado individualmente. Conjurada diariamente na mesma área por um ano, a magia dura até ser dissipada."),
        s("5e-aura-sagrada","Aura Sagrada",8,"Abjuração","1 ação","Pessoal","V, S, M (relicário com relíquia sagrada no valor mínimo de 1.000 PO)","Concentração, até 1 minuto","Clérigo","Uma luz divina se espalha ao seu redor e protege criaturas escolhidas.",area="Raio de 9 m centrado em você.",rules="Criaturas escolhidas na área têm Vantagem em todos os testes de resistência e emitem penumbra em 1,5 m; outras criaturas têm Desvantagem nas jogadas de ataque contra elas. Quando um Corruptor ou Morto-vivo acerta uma criatura protegida com ataque corpo a corpo, deve passar em um teste de Constituição ou fica Cego até a magia terminar."),
        s("5e-contingencia","Contingência",6,"Evocação","10 minutos","Pessoal","V, S, M (estatueta de marfim de você adornada com gemas no valor mínimo de 1.500 PO)","10 dias","Mago","Você prepara uma magia para ser ativada automaticamente quando uma circunstância específica ocorrer.",rules="Escolha uma magia de até 5º círculo que você possa conjurar, com tempo de conjuração de uma ação e que possa ter você como alvo. Você conjura a magia escolhida como parte de Contingência e gasta os espaços de ambas, mas a magia escolhida fica suspensa até o gatilho definido ocorrer. Ela afeta apenas você. Você só pode manter uma Contingência; conjurá-la novamente encerra a anterior. A magia termina se o componente material deixar de estar com você."),
        s("5e-labirinto","Labirinto",8,"Conjuração","1 ação","18 m","V, S","Concentração, até 10 minutos","Mago","Você bane uma criatura visível para um semiplano labiríntico.",save="Teste de Inteligência CD 20 usando uma ação; sucesso: escapa. Minotauros e demônios goristro são bem-sucedidos automaticamente.",rules="O alvo permanece no labirinto até escapar ou a magia terminar. Quando a magia termina, reaparece no espaço de onde saiu ou no espaço desocupado mais próximo."),
        s("5e-semiplano","Semiplano",8,"Conjuração","1 ação","18 m","S","1 hora","Bruxo, Mago","Você cria uma porta sombria em uma superfície sólida e plana que leva a um semiplano.",area="Sala extradimensional vazia de 3 m por 3 m por 3 m.",rules="A sala é feita de madeira ou pedra. Quando a magia termina, a porta desaparece e criaturas e objetos que estiverem no interior ficam presos lá. Você pode criar um novo semiplano ou conectar a porta a um semiplano conhecido criado por você ou por outra criatura."),
        s("5e-muralha-espinhos","Muralha de Espinhos",6,"Conjuração","1 ação","36 m","V, S, M (um punhado de espinhos)","Concentração, até 10 minutos","Druida","Você ergue uma muralha de vegetação retorcida coberta por espinhos afiados.",area="Parede de até 18 m de comprimento, 3 m de altura e 1,5 m de espessura, ou círculo de 6 m de diâmetro, 6 m de altura e 1,5 m de espessura.",damage="7d8 de dano perfurante quando surge e 7d8 de dano cortante ao atravessá-la ou terminar o turno nela.",save="Destreza; sucesso: metade do dano.",rules="A muralha bloqueia a linha de visão. Cada 30 cm percorridos através dela custa 1,2 m de deslocamento. Uma criatura faz o teste quando a muralha surge e na primeira vez em que entra nela ou termina o turno ali.",up="+1d8 para cada tipo de dano por nível do espaço acima do 6º."),
        s("5e-cura-massa","Cura Completa em Massa",9,"Conjuração","1 ação","18 m","V, S","Instantânea","Clérigo","Uma torrente de energia restauradora alcança criaturas feridas que você consegue ver.",damage="Você distribui até 700 pontos de cura entre qualquer número de criaturas no alcance.",rules="As criaturas curadas também são curadas de todas as doenças e de quaisquer efeitos que as deixem Cegas ou Surdas. Não afeta mortos-vivos nem constructos.")
    )
}


private fun nextSpellBatch12(edition: String): List<LibrarySpell> {
    val source = if (edition == "5.5e") "SRD 5.2.1 (2024), resumo mecânico em português" else "SRD 5.1 (2014), resumo mecânico em português"
    fun s(id:String,n:String,l:Int,school:String,time:String,range:String,comp:String,dur:String,classes:String,desc:String,
          area:String?=null,damage:String?=null,save:String?=null,attack:String?=null,rules:String?=null,up:String?=null)=LibrarySpell(
        id=id,name=n,level=l,school=school,castingTime=time,range=range,components=comp,duration=dur,classes=classes,
        description=desc,source=source,areaOfEffect=area,damageOrHealing=damage,savingThrow=save,attack=attack,mechanics=rules,higherLevels=up
    )
    return if (edition == "5.5e") listOf(
        s("55-disco-flutuante","Disco Flutuante",1,"Conjuração","1 ação (ritual)","9 m","V, S, M (uma gota de mercúrio)","1 hora","Mago",
            "Você cria um disco horizontal de força que flutua próximo ao solo e acompanha seu deslocamento.",
            area="Disco de 90 cm de diâmetro, flutuando a 90 cm do chão.",
            rules="O disco sustenta até 227 kg. Se exceder o limite, a magia termina e tudo cai. Enquanto você estiver a até 6 m, ele fica imóvel; ao se afastar mais, segue você mantendo essa distância. Atravessa terreno irregular e escadas, mas não vence desníveis de 3 m ou mais. Se ficar a mais de 30 m de você, a magia termina."),
        s("55-boca-magica","Boca Encantada",2,"Ilusão","1 minuto (ritual)","9 m","V, S, M (pó de jade no valor mínimo de 10 PO, consumido)","Até ser dissipada","Bardo, Mago",
            "Você instala uma mensagem em um objeto, que será pronunciada quando uma condição escolhida acontecer.",
            rules="Escolha um objeto visível que não esteja sendo vestido ou carregado. A mensagem pode ter até 25 palavras e levar até 10 minutos para ser pronunciada. Defina um gatilho visual ou audível que ocorra a até 9 m do objeto. Quando acionado, uma boca mágica aparece e reproduz a mensagem com sua voz. Você decide se ela fala uma única vez ou repete sempre que o gatilho acontecer."),
        s("55-jarro-magico","Receptáculo Arcano",6,"Necromancia","1 minuto","Pessoal","V, S, M (gema, cristal ou relicário no valor mínimo de 500 PO)","Até ser dissipada","Mago",
            "Sua alma abandona o corpo e passa a habitar o recipiente usado como componente material.",
            save="Carisma; falha: a alma do alvo é aprisionada no recipiente e você possui o corpo.",
            rules="Seu corpo fica Inconsciente. Enquanto no recipiente, você percebe o entorno e pode projetar a alma a até 30 m, retornando ao corpo ou tentando possuir um Humanoide visível. Criaturas protegidas por Proteção contra o Bem e o Mal ou Círculo Mágico não podem ser possuídas. Ao possuir, seus PV, Dados de Vida, Força, Destreza, Constituição, deslocamento e sentidos são substituídos pelos do alvo; você mantém suas demais estatísticas. A alma do alvo fica Incapacitada no recipiente. Você pode usar uma ação Mágica para retornar ao recipiente se estiver a até 30 m. Se o corpo hospedeiro morrer, faça um teste de Carisma contra sua própria CD; em falha, você morre. Se o recipiente for destruído, sua alma retorna ao corpo somente se ele estiver vivo e a até 30 m; caso contrário, você morre."),
        s("55-bau-secreto","Arca Secreta",4,"Conjuração","1 ação","Toque","V, S, M (baú de 90 × 60 × 60 cm, valor mínimo 5.000 PO, e réplica Miúda de 50 PO ou mais)","Até ser dissipada","Mago",
            "Você esconde um baú e seu conteúdo em um espaço no Plano Etéreo, removendo-o temporariamente do mundo material. Enquanto estiver oculto, o recipiente permanece inacessível por meios comuns e pode ser convocado de volta por você conforme as condições da magia.",
            area="Baú com capacidade de 0,34 m³ de material não vivo.",
            rules="Toque o baú e sua réplica para enviá-lo ao Plano Etéreo. Enquanto estiver lá, você pode usar uma ação Mágica e tocar a réplica para trazer o baú a um espaço desocupado a até 1,5 m. Também pode enviá-lo de volta tocando ambos. Após 60 dias, há 5% de chance cumulativa ao fim de cada dia de a magia terminar. Ela também termina se for conjurada novamente ou se a réplica for destruída. Quando termina, o baú permanece no Plano Etéreo."),
        s("55-invocacao-instantanea","Invocação Instantânea",6,"Conjuração","1 minuto (ritual)","Toque","V, S, M (safira no valor mínimo de 1.000 PO)","Até ser dissipada","Mago",
            "Você marca um objeto e grava magicamente seu nome em uma safira para poder chamá-lo depois.",
            rules="O objeto deve pesar até 4,5 kg e ter dimensão máxima de 1,8 m. Depois, use uma ação Mágica para dizer seu nome e esmagar a safira; o objeto aparece em sua mão, independentemente da distância física ou planar. Se outra criatura estiver segurando ou carregando o objeto, ele não é transportado e você descobre quem é essa criatura e sua localização atual."),
        s("55-danca-irresistivel","Dança Irresistível de Otto",6,"Encantamento","1 ação","9 m","V","Concentração, até 1 minuto","Bardo, Mago",
            "Uma criatura visível precisa resistir à magia ou começa a dançar de modo cômico.",
            save="Sabedoria; sucesso: dança até o fim do próximo turno. Falha: fica Enfeitiçada e dança pela duração.",
            rules="Enquanto dança, a criatura usa todo o deslocamento para dançar sem sair do espaço, tem Desvantagem em testes de resistência de Destreza e jogadas de ataque; ataques contra ela têm Vantagem. Em cada turno, pode usar uma ação para tentar novamente o teste de Sabedoria e encerrar a magia em sucesso."),
        s("55-consagrar","Consagrar",5,"Abjuração","24 horas","Toque","V, S, M (incenso no valor mínimo de 1.000 PO, consumido)","Até ser dissipada","Clérigo",
            "Você imbui uma área com poder sagrado ou profano, protegendo-a contra determinados tipos de criatura.",
            area="Raio de até 18 m a partir do ponto tocado.",
            save="Sem teste para impedir a entrada de tipos escolhidos; os efeitos adicionais aplicam-se às categorias selecionadas.",
            rules="Escolha Aberrações, Celestiais, Elementais, Fadas, Corruptores ou Mortos-vivos. Criaturas dos tipos escolhidos não podem entrar voluntariamente e efeitos de possessão, Enfeitiçado ou Amedrontado causados por elas não funcionam na área. Vincule um efeito adicional: Coragem (não pode ficar Amedrontado), Escuridão, Luz do Dia, Repouso Pacífico (corpos não viram mortos-vivos), Interferência Extradimensional (sem teletransporte ou viagem planar), Medo, Resistência a um tipo de dano, Silêncio, Idiomas ou Vulnerabilidade a um tipo de dano."),
        s("55-coluna-chamas","Coluna de Chamas",5,"Evocação","1 ação","18 m","V, S, M (uma pitada de enxofre)","Instantânea","Clérigo",
            "Uma coluna vertical de fogo brilhante desce sobre o ponto escolhido.",
            area="Cilindro de 3 m de raio e 12 m de altura.",
            damage="5d6 de dano de fogo e 5d6 de dano radiante.",
            save="Destreza; sucesso: metade do dano.",
            rules="Todas as criaturas no cilindro fazem o teste de resistência.",
            up="+1d6 de dano de fogo e +1d6 de dano radiante por nível do espaço acima do 5º."),
        s("55-ressurreicao","Ressurreição",7,"Necromancia","1 hora","Toque","V, S, M (diamante no valor mínimo de 1.000 PO, consumido)","Instantânea","Bardo, Clérigo",
            "Você restaura a vida de uma criatura morta há no máximo um século, desde que ela não tenha morrido de velhice nem fosse Morto-vivo.",
            damage="O alvo retorna com todos os pontos de vida.",
            rules="A alma precisa estar livre e disposta a retornar. A magia neutraliza venenos que afetavam o alvo quando morreu, fecha feridas mortais e restaura partes do corpo que faltavam. O alvo sofre –4 em testes de D20; a penalidade diminui em 1 após cada Descanso Longo. Se estava morto há 365 dias ou mais, até você concluir um Descanso Longo não pode conjurar magias e tem Desvantagem em testes de D20."),
        s("55-reencarnacao","Reencarnação",5,"Necromancia","1 hora","Toque","V, S, M (óleos raros no valor mínimo de 1.000 PO, consumidos)","Instantânea","Druida",
            "Você cria um novo corpo para um Humanoide morto há no máximo 10 dias e chama sua alma para habitá-lo.",
            rules="Role 1d10 para determinar a espécie do novo corpo: 1 role novamente; 2 Draconato; 3 Anão; 4 Elfo; 5 Gnomo; 6 Golias; 7 Halfling; 8 Humano; 9 Orc; 10 Tiefling. O alvo faz as escolhas permitidas pela espécie e mantém as lembranças de sua vida anterior, mas troca os traços da espécie antiga pelos da nova."),
        s("55-sequestro","Refugiar",7,"Transmutação","1 ação","Toque","V, S, M (pó de gemas no valor mínimo de 5.000 PO, consumido)","Até ser dissipada","Mago",
            "Você oculta um objeto ou criatura voluntária, protegendo-o contra detecção mágica.",
            rules="O alvo recebe a condição Invisível e não pode ser escolhido como alvo de magias de Adivinhação, detectado por magia ou observado remotamente por meios mágicos. Se for uma criatura, fica Inconsciente em animação suspensa, não envelhece e não precisa de comida, água ou ar. Você define uma condição para encerrar a magia, que deve ocorrer ou ser visível a até 1,6 km do alvo. Qualquer dano também encerra o efeito."),
        s("55-simulacro","Simulacro",7,"Ilusão","12 horas","Toque","V, S, M (rubi em pó no valor mínimo de 1.500 PO, consumido)","Até ser dissipada","Mago",
            "Você cria uma duplicata ilusória de uma Besta ou Humanoide que esteja a até 3 m durante toda a conjuração.",
            rules="A duplicata é um Constructo com as estatísticas da criatura no momento da conjuração, mas tem metade do máximo de pontos de vida e não pode conjurar esta magia. É amigável a você e a criaturas escolhidas e obedece seus comandos. Não pode subir de nível nem realizar Descansos Curtos ou Longos. Para recuperar PV, precisa permanecer a até 1,5 m de você durante seu Descanso Longo, quando você gasta componentes no valor de 100 PO por PV recuperado. Ao chegar a 0 PV, vira neve e derrete. Se conjurar novamente, suas outras duplicatas criadas por esta magia são destruídas."),
        s("55-simbolo","Símbolo",7,"Abjuração","1 minuto","Toque","V, S, M (diamante em pó no valor mínimo de 1.000 PO, consumido)","Até ser dissipada ou acionada","Bardo, Clérigo, Druida, Mago",
            "Você grava um glifo nocivo em uma superfície ou dentro de um objeto que possa ser fechado.",
            area="Glifo com até 3 m de diâmetro; ao ser acionado, esfera de 18 m de raio.",
            damage="A opção Morte causa 10d10 de dano necrótico.",
            save="Morte: Constituição; Discórdia: Sabedoria; Medo: Sabedoria; Dor: Constituição; Sono: Sabedoria; Atordoamento: Sabedoria.",
            rules="Defina o gatilho e escolha um efeito: Morte (10d10 necrótico, metade em sucesso); Discórdia (discussões, sem comunicação significativa e Desvantagem em ataques e testes de habilidade); Medo (Amedrontado); Dor (Incapacitado); Sono (Inconsciente por 10 minutos, até sofrer dano ou ser sacudido); ou Atordoamento (Atordoado). O glifo se ilumina e afeta criaturas na esfera quando acionado, quando entram nela pela primeira vez em um turno ou quando terminam o turno nela. Uma criatura só é afetada uma vez por turno."),
        s("55-miragem-arcana","Miragem Arcana",7,"Ilusão","10 minutos","À vista","V, S","10 dias","Bardo, Druida, Mago",
            "Você faz o terreno de uma vasta área parecer, soar, cheirar e até parecer ao tato outro tipo de terreno.",
            area="Área quadrada de até 1,6 km de lado.",
            rules="Você pode alterar a aparência de estruturas ou acrescentá-las, mas não disfarça, oculta nem cria criaturas. A ilusão pode transformar terreno normal em Terreno Difícil ou o contrário. Objetos ilusórios removidos da área desaparecem. Visão da Verdade revela o terreno real, mas os demais elementos da ilusão continuam presentes e podem ser tocados."),
        s("55-estranheza","Encarnação Fantasmagórica",9,"Ilusão","1 ação","36 m","V, S","Concentração, até 1 minuto","Bruxo, Mago",
            "Você cria terrores ilusórios nas mentes das criaturas escolhidas em uma área.",
            area="Esfera de 9 m de raio.",
            damage="10d10 de dano psíquico inicial; 5d10 adicionais em falha nos testes posteriores.",
            save="Sabedoria; falha: 10d10 de dano psíquico e condição Amedrontado; sucesso: metade do dano, sem Amedrontado.",
            rules="Uma criatura Amedrontada repete o teste de Sabedoria ao fim de cada turno. Em falha, sofre 5d10 de dano psíquico; em sucesso, a magia termina para ela."),
        s("55-caminhar-vento","Caminhar no Vento",6,"Transmutação","1 minuto","9 m","V, S, M (uma vela)","8 horas","Druida",
            "Você e até dez criaturas voluntárias assumem formas gasosas semelhantes a nuvens.",
            area="Você e até dez criaturas voluntárias no alcance.",
            rules="Cada alvo recebe deslocamento de voo de 91 m e pode pairar, fica imune à condição Caído e tem Resistência a dano de concussão, perfurante e cortante. Só pode realizar Disparada ou uma ação Mágica para começar a voltar à forma normal; a transformação leva 1 minuto e deixa o alvo Atordoado durante esse período. Pode voltar à forma gasosa com outra ação Mágica e mais 1 minuto. Se a magia terminar durante o voo, o alvo desce 18 m por rodada durante 1 minuto e aterrissa com segurança."),
        s("55-tempestade-vinganca","Tempestade da Vingança",9,"Conjuração","1 ação","1,6 km","V, S","Concentração, até 1 minuto","Druida",
            "Uma nuvem de tempestade se forma sobre o ponto escolhido e desencadeia efeitos cada vez mais violentos.",
            area="Nuvem com raio de 91 m.",
            damage="Na chegada: 2d6 trovejante; rodada 2: 4d6 ácido; rodada 3: 10d6 elétrico; rodada 4: 2d6 concussão; rodadas 5 a 10: 1d6 frio por rodada.",
            save="Constituição na chegada; Destreza contra os relâmpagos; sucesso: metade do dano.",
            rules="Ao surgir, criaturas sob a nuvem fazem teste de Constituição ou sofrem 2d6 de dano trovejante e ficam Surdas pela duração. No início dos turnos seguintes: chuva ácida causa 4d6; seis relâmpagos atingem seis alvos diferentes, cada um com teste de Destreza contra 10d6 elétrico; granizo causa 2d6 de concussão; depois ventos e chuva congelante causam 1d6 de frio por turno, tornam a área Terreno Difícil e Pesadamente Obscurecida e impedem ataques à distância com armas.")
    ) else listOf(
        s("5e-disco-flutuante","Disco Flutuante",1,"Conjuração","1 ação (ritual)","9 m","V, S, M (uma gota de mercúrio)","1 hora","Mago",
            "Você cria um disco horizontal de força que flutua próximo ao solo e acompanha seu deslocamento.",
            area="Disco de 90 cm de diâmetro, flutuando a 90 cm do chão.",
            rules="O disco sustenta até 227 kg. Se exceder o limite, a magia termina e tudo cai. Enquanto você estiver a até 6 m, ele fica imóvel; ao se afastar mais, segue você mantendo essa distância. Atravessa terreno irregular e escadas, mas não vence desníveis de 3 m ou mais. Se ficar a mais de 30 m de você, a magia termina."),
        s("5e-boca-magica","Boca Encantada",2,"Ilusão","1 minuto (ritual)","9 m","V, S, M (favo de mel e pó de jade no valor mínimo de 10 PO, consumidos)","Até ser dissipada","Bardo, Mago",
            "Você instala uma mensagem em um objeto, que será pronunciada quando uma condição escolhida acontecer.",
            rules="Escolha um objeto visível que não esteja sendo vestido ou carregado. A mensagem pode ter até 25 palavras e levar até 10 minutos para ser pronunciada. Defina um gatilho visual ou audível que ocorra a até 9 m do objeto. Quando acionado, uma boca mágica aparece e reproduz a mensagem com sua voz. Você decide se ela fala uma única vez ou repete sempre que o gatilho acontecer."),
        s("5e-jarro-magico","Recipiente Arcano",6,"Necromancia","1 minuto","Pessoal","V, S, M (gema, cristal, relicário ou recipiente ornamental no valor mínimo de 500 PO)","Até ser dissipada","Mago",
            "Sua alma abandona o corpo e passa a habitar o recipiente usado como componente material.",
            save="Carisma; falha: a alma do alvo é aprisionada no recipiente e você possui o corpo.",
            rules="Seu corpo entra em estado catatônico. Enquanto no recipiente, você percebe o entorno e pode projetar a alma a até 30 m, retornando ao corpo ou tentando possuir um Humanoide visível. Criaturas protegidas por Proteção contra o Bem e o Mal ou Círculo Mágico não podem ser possuídas. Em falha no teste de Carisma, você controla o corpo, mantém tendência e atributos de Inteligência, Sabedoria e Carisma, além de suas características de classe; se o alvo tiver níveis de classe, você não pode usar as características dele. A alma do alvo fica presa no recipiente e não pode agir. Você pode usar uma ação para retornar ao recipiente se estiver a até 30 m. Se o corpo hospedeiro morrer, faça um teste de Carisma contra sua própria CD; em falha, você morre. Se o recipiente for destruído, sua alma retorna ao corpo somente se ele estiver vivo e a até 30 m; caso contrário, você morre."),
        s("5e-bau-secreto","Arca Secreta",4,"Conjuração","1 ação","Toque","V, S, M (baú de 90 × 60 × 60 cm, valor mínimo 5.000 PO, e réplica Miúda de 50 PO ou mais)","Instantânea","Mago",
            "Você esconde um baú e seu conteúdo em um espaço no Plano Etéreo, removendo-o temporariamente do mundo material. Enquanto estiver oculto, o recipiente permanece inacessível por meios comuns e pode ser convocado de volta por você conforme as condições da magia.",
            area="Baú com capacidade de 0,34 m³ de material não vivo.",
            rules="Toque o baú e sua réplica para enviá-lo ao Plano Etéreo. Enquanto estiver lá, você pode usar uma ação e tocar a réplica para trazer o baú a um espaço desocupado a até 1,5 m. Também pode enviá-lo de volta tocando ambos. Após 60 dias, há 5% de chance cumulativa por dia de a magia terminar. Ela também termina se for conjurada novamente, se a réplica for destruída ou se você decidir encerrá-la com uma ação. Se terminar enquanto o baú estiver no Plano Etéreo, ele é perdido para sempre."),
        s("5e-invocacao-instantanea","Invocação Instantânea",6,"Conjuração","1 minuto (ritual)","Toque","V, S, M (safira no valor mínimo de 1.000 PO)","Até ser dissipada","Mago",
            "Você marca um objeto e grava magicamente seu nome em uma safira para poder chamá-lo depois.",
            rules="O objeto deve pesar até 4,5 kg e ter dimensão máxima de 1,8 m. Depois, use uma ação para dizer seu nome e esmagar a safira; o objeto aparece em sua mão, independentemente da distância física ou planar. Se outra criatura estiver segurando ou carregando o objeto, ele não é transportado e você descobre quem é essa criatura e sua localização aproximada. Dissipar Magia aplicado à safira encerra o efeito."),
        s("5e-danca-irresistivel","Dança Irresistível de Otto",6,"Encantamento","1 ação","9 m","V","Concentração, até 1 minuto","Bardo, Mago",
            "Uma criatura visível começa a dançar de modo cômico e não consegue controlar seus movimentos.",
            rules="Criaturas imunes à condição Enfeitiçado são imunes. O alvo usa todo o deslocamento para dançar sem sair do espaço, tem Desvantagem em testes de resistência de Destreza e jogadas de ataque; ataques contra ele têm Vantagem. Pode usar uma ação para fazer um teste de Sabedoria e encerrar a magia em sucesso."),
        s("5e-consagrar","Consagrar",5,"Evocação","24 horas","Toque","V, S, M (ervas, óleos e incenso no valor mínimo de 1.000 PO, consumidos)","Até ser dissipada","Clérigo",
            "Você imbui uma área com poder sagrado ou profano, protegendo-a contra determinados tipos de criatura.",
            area="Raio de até 18 m a partir do ponto tocado.",
            save="Carisma; sucesso: ignora o efeito adicional até sair da área.",
            rules="Celestiais, Elementais, Fadas, Corruptores e Mortos-vivos não podem entrar, nem podem Enfeitiçar, Amedrontar ou possuir criaturas dentro da área. Você pode excluir tipos dessa proibição. Escolha também um efeito adicional: Coragem (não pode ficar Amedrontado), Escuridão, Luz do Dia, Proteção ou Vulnerabilidade a um tipo de dano, Repouso Eterno (corpos não viram mortos-vivos), Interferência Extradimensional, Medo, Silêncio ou Idiomas. Uma criatura afetada faz o teste de Carisma ao entrar pela primeira vez em um turno ou começar o turno na área."),
        s("5e-coluna-chamas","Coluna de Chamas",5,"Evocação","1 ação","18 m","V, S, M (uma pitada de enxofre)","Instantânea","Clérigo",
            "Uma coluna vertical de fogo divino desce sobre o ponto escolhido.",
            area="Cilindro de 3 m de raio e 12 m de altura.",
            damage="4d6 de dano de fogo e 4d6 de dano radiante.",
            save="Destreza; sucesso: metade do dano.",
            rules="Todas as criaturas no cilindro fazem o teste de resistência.",
            up="Aumente o dano de fogo ou o dano radiante em 1d6 por nível do espaço acima do 5º."),
        s("5e-ressurreicao","Ressurreição",7,"Necromancia","1 hora","Toque","V, S, M (diamante no valor mínimo de 1.000 PO, consumido)","Instantânea","Bardo, Clérigo",
            "Você restaura a vida de uma criatura morta há no máximo um século, desde que ela não tenha morrido de velhice nem fosse Morto-vivo.",
            damage="O alvo retorna com todos os pontos de vida.",
            rules="A alma precisa estar livre e disposta a retornar. A magia neutraliza venenos e cura doenças normais que afetavam o alvo quando morreu, fecha feridas mortais e restaura partes do corpo que faltavam. O alvo sofre –4 em ataques, testes de resistência e testes de habilidade; a penalidade diminui em 1 após cada Descanso Longo. Se estava morto há um ano ou mais, até você concluir um Descanso Longo não pode conjurar magias e tem Desvantagem em ataques, testes de habilidade e testes de resistência."),
        s("5e-reencarnacao","Reencarnação",5,"Transmutação","1 hora","Toque","V, S, M (óleos e unguentos raros no valor mínimo de 1.000 PO, consumidos)","Instantânea","Druida",
            "Você cria um novo corpo adulto para um Humanoide morto há no máximo 10 dias e chama sua alma para habitá-lo.",
            rules="A alma precisa estar livre e disposta. O Mestre rola 1d100 para determinar a raça do novo corpo, ou escolhe uma. A criatura mantém lembranças e capacidades da vida anterior, mas troca sua raça e seus traços raciais pelos do novo corpo."),
        s("5e-sequestro","Isolamento",7,"Transmutação","1 ação","Toque","V, S, M (pó de diamante, esmeralda, rubi e safira no valor mínimo de 5.000 PO, consumido)","Até ser dissipada","Mago",
            "Você oculta um objeto ou criatura voluntária, protegendo-o contra detecção mágica.",
            rules="O alvo fica Invisível, não pode ser escolhido como alvo de magias de Adivinhação nem percebido por sensores de vidência. Se for uma criatura, entra em animação suspensa: o tempo não passa para ela e não envelhece. Você define uma condição para encerrar a magia, que deve ocorrer ou ser visível a até 1,6 km do alvo. Qualquer dano também encerra o efeito."),
        s("5e-simulacro","Simulacro",7,"Ilusão","12 horas","Toque","V, S, M (neve ou gelo para cópia em tamanho real, parte do corpo da criatura e rubi em pó no valor de 1.500 PO, consumido)","Até ser dissipada","Mago",
            "Você molda uma duplicata ilusória, parcialmente real, de uma Besta ou Humanoide presente durante toda a conjuração.",
            rules="A duplicata tem metade do máximo de pontos de vida, não possui equipamento e usa as demais estatísticas do original. É amigável a você e às criaturas escolhidas e obedece seus comandos. Não aprende, não sobe de nível e não recupera espaços de magia gastos. Pode ser reparada em laboratório alquímico, por 100 PO em ervas e minerais por PV recuperado. Ao chegar a 0 PV, vira neve e derrete. Conjurar novamente destrói suas duplicatas anteriores."),
        s("5e-simbolo","Símbolo",7,"Abjuração","1 minuto","Toque","V, S, M (mercúrio, fósforo, diamante e opala em pó no valor total mínimo de 1.000 PO, consumidos)","Até ser dissipada","Bardo, Clérigo, Mago",
            "Você grava um glifo nocivo em uma superfície ou dentro de um objeto que possa ser fechado.",
            area="Glifo com até 3 m de diâmetro; ao ser acionado, esfera de 18 m de raio.",
            damage="A opção Morte causa 10d10 de dano necrótico.",
            save="Morte: Constituição; Discórdia: Constituição; Medo: Sabedoria; Desespero: Carisma; Loucura: Inteligência; Dor: Constituição; Sono: Sabedoria; Atordoamento: Sabedoria.",
            rules="Defina o gatilho e escolha um efeito: Morte (10d10 necrótico, metade em sucesso); Discórdia (discussões, sem comunicação significativa e Desvantagem em ataques e testes de habilidade); Medo (Amedrontado e larga o que segura); Desespero (não pode atacar nem usar efeitos nocivos); Loucura (não pode agir, compreender fala ou ler, e fala sem sentido); Dor (Incapacitado); Sono (Inconsciente por 10 minutos, até sofrer dano ou ser sacudido); ou Atordoamento (Atordoado). O glifo se ilumina e afeta criaturas na esfera quando acionado, quando entram nela pela primeira vez em um turno ou quando terminam o turno nela."),
        s("5e-miragem-arcana","Miragem Arcana",7,"Ilusão","10 minutos","À vista","V, S","10 dias","Bardo, Druida, Mago",
            "Você faz o terreno de uma vasta área parecer, soar, cheirar e até parecer ao tato outro tipo de terreno.",
            area="Área quadrada de até 1,6 km de lado.",
            rules="Você pode alterar a aparência de estruturas ou acrescentá-las, mas não disfarça, oculta nem cria criaturas. A ilusão pode transformar terreno normal em Terreno Difícil ou o contrário. Objetos ilusórios removidos da área desaparecem. Visão da Verdade revela o terreno real, mas os demais elementos da ilusão continuam presentes e podem ser tocados."),
        s("5e-estranheza","Encarnação Fantasmagórica",9,"Ilusão","1 ação","36 m","V, S","Concentração, até 1 minuto","Bruxo, Mago",
            "Você cria terrores ilusórios nas mentes das criaturas escolhidas em uma área.",
            area="Esfera de 9 m de raio.",
            damage="4d10 de dano psíquico ao falhar nos testes repetidos.",
            save="Sabedoria; falha: condição Amedrontado. No início de cada turno da criatura, falha causa 4d10 de dano psíquico; sucesso encerra a magia para ela.",
            rules="Cada criatura escolhida faz um teste de Sabedoria. Em falha, fica Amedrontada pela duração e repete o teste no início de cada turno. Em sucesso posterior, a magia termina para ela."),
        s("5e-caminhar-vento","Caminhar no Vento",6,"Transmutação","1 minuto","9 m","V, S, M (fogo e água benta)","8 horas","Druida",
            "Você e até dez criaturas voluntárias assumem formas gasosas semelhantes a nuvens.",
            area="Você e até dez criaturas voluntárias no alcance.",
            rules="Cada alvo recebe deslocamento de voo de 91 m e Resistência a dano de armas não mágicas. Só pode realizar Disparada ou reverter à forma normal; a reversão leva 1 minuto e deixa o alvo Incapacitado e imóvel. Pode voltar à forma gasosa com outra transformação de 1 minuto. Se a magia terminar durante o voo, o alvo desce 18 m por rodada durante 1 minuto e aterrissa com segurança."),
        s("5e-tempestade-vinganca","Tempestade da Vingança",9,"Conjuração","1 ação","À vista","V, S","Concentração, até 1 minuto","Druida",
            "Uma nuvem de tempestade se forma sobre o ponto escolhido e desencadeia efeitos cada vez mais violentos.",
            area="Nuvem com raio de 110 m, até 1,5 km acima do solo.",
            damage="Na chegada: 2d6 trovejante; rodada 2: 1d6 ácido; rodada 3: 10d6 elétrico; rodada 4: 2d6 concussão; rodadas 5 a 10: 1d6 frio por rodada.",
            save="Constituição na chegada; Destreza contra os relâmpagos; sucesso: metade do dano.",
            rules="Ao surgir, criaturas sob a nuvem fazem teste de Constituição ou sofrem 2d6 de dano trovejante e ficam Surdas por 5 minutos. No seu segundo turno, chuva ácida causa 1d6; no terceiro, seis relâmpagos atingem seis alvos diferentes, cada um com teste de Destreza contra 10d6 elétrico; no quarto, granizo causa 2d6 de concussão. Nos turnos 5 a 10, ventos e chuva congelante causam 1d6 de frio por turno, tornam a área Terreno Difícil e Pesadamente Obscurecida e impedem ataques à distância com armas.")
    )
}


private fun nextSpellBatch13(edition: String): List<LibrarySpell> {
    val source = if (edition == "5.5e") "SRD 5.2.1 (2024), resumo mecânico em português" else "SRD 5.1 (2014), resumo mecânico em português"
    fun s(id:String,n:String,l:Int,school:String,time:String,range:String,comp:String,dur:String,classes:String,desc:String,
          area:String?=null,damage:String?=null,save:String?=null,attack:String?=null,rules:String?=null,up:String?=null)=LibrarySpell(
        id=id,name=n,level=l,school=school,castingTime=time,range=range,components=comp,duration=dur,classes=classes,
        description=desc,source=source,areaOfEffect=area,damageOrHealing=damage,savingThrow=save,attack=attack,mechanics=rules,higherLevels=up
    )
    return if (edition == "5.5e") listOf(
        s("55-embotamento","Embotamento",8,"Encantamento","1 ação","45 m","V, S, M (argola de chaves sem chaves)","Instantânea","Bardo, Druida, Bruxo, Mago","Você atinge a mente de uma criatura visível com uma explosão psíquica.",damage="10d12 psíquico; metade em sucesso.",save="Inteligência; falha: dano total e não pode conjurar magias nem realizar a ação Mágica.",rules="Em falha, repete o teste após 30 dias. Restauração Maior ou Curar encerram o efeito."),
        s("55-criar-mortos-vivos","Criar Mortos-Vivos",6,"Necromancia","1 minuto","3 m","V, S, M (ônix negro de 150 PO por cadáver)","Instantânea","Clérigo, Bruxo, Mago","Você anima até três cadáveres humanoides como Carniçais sob seu controle.",rules="Só pode ser conjurada à noite. Comande-os como ação bônus a até 36 m; obedecem por 24 horas. Repetir a magia antes do fim desse prazo mantém o controle.",up="Espaço de 7º: quatro Carniçais. 8º: cinco Carniçais ou dois Carniçais Grandes ou Aparições. 9º: seis Carniçais, três Carniçais Grandes ou Aparições, ou dois Múmias."),
        s("55-encontrar-caminho","Encontrar o Caminho",6,"Adivinhação","1 minuto","Pessoal","V, S, M (instrumentos de adivinhação de 100 PO)","Concentração, até 1 dia","Bardo, Clérigo, Druida","Você sente a rota física mais direta até um local que nomear.",rules="Você precisa conhecer o destino. A magia falha para destinos em outro plano, em movimento ou vagos. No mesmo plano, sabe distância e direção e sempre identifica o caminho mais direto."),
        s("55-barreira-laminas","Barreira de Lâminas",6,"Evocação","1 ação","27 m","V, S","Concentração, até 10 minutos","Clérigo","Você cria uma parede vertical de lâminas giratórias de energia mágica.",area="Parede de até 30 m de comprimento e 6 m de altura, ou anel de 18 m de diâmetro.",damage="6d10 cortante.",save="Destreza; metade em sucesso.",rules="A parede concede cobertura total. Uma criatura sofre dano ao entrar na área pela primeira vez no turno ou começar seu turno nela."),
        s("55-acalmar-emocoes","Acalmar Emoções",2,"Encantamento","1 ação","18 m","V, S","Concentração, até 1 minuto","Bardo, Clérigo","Você projeta uma influência tranquilizadora sobre as criaturas na área, reduzindo reações emocionais extremas. Pode suprimir temporariamente o medo ou o encantamento que já esteja afetando os alvos, ou fazê-los enxergar criaturas hostis com indiferença.",area="Esfera de 6 m de raio.",save="Carisma; o alvo pode escolher falhar.",rules="Em falha, suprima efeitos de Enfeitiçado ou Amedrontado, ou torne o alvo Indiferente a criaturas hostis. A indiferença termina se for atacado, sofrer dano de magia ou testemunhar um aliado sofrer dano. Efeitos suprimidos retornam se ainda durarem."),
        s("55-cone-frio","Cone de Frio",5,"Evocação","1 ação","Pessoal","V, S, M (pequeno cone de cristal ou vidro)","Instantânea","Feiticeiro, Mago","Você reúne frio sobrenatural nas mãos e o libera em uma explosão cônica diante de si. O ar congela ao avançar, atingindo criaturas na trajetória com uma onda intensa de gelo e deixando o ambiente marcado pela queda brusca de temperatura.",area="Cone de 18 m.",damage="8d8 de frio.",save="Constituição; metade em sucesso.",rules="Uma criatura morta por esta magia vira uma estátua congelada até descongelar.",up="+1d8 por nível do espaço acima do 5º."),
        s("55-dominar-besta","Dominar Besta",4,"Encantamento","1 ação","18 m","V, S","Concentração, até 1 minuto","Druida, Feiticeiro","Você enfeitiça uma Besta e estabelece um elo telepático com ela. Enquanto o vínculo durar, pode transmitir comandos e influenciar seu comportamento, usando a ligação mental para orientar a criatura e coordenar suas ações a distância.",save="Sabedoria; Vantagem se você ou aliados estiverem lutando contra ela.",rules="Em falha, o alvo fica Enfeitiçado e obedece comandos telepáticos simples. Como ação, você assume controle preciso até o fim do próximo turno. Sempre que sofrer dano, repete o teste; em sucesso, a magia termina.",up="Com espaço de 9º círculo, a duração passa a Concentração, até 8 horas."),
        s("55-guardiao-fe","Guardião da Fé",4,"Conjuração","1 ação","9 m","V","8 horas","Clérigo","Um guardião espectral Grande surge em um espaço desocupado visível.",damage="20 radiante por ativação; máximo de 60.",rules="Inimigos que entrem a até 3 m dele pela primeira vez em um turno sofrem o dano. Após causar 60 de dano, o guardião desaparece."),
        s("55-ferir","Ferir",6,"Necromancia","1 ação","18 m","V, S","Instantânea","Clérigo","Você libera energia necrótica devastadora contra uma criatura visível.",damage="14d6 necrótico.",save="Constituição; metade em sucesso.",rules="Em falha, o máximo de PV do alvo também é reduzido por 1 hora em quantidade igual ao dano sofrido."),
        s("55-curar","Cura Completa",6,"Evocação","1 ação","18 m","V, S","Instantânea","Clérigo, Druida","Energia positiva atravessa uma criatura e restaura sua vitalidade.",damage="Restaura 70 PV.",rules="Também encerra Cegueira, Surdez e doenças. Não afeta Mortos-Vivos nem Constructos."),
        s("55-banquete-herois","Banquete de Heróis",6,"Conjuração","10 minutos","Pessoal","V, S, M (tigela incrustada de gemas no valor de 1.000 PO ou mais, consumida)","Instantânea","Bardo, Clérigo, Druida","Você conjura um banquete que aparece em um cubo desocupado de 3 m adjacente a você. Até doze criaturas podem participar; os benefícios começam após uma hora de consumo e duram 24 horas.",
            area="Cubo desocupado de 3 m adjacente a você.",
            damage="O máximo de PV de cada participante aumenta em 2d10, e ele recupera a mesma quantidade de PV.",
            rules="O banquete aparece em uma superfície dentro de um cubo desocupado de 3 m adjacente a você. Leva 1 hora para ser consumido e desaparece ao fim desse período; os benefícios só começam quando a hora termina. Até doze criaturas podem participar. Durante 24 horas, cada participante tem Resistência a dano de veneno e Imunidade às condições Amedrontado e Envenenado. Seu máximo de PV aumenta em 2d10 e ele recupera a mesma quantidade de PV."),
        s("55-aprisionamento","Aprisionamento",9,"Abjuração","1 minuto","9 m","V, S, M (representação do alvo e componentes específicos)","Até ser dissipada","Mago","Você cria uma prisão mágica para conter uma criatura visível.",save="Sabedoria; sucesso: a criatura resiste.",rules="Escolha Enterro, Correntes, Prisão Cercada, Contenção Mínima (aprisiona em uma gema) ou Sono (sono profundo). O alvo só escapa nas condições específicas do método ou por meios mágicos poderosos. Cada método exige componentes caros próprios."),
        s("55-nuvem-incendiaria", "Nuvem Incendiária", 8, "Conjuração", "1 ação", "45 m", "V, S", "Concentração, até 1 minuto", "Druida, Feiticeiro, Mago",
            "Uma nuvem de brasas e fumaça gira em uma esfera, obscurecendo fortemente a área e queimando as criaturas que permanecem nela.",
            area = "Esfera de 6 m de raio centrada em um ponto no alcance.",
            damage = "10d8 de dano de fogo; metade em sucesso.",
            save = "Destreza; metade do dano em sucesso.",
            rules = "A área fica Pesadamente Obscurecida. A nuvem dura até o fim da magia ou até ser dispersada por vento forte. Quando surge, cada criatura na esfera faz o teste de resistência; também faz o teste quando a esfera se move para o espaço dela, quando entra na esfera ou quando termina o turno nela. Cada criatura só faz esse teste uma vez por turno. No início de cada um dos seus turnos, a nuvem se move 3 m para longe de você em uma direção à sua escolha."),
        s("55-mansao-magnifica","Mansão Magnífica",7,"Conjuração","1 minuto","90 m","V, S, M (portal em miniatura de marfim, prata e ouro, 15 PO)","24 horas","Bardo, Mago","Você conjura uma morada extradimensional luxuosa com entrada em um ponto escolhido.",rules="Até 100 criaturas podem entrar por uma porta brilhante. A mansão contém mobiliário, comida e servos espectrais. Quando termina, os ocupantes são expelidos para espaços desocupados próximos à entrada."),
        s("55-mente-em-branco","Limpar a Mente",8,"Abjuração","1 ação","Toque","V, S","24 horas","Bardo, Mago","Você protege a mente de uma criatura contra invasões e leituras.",rules="O alvo fica imune a dano psíquico, efeitos que leiam pensamentos ou emoções, magias de Adivinhação e à condição Enfeitiçado. Sua localização não pode ser revelada por meios mágicos."),
        s("55-mover-terra","Mover Terra",6,"Transmutação","2 horas","36 m","V, S, M (lâmina de ferro e mistura de solos)","Concentração, até 2 horas","Druida, Feiticeiro, Mago","Você remodela terra, areia ou argila dentro da área escolhida, deslocando o material e alterando a forma do terreno. A magia pode abrir depressões, erguer elevações ou preparar uma região para construção, mas não manipula pedra sólida nem transforma o solo em outro material.",area="Área quadrada de até 12 m de lado e 12 m de profundidade.",rules="Eleve, abaixe ou desloque o terreno, criando fossos, colinas e valas. A alteração é lenta e não causa dano direto, mas pode prender criaturas ou alterar seu caminho.")
    ) else listOf(
        s("5e-cao-fiel","Cão Fiel de Mordenkainen",4,"Conjuração","1 ação","9 m","V, S, M (apito de prata, osso e linha)","8 horas","Mago","Você conjura um cão de guarda fantasmagórico em um espaço desocupado.",rules="O cão é invisível para todos exceto você, não pode ser atacado, late quando uma criatura Pequena ou maior se aproxima sem dizer a senha e enxerga criaturas invisíveis e etéreas. Intrusos a até 1,5 m são atacados; o ataque causa 4d8 perfurante. Não sai do local e desaparece se você se afastar mais de 30 m."),
        s("5e-fabricar","Fabricar",4,"Transmutação","10 minutos","36 m","V, S","Instantânea","Mago","Você transforma matéria-prima em produtos acabados do mesmo material.",rules="Cria um objeto Grande ou menor se houver matéria suficiente. Objetos de metal, pedra ou minerais não podem ser maiores que Médios. A qualidade depende da matéria-prima e da sua perícia; não cria criaturas nem itens mágicos."),
        s("5e-encontrar-caminho","Encontrar o Caminho",6,"Adivinhação","1 minuto (ritual)","Pessoal","V, S, M (instrumentos de adivinhação de 100 PO)","Concentração, até 1 dia","Bardo, Clérigo, Druida","Você sente a rota física mais direta até um local que nomear.",rules="Você precisa conhecer o destino. A magia falha para destinos em outro plano, em movimento ou vagos. No mesmo plano, sabe distância e direção e sempre identifica o caminho mais direto."),
        s("5e-esfera-congelante","Esfera Congelante",6,"Evocação","1 ação","90 m","V, S, M (pequena esfera de cristal)","Instantânea","Mago","Você cria um globo de frio intenso que pode ser lançado ou mantido sob controle antes de liberar sua energia. Quando a esfera explode, uma onda congelante se espalha a partir do ponto escolhido, atingindo criaturas e cobrindo superfícies com gelo.",area="Esfera de 18 m de raio.",damage="10d6 frio.",save="Constituição; metade em sucesso.",rules="Criatura reduzida a 0 PV fica congelada em gelo sólido. Também pode congelar uma superfície de água em cubo de até 9 m de lado.",up="+1d6 por nível do espaço acima do 6º."),
        s("5e-inseto-gigante","Inseto Gigante",4,"Transmutação","1 ação","9 m","V, S","Concentração, até 10 minutos","Druida","Você transforma pequenos insetos em versões gigantescas, alterando seu tamanho e capacidade física. As criaturas ampliadas podem servir como montarias, obstáculos ou combatentes improvisados, embora continuem sendo animais que precisam ser conduzidos e controlados.",rules="Transforme até dez centopeias, cinco aranhas, três vespas ou um escorpião. Eles obedecem comandos verbais e usam as estatísticas de insetos gigantes pela duração."),
        s("5e-guardiao-fe","Guardião da Fé",4,"Conjuração","1 ação","9 m","V","8 horas","Clérigo","Um guardião espectral Grande surge em um espaço desocupado visível.",damage="20 radiante por ativação; máximo de 60.",rules="Inimigos que entrem a até 3 m dele pela primeira vez em um turno sofrem o dano. Após causar 60 de dano, o guardião desaparece."),
        s("5e-ferir","Ferir",6,"Necromancia","1 ação","18 m","V, S","Instantânea","Clérigo","Você libera energia necrótica devastadora contra uma criatura visível.",damage="14d6 necrótico.",save="Constituição; metade em sucesso.",rules="Em falha, o máximo de PV do alvo também é reduzido por 1 hora em quantidade igual ao dano sofrido."),
        s("5e-curar-total","Cura Completa",6,"Evocação","1 ação","18 m","V, S","Instantânea","Clérigo, Druida","Energia positiva atravessa uma criatura e restaura sua vitalidade.",damage="Restaura 70 PV.",rules="Também encerra Cegueira, Surdez e doenças. Não afeta Mortos-Vivos nem Constructos."),
        s("5e-aprisionamento","Aprisionamento",9,"Abjuração","1 minuto","9 m","V, S, M (representação do alvo e componentes específicos)","Até ser dissipada","Mago","Você cria uma prisão mágica para conter uma criatura visível.",save="Sabedoria; sucesso: a criatura resiste.",rules="Escolha Enterro, Correntes, Prisão Cercada, Contenção Mínima (aprisiona em uma gema) ou Sono (sono profundo). O alvo só escapa nas condições específicas do método ou por meios mágicos poderosos. Cada método exige componentes caros próprios."),
        s("5e-mansao-magnifica","Mansão Magnífica",7,"Conjuração","1 minuto","90 m","V, S, M (portal em miniatura de marfim, prata e ouro, 15 PO)","24 horas","Bardo, Mago","Você conjura uma morada extradimensional luxuosa com entrada em um ponto escolhido.",rules="Até 100 criaturas podem entrar por uma porta brilhante. A mansão contém mobiliário, comida e servos espectrais. Quando termina, os ocupantes são expelidos para espaços desocupados próximos à entrada."),
        s("5e-mente-em-branco","Limpar a Mente",8,"Abjuração","1 ação","Toque","V, S","24 horas","Bardo, Mago","Você protege a mente de uma criatura contra invasões e leituras.",rules="O alvo fica imune a dano psíquico, efeitos que leiam pensamentos ou emoções, magias de Adivinhação e à condição Enfeitiçado. Sua localização não pode ser revelada por meios mágicos."),
        s("5e-mover-terra","Mover Terra",6,"Transmutação","2 horas","36 m","V, S, M (lâmina de ferro e mistura de solos)","Concentração, até 2 horas","Druida, Feiticeiro, Mago","Você remodela terra, areia ou argila dentro da área escolhida, deslocando o material e alterando a forma do terreno. A magia pode abrir depressões, erguer elevações ou preparar uma região para construção, mas não manipula pedra sólida nem transforma o solo em outro material.",area="Área quadrada de até 12 m de lado e 12 m de profundidade.",rules="Eleve, abaixe ou desloque o terreno, criando fossos, colinas e valas. A alteração é lenta e não causa dano direto, mas pode prender criaturas ou alterar seu caminho."),
        s("5e-assassino-fantasmagorico","Assassino Fantasmagórico",4,"Ilusão","1 ação","36 m","V, S","Concentração, até 1 minuto","Mago","Você cria uma ilusão aterrorizante nos sonhos de uma criatura visível.",damage="4d10 psíquico por turno.",save="Sabedoria; falha: Amedrontado e sofre dano; sucesso: encerra a magia.",rules="O alvo vê seus piores pesadelos. No início de cada turno, repete o teste; em falha, sofre dano psíquico. Em sucesso, a magia termina."),
        s("5e-ilusao-programada","Ilusão Programada",6,"Ilusão","1 ação","36 m","V, S, M (lã e pó de jade de 25 PO)","Até ser dissipada","Bardo, Mago","Você cria uma ilusão que será ativada por uma condição específica.",area="Cubo de até 9 m.",rules="A ilusão inclui sons, cheiros e temperatura, pode durar até 5 minutos e segue um roteiro predeterminado. Defina um gatilho visual ou audível. Interações físicas revelam a ilusão."),
        s("5e-projetar-imagem","Projetar Imagem",7,"Ilusão","1 ação","800 km","V, S, M (pequena réplica sua de materiais de 5 PO)","Concentração, até 1 dia","Bardo, Mago","Você cria uma cópia ilusória de si mesmo em qualquer lugar dentro do alcance.",rules="A imagem fala e age conforme suas instruções, mas não tem substância. Você pode ver e ouvir através dela e alternar seus sentidos. Ataques atravessam a imagem; ela desaparece se sofrer dano. Como ação, mova-a até o dobro do seu deslocamento."),
        s("5e-transporte-plantas","Teletransporte por Árvores",6,"Conjuração","1 ação","3 m","V, S","1 rodada","Druida","Você cria um elo mágico entre duas plantas Grandes ou maiores.",rules="Escolha uma planta no alcance e outra que tenha visto ou tocado, em qualquer distância no mesmo plano. Criaturas podem entrar por uma e sair pela outra usando 1,5 m de deslocamento. A passagem permanece até o início do seu próximo turno.")
    )
}


private fun nextSpellBatch14(edition: String): List<LibrarySpell> {
    val source = if (edition == "5.5e") "SRD 5.2.1 (2024), resumo mecânico em português" else "SRD 5.1 (2014), resumo mecânico em português"
    fun s(id:String,n:String,l:Int,school:String,time:String,range:String,comp:String,dur:String,classes:String,desc:String,
          area:String?=null,damage:String?=null,save:String?=null,attack:String?=null,rules:String?=null,up:String?=null)=LibrarySpell(
        id=id,name=n,level=l,school=school,castingTime=time,range=range,components=comp,duration=dur,classes=classes,
        description=desc,source=source,areaOfEffect=area,damageOrHealing=damage,savingThrow=save,attack=attack,mechanics=rules,higherLevels=up
    )
    return if (edition == "5.5e") listOf(
        s("55-alarme","Alarme",1,"Abjuração","1 minuto (ritual)","9 m","V, S, M (sino pequeno e fio de prata)","8 horas","Patrulheiro, Mago",
            "Você protege uma porta, janela ou área contra intrusos, recebendo um aviso quando alguém a atravessa.",
            area="Cubo de até 6 m de lado.",rules="Escolha um alarme audível ou mental e criaturas que não o ativarão. O alarme audível soa por 10 segundos e pode ser ouvido a até 18 m. O aviso mental chega se você estiver a até 1,6 km da área. A magia desperta você de um sono natural."),
        s("55-toque-arrepiante","Toque Necrótico",0,"Necromancia","1 ação","Toque","V, S","Instantânea","Feiticeiro, Bruxo, Mago",
            "Uma mão espectral atinge uma criatura, ferindo-a com energia necrótica.",
            damage="1d10 de dano necrótico.",attack="Ataque mágico corpo a corpo.",
            rules="Em um acerto, o alvo não pode recuperar pontos de vida até o fim do seu próximo turno e a mão espectral se agarra a ele até lá.",
            up="2d10 no nível 5, 3d10 no nível 11 e 4d10 no nível 17."),
        s("55-compreender-idiomas","Compreender Idiomas",1,"Adivinhação","1 ação ou ritual","Pessoal","V, S, M (fuligem e sal)","1 hora","Bardo, Feiticeiro, Bruxo, Mago",
            "Você compreende o significado literal de idiomas falados, sinalizados e escritos.",
            rules="Você entende qualquer idioma falado ou sinalizado que ouvir. Ao tocar a superfície onde está escrito, lê cerca de uma página por minuto. A magia não decifra códigos, símbolos mágicos nem mensagens secretas que não façam parte direta de um idioma."),
        s("55-criar-destruir-agua","Criar ou Destruir Água",1,"Transmutação","1 ação","9 m","V, S, M (uma gota de água e alguns grãos de areia)","Instantânea","Clérigo, Druida",
            "Você cria água limpa ou remove água de um recipiente ou área.",
            area="Recipiente ou cubo de até 3 m de lado.",
            rules="Cria até 38 litros de água em um recipiente aberto ou faz chover em um cubo de 3 m de lado, apagando chamas expostas. Alternativamente, destrói até 38 litros de água em um recipiente aberto ou dissipa neblina em um cubo de 3 m de lado."),
        s("55-curar-ferimentos","Curar Ferimentos",1,"Abjuração","1 ação","Toque","V, S","Instantânea","Bardo, Clérigo, Druida, Paladino, Patrulheiro",
            "Você canaliza energia restauradora através do toque e recompõe parte da vitalidade de uma criatura ferida. A magia fecha ferimentos e estabiliza o corpo por meio de cura mágica, sendo mais eficaz quando você consegue alcançar fisicamente o aliado que precisa de auxílio.",
            damage="Cura 2d8 + seu modificador de habilidade de conjuração em pontos de vida.",
            rules="A magia não tem efeito sobre Mortos-Vivos nem Constructos.",
            up="A cura aumenta em 2d8 para cada nível do espaço acima do 1º."),
        s("55-armadura-agathys","Armadura de Agathys",1,"Abjuração","1 ação","Pessoal","V, S, M (um copo de água)","1 hora","Bruxo",
            "Uma proteção mágica envolve você com frio espectral e energia retaliatória.",
            damage="5 de dano de frio ao agressor que acertar você com ataque corpo a corpo enquanto ainda tiver os PV temporários.",
            rules="Você recebe 5 pontos de vida temporários. Enquanto possuir qualquer um deles, uma criatura que acertar você com ataque corpo a corpo sofre 5 de dano de frio.",
            up="Os PV temporários e o dano de frio aumentam em 5 para cada nível do espaço acima do 1º."),
        s("55-armas-hadar","Armas de Hadar",1,"Conjuração","1 ação","Pessoal","V, S","Instantânea","Bruxo",
            "Tentáculos sombrios irrompem de você e atacam criaturas próximas.",
            area="Esfera de 3 m de raio centrada em você.",damage="2d6 de dano necrótico.",
            save="Força; metade do dano em sucesso.",
            rules="Em falha, além do dano, a criatura não pode realizar Reações até o início do próximo turno dela.",
            up="+1d6 de dano por nível do espaço acima do 1º.")
    ) else listOf(
        s("5e-clone","Clone",8,"Necromancia","1 hora","Toque","V, S, M (diamante de pelo menos 1.000 PO e recipiente selado de pelo menos 2.000 PO)","Instantânea","Mago",
            "Você cria uma duplicata inerte de uma criatura viva para receber sua alma quando ela morrer.",
            rules="O clone cresce e amadurece após 120 dias dentro do recipiente selado. Ele permanece inerte enquanto a criatura original viver. Quando a original morrer, sua alma pode transferir-se para o clone, desde que esteja livre e disposta; a nova forma desperta com os mesmos atributos, lembranças e personalidade, mas sem equipamento."),
        s("5e-controlar-clima","Controlar o Clima",8,"Transmutação","10 minutos","Pessoal (raio de 8 km)","V, S, M (incenso, terra e água)","Concentração, até 8 horas","Clérigo, Druida, Mago",
            "Você altera gradualmente as condições climáticas ao seu redor.",
            area="Cilindro de 8 km de raio centrado em você.",
            rules="Enquanto estiver ao ar livre, você modifica precipitação, temperatura e vento. Cada mudança leva 1d4 × 10 minutos para se completar. Quando a magia termina, o clima retorna gradualmente ao normal."),
        s("5e-previsao","Sexto Sentido",9,"Adivinhação","1 minuto","Toque","V, S, M (uma pena de beija-flor)","8 horas","Bardo, Druida, Bruxo, Mago",
            "Você concede a uma criatura uma percepção sobrenatural dos acontecimentos futuros.",
            rules="O alvo não pode ser Surpreendido e tem Vantagem em jogadas de ataque, testes de habilidade e testes de resistência. Outras criaturas têm Desvantagem nas jogadas de ataque contra o alvo durante a duração."),
        s("5e-muralha-gelo","Muralha de Gelo",6,"Evocação","1 ação","36 m","V, S, M (um pequeno fragmento de quartzo)","Concentração, até 10 minutos","Mago",
            "Você ergue uma barreira de gelo sólido em uma forma escolhida, criando uma defesa física que pode bloquear corredores, separar grupos ou moldar o terreno. A estrutura também pode ferir criaturas próximas quando surge ou quando tentam atravessar suas seções congeladas.",
            area="Parede de até dez painéis de 3 m × 3 m ou uma cúpula hemisférica de até 6 m de raio.",
            damage="10d6 de dano de frio ao surgir; 5d6 de dano de frio ao atravessar uma seção de gelo.",
            save="Destreza; metade do dano inicial em sucesso.",
            rules="Criaturas na área da parede quando ela surge fazem o teste de resistência. A parede bloqueia a passagem e pode ser destruída por dano; quando uma seção é rompida, o ar gélido causa dano a criaturas que tentem atravessá-la."),
        s("5e-muralha-prismatica","Muralha Prismática",9,"Abjuração","1 ação","18 m","V, S","10 minutos","Mago",
            "Uma parede opaca de luz multicolorida forma sete camadas protetoras.",
            area="Parede de até 27 m de comprimento, 9 m de altura e 2,5 cm de espessura, ou uma esfera de até 9 m de diâmetro.",
            rules="As sete camadas possuem cores e efeitos próprios. Cada camada exige um método específico para ser destruída, como dano de um tipo determinado ou uma magia apropriada. Criaturas que tentem atravessá-la sofrem os efeitos das camadas ainda existentes, que podem causar dano elemental, cegueira, petrificação ou banimento."),
        s("5e-palavra-divina","Palavra Divina",7,"Evocação","1 ação bônus","9 m","V","Instantânea","Clérigo",
            "Você profere uma palavra sagrada que afeta criaturas à sua escolha dentro do alcance.",
            area="Qualquer número de criaturas escolhidas no alcance.",save="Carisma; sucesso: a criatura não sofre os efeitos.",
            rules="Em falha, o efeito depende dos PV atuais: até 50, Surda por 1 minuto; até 40, também Amedrontada por 1 minuto; até 30, também Atordoada por 1 rodada; até 20, morre. Celestiais, Elementais, Fadas e Corruptores que falhem com 20 PV ou menos são enviados ao plano de origem em vez de morrer."),
        s("5e-explosao-solar","Explosão Solar",8,"Evocação","1 ação","45 m","V, S, M (fogo e um pedaço de pedra-do-sol)","Instantânea","Druida, Feiticeiro, Mago",
            "Você concentra energia solar em uma esfera de luz intensa e a faz explodir no ponto escolhido. O clarão irradia poder luminoso, fere criaturas na área e pode cegar temporariamente aqueles que não suportarem a intensidade da luz.",
            area="Esfera de 18 m de raio.",damage="12d6 de dano radiante.",
            save="Constituição; metade do dano em sucesso.",
            rules="Criaturas que falhem no teste também ficam Cegas por 1 minuto, podendo repetir o teste de resistência ao final de cada turno para encerrar a condição. A luz dissipa escuridão criada por magia na área."),
        s("5e-tsunami","Tsunami",8,"Conjuração","1 minuto","1,6 km","V, S","Concentração, até 6 rodadas","Druida",
            "Você ergue uma muralha colossal de água que avança pela região escolhida. A onda varre criaturas e obstáculos em seu caminho, altera o terreno e continua se deslocando enquanto a magia sustenta seu movimento, transformando o campo de batalha em uma área inundada.",
            area="Parede de até 90 m de comprimento, 90 m de altura e 15 m de espessura.",
            damage="6d10 de dano de concussão quando surge; 5d10 quando uma criatura é atingida pela parede em rodadas seguintes.",
            save="Força; metade do dano em sucesso.",
            rules="Quando surge, criaturas na área fazem o teste. A parede avança 15 m para longe de você no início de cada turno. Criaturas Enormes ou menores dentro dela ou em seu caminho repetem o teste, sofrendo dano e podendo ser arrastadas. Ao fim de cada rodada, sua altura diminui 15 m."),
        s("5e-conjurar-fada","Conjurar Feérico",6,"Conjuração","1 minuto","27 m","V, S","Concentração, até 1 hora","Druida, Bruxo",
            "Você invoca uma criatura feérica para lutar ao seu lado e cumprir suas instruções. A entidade surge em um espaço desocupado dentro do alcance e permanece enquanto a magia durar, oferecendo apoio sobrenatural e usando suas capacidades para auxiliar o grupo.",
            rules="A criatura surge em um espaço desocupado visível e obedece aos seus comandos verbais. O Mestre escolhe as estatísticas de uma criatura Feérica de ND 6 ou inferior. Se sua concentração terminar, a criatura não desaparece automaticamente e pode deixar de obedecer.",
            up="Ao usar um espaço de 7º, 8º ou 9º círculo, o ND máximo da criatura aumenta para 7, 8 ou 9, respectivamente.")
    )
}



private fun nextSpellBatch15(edition: String): List<LibrarySpell> {
    val source = if (edition == "5.5e") "SRD 5.2.1 (2024), resumo mecânico em português" else "SRD 5.1 (2014), resumo mecânico em português"
    fun s(id:String,n:String,l:Int,school:String,time:String,range:String,comp:String,dur:String,classes:String,desc:String,
          area:String?=null,damage:String?=null,save:String?=null,attack:String?=null,rules:String?=null,up:String?=null)=LibrarySpell(
        id=id,name=n,level=l,school=school,castingTime=time,range=range,components=comp,duration=dur,classes=classes,
        description=desc,source=source,areaOfEffect=area,damageOrHealing=damage,savingThrow=save,attack=attack,mechanics=rules,higherLevels=up
    )
    return if (edition == "5.5e") listOf(
        s("55-druidismo","Druidismo",0,"Transmutação","1 ação","9 m","V, S","Instantânea","Druida",
            "Você manifesta um pequeno sinal da natureza ou um efeito elemental inofensivo.",
            rules="Escolha um efeito: prever o clima das próximas 24 horas; fazer uma flor desabrochar, uma semente germinar ou uma folha brotar; criar um efeito sensorial inofensivo, como uma brisa, cheiro ou som natural; ou acender ou apagar uma vela, tocha ou pequena fogueira."),
        s("55-mao-magica","Mãos Mágicas",0,"Conjuração","1 ação","9 m","V, S","1 minuto","Bardo, Feiticeiro, Bruxo, Mago",
            "Uma mão espectral flutuante aparece em um ponto escolhido e manipula objetos à distância.",
            rules="A mão pode carregar até 4,5 kg, abrir recipientes destrancados, pegar ou guardar objetos e despejar líquidos. Ela não pode atacar, ativar itens mágicos nem carregar mais do que seu limite. Você pode movê-la até 9 m por turno."),
        s("55-ilusao-menor","Ilusão Menor",0,"Ilusão","1 ação","9 m","S, M (um pouco de lã)","1 minuto","Bardo, Feiticeiro, Bruxo, Mago",
            "Você cria um som ou uma imagem ilusória simples em um ponto dentro do alcance.",
            area="Imagem contida em um cubo de 1,5 m de lado; ou som audível a até 18 m.",
            rules="A imagem não produz som, cheiro, luz nem qualquer efeito sensorial. Uma criatura pode usar uma ação para examinar a ilusão e fazer Investigação contra sua CD de magia; em sucesso, percebe que ela é falsa. Interagir fisicamente com a imagem também revela a ilusão."),
        s("55-prestidigitacao","Prestidigitação Arcana",0,"Transmutação","1 ação","3 m","V, S","Até 1 hora","Bardo, Feiticeiro, Bruxo, Mago",
            "Você executa pequenos truques mágicos e efeitos sensoriais inofensivos.",
            rules="Crie um efeito sensorial breve, acenda ou apague uma chama pequena, limpe ou suje um objeto, aqueça ou resfrie material inanimado, produza uma marca ou símbolo por 1 hora ou crie um pequeno objeto não mágico que caiba na mão e desapareça no fim da duração. Você pode manter até três efeitos não instantâneos ativos ao mesmo tempo."),
        s("55-raio-gelo","Raio de Gelo",0,"Evocação","1 ação","18 m","V, S","Instantânea","Feiticeiro, Mago",
            "Você dispara um raio de frio contra uma criatura, envolvendo o alvo em energia congelante. O impacto causa dano e reduz sua velocidade, dificultando que avance, persiga aliados ou alcance uma posição favorável durante o combate.",
            damage="1d8 de dano de frio.",attack="Ataque mágico à distância.",
            rules="Em um acerto, a velocidade do alvo é reduzida em 3 m até o início do seu próximo turno.",
            up="2d8 no nível 5, 3d8 no nível 11 e 4d8 no nível 17."),
        s("55-toque-chocante","Toque Chocante",0,"Evocação","1 ação","Toque","V, S","Instantânea","Feiticeiro, Mago",
            "Você descarrega eletricidade da palma da mão contra uma criatura ao alcance do toque. O choque percorre o corpo do alvo e interfere em suas reações, dificultando que ele aproveite oportunidades para atacar ou se afastar imediatamente.",
            damage="1d8 de dano elétrico.",attack="Ataque mágico corpo a corpo.",
            rules="O alvo não pode realizar Reações até o início do próximo turno dele. Você tem Vantagem no ataque se o alvo estiver usando armadura de metal.",
            up="2d8 no nível 5, 3d8 no nível 11 e 4d8 no nível 17."),
        s("55-resistencia","Resistência",0,"Abjuração","1 ação","Toque","V, S, M (uma miniatura de capa)","Concentração, até 1 minuto","Clérigo, Druida",
            "Você envolve uma criatura em proteção mágica contra perigos repentinos.",
            rules="Uma vez antes do fim da magia, quando o alvo fizer um teste de resistência, ele pode rolar 1d4 e somar o resultado ao teste. A criatura decide usar o benefício depois de rolar o d20, mas antes de saber se teve sucesso ou falha."),
        s("55-jato-venenoso","Rajada de Veneno",0,"Necromancia","1 ação","9 m","V, S","Instantânea","Druida, Feiticeiro, Bruxo, Mago",
            "Você lança um jato de veneno concentrado contra uma criatura.",
            damage="1d12 de dano de veneno.",save="Constituição; sucesso: nenhum dano.",
            rules="O veneno não afeta criaturas que não precisem respirar.",
            up="2d12 no nível 5, 3d12 no nível 11 e 4d12 no nível 17."),
        s("55-luzes-dancantes","Luzes Dançantes",0,"Ilusão","1 ação","36 m","V, S, M (um pouco de fósforo)","Concentração, até 1 minuto","Bardo, Feiticeiro, Mago",
            "Você cria até quatro pontos luminosos que flutuam no ar e podem ser movidos conforme seus comandos. As luzes iluminam a região e podem ser organizadas para imitar uma criatura, distrair observadores ou marcar um caminho no escuro.",
            area="Até quatro luzes em uma área que caiba em um cubo de 9 m.",
            rules="As luzes podem parecer tochas, lanternas ou orbes brilhantes. Você também pode combiná-las em uma forma humanoide de tamanho Médio. Como ação bônus, mova as luzes até 18 m para um novo ponto dentro do alcance."),
        s("55-mensagem","Mensagem",0,"Transmutação","1 ação","36 m","V, S, M (um pequeno fio de cobre)","1 rodada","Bardo, Feiticeiro, Mago",
            "Você sussurra uma mensagem que apenas uma criatura escolhida pode ouvir.",
            rules="O alvo ouve a mensagem e pode responder imediatamente em um sussurro que só você escuta. A magia pode contornar obstáculos, mas é bloqueada por 30 cm de pedra, 2,5 cm de metal comum, uma fina folha de chumbo ou 90 cm de madeira."),
        s("55-consertar","Reparar",0,"Transmutação","1 minuto","Toque","V, S, M (duas pedras magnéticas)","Instantânea","Bardo, Clérigo, Druida, Feiticeiro, Mago",
            "Você toca um objeto e recompõe magicamente uma quebra ou rasgo pequeno em sua estrutura. A magia restaura a continuidade do material e é útil para reparar ferramentas, roupas, peças e outros itens danificados dentro dos limites do efeito.",
            rules="Repare uma única ruptura ou rasgo de até 30 cm em um objeto. A magia pode consertar um objeto mágico ou um constructo físico, mas não restaura funções mágicas perdidas e não pode reconstruir um objeto destruído em várias partes."),
        s("55-falar-animais","Falar com Animais",1,"Adivinhação","1 ação ou ritual","Pessoal","V, S","10 minutos","Bardo, Druida, Patrulheiro",
            "Você ganha a capacidade de compreender e se comunicar verbalmente com Bestas.",
            rules="Bestas podem compartilhar informações sobre lugares próximos e acontecimentos que tenham percebido nos últimos dias. A inteligência delas limita o que conseguem transmitir; a magia não as torna amigáveis nem obriga que cooperem.")
    ) else listOf(
        s("5e-criacao","Criação",5,"Ilusão","1 ação","9 m","V, S, M (um pequeno pedaço de matéria do mesmo tipo do material criado)","Especial","Mago",
            "Você transforma sombras em objetos não vivos feitos de matéria vegetal ou mineral.",
            rules="Crie até 1,5 m³ de material vegetal ou 30 cm³ de material mineral. O objeto deve aparecer em um espaço desocupado e não pode ser usado como criatura, alimento nutritivo ou item mágico. A duração depende do material: matéria vegetal dura 1 dia; pedra ou cristal, 12 horas; metais preciosos, 1 hora; gemas, 10 minutos; adamante ou mithral, 1 minuto. O material desaparece ao fim do prazo."),
        s("5e-conjurar-elementais-menores","Conjurar Elementais Menores",4,"Conjuração","1 ação","27 m","V, S, M (uma pequena quantidade de um dos elementos)","Concentração, até 1 minuto","Druida, Mago",
            "Você convoca elementais menores que surgem em um espaço desocupado dentro do alcance.",
            area="Cubo de 3 m de lado.",
            rules="Escolha ar, terra, fogo ou água. Role 2d4 para determinar a quantidade de elementais de ND 1/2 ou inferior, 1d4 para ND 1 ou convoque um elemental de ND 2 ou inferior. O Mestre escolhe as criaturas. Elas desaparecem quando chegam a 0 PV ou quando a magia termina e obedecem a seus comandos verbais."),
        s("5e-ressurreicao-verdadeira","Ressurreição Verdadeira",9,"Necromancia","1 hora","Toque","V, S, M (diamantes no valor mínimo de 25.000 PO, consumidos)","Instantânea","Clérigo, Druida",
            "Você restaura à vida uma criatura morta há no máximo 200 anos, desde que ela não tenha morrido de velhice.",
            damage="O alvo retorna com todos os pontos de vida.",
            rules="A alma precisa estar livre e disposta. A magia fecha ferimentos, neutraliza venenos, cura doenças e maldições não mágicas que afetavam a criatura ao morrer e restaura partes do corpo perdidas. Se não houver corpo, você pode criar um novo."),
        s("5e-santuario-privado","Santuário Particular",4,"Abjuração","10 minutos","36 m","V, S, M (folha fina de chumbo, vidro opaco, algodão ou tecido e pó de crisólita)","24 horas","Mago",
            "Você protege uma área contra espionagem mágica e determinadas formas de percepção.",
            area="Cubo de até 30 m de lado.",
            rules="Dentro da área, magias de Adivinhação não podem localizar criaturas ou objetos, sensores mágicos não podem surgir e criaturas não podem se comunicar telepaticamente com outras fora da área. Você pode bloquear som, visão, teleporte e viagem planar, além de impedir que criaturas entrem ou saiam por esses meios. Conjurações repetidas no mesmo local por um ano tornam o efeito permanente."),
        s("5e-druidismo","Druidismo",0,"Transmutação","1 ação","9 m","V, S","Instantânea","Druida",
            "Você manifesta pequenos sinais da natureza e efeitos elementais inofensivos.",
            rules="Preveja o clima das próximas 24 horas; faça uma flor desabrochar, uma semente germinar ou uma folha brotar; crie um efeito sensorial natural inofensivo; ou acenda ou apague uma vela, tocha ou pequena fogueira."),
        s("5e-poupar-moribundos","Poupar os Moribundos",0,"Necromancia","1 ação","Toque","V, S","Instantânea","Clérigo",
            "Você toca uma criatura viva com 0 pontos de vida e estabiliza seus ferimentos.",
            rules="O alvo fica Estável e não precisa mais realizar testes contra a morte, mas não recupera pontos de vida. A magia não afeta Mortos-Vivos nem Constructos.")
    )
}



private fun nextSpellBatch16(edition: String): List<LibrarySpell> {
    val source = if (edition == "5.5e") "SRD 5.2.1 (2024), resumo mecânico em português" else "SRD 5.1 (2014), resumo mecânico em português"
    fun s(id:String,n:String,l:Int,school:String,time:String,range:String,comp:String,dur:String,classes:String,desc:String,
          area:String?=null,damage:String?=null,save:String?=null,attack:String?=null,rules:String?=null,up:String?=null)=LibrarySpell(
        id=id,name=n,level=l,school=school,castingTime=time,range=range,components=comp,duration=dur,classes=classes,
        description=desc,source=source,areaOfEffect=area,damageOrHealing=damage,savingThrow=save,attack=attack,mechanics=rules,higherLevels=up
    )
    return if (edition == "5.5e") listOf(
        s("55-poupar-moribundos","Acudir os Moribundos",0,"Necromancia","1 ação","4,5 m","V, S","Instantânea","Clérigo, Druida",
            "Você toca uma criatura viva que está à beira da morte e estabiliza seu estado. A magia impede que ela continue se aproximando da morte por causa de seus ferimentos, oferecendo tempo para receber cuidados ou ser retirada de uma situação perigosa.",
            rules="Escolha uma criatura no alcance que tenha 0 PV e ainda esteja viva. Ela fica Estável, sem recuperar pontos de vida.",
            up="O alcance dobra nos níveis 5 (9 m), 11 (18 m) e 17 (36 m)."),
        s("55-taumaturgia","Taumaturgia",0,"Transmutação","1 ação","9 m","V","Até 1 minuto","Clérigo",
            "Você manifesta pequenos sinais de poder sobrenatural que alteram temporariamente sua voz, provocam tremores, abrem ou fecham objetos simples e produzem outros efeitos breves. A magia não foi feita para causar dano, mas para expressar presença, reforçar uma ameaça ou criar efeitos dramáticos.",
            rules="Escolha um efeito: sua voz ressoa até três vezes mais alto por 1 minuto; chamas tremulam, brilham, diminuem ou mudam de cor; o chão treme inofensivamente; você cria um som instantâneo em um ponto; uma porta ou janela destrancada se abre ou fecha; ou seus olhos mudam de aparência por 1 minuto. Você pode manter até três efeitos de 1 minuto ativos simultaneamente."),
        s("55-zombaria-viciosa","Zombaria Perversa",0,"Encantamento","1 ação","18 m","V","Instantânea","Bardo",
            "Você lança insultos encantados que ferem a mente de uma criatura.",
            damage="1d6 de dano psíquico.",
            save="Sabedoria; falha: sofre o dano e tem Desvantagem na próxima jogada de ataque antes do fim do próximo turno; sucesso: nenhum dano.",
            rules="A magia afeta uma criatura que você possa ver ou ouvir dentro do alcance.",
            up="O dano aumenta para 2d6 no nível 5, 3d6 no nível 11 e 4d6 no nível 17."),
        s("55-detectar-bem-mal","Detectar o Bem e o Mal",1,"Adivinhação","1 ação","Pessoal","V, S","Concentração, até 10 minutos","Clérigo, Paladino",
            "Você percebe a presença e a localização de criaturas sobrenaturais próximas.",
            area="Raio de 9 m centrado em você.",
            rules="Você sente a localização de Aberrações, Celestiais, Elementais, Fadas, Corruptores e Mortos-Vivos na área. Também percebe se a magia Consagrar está ativa no local e onde. A detecção é bloqueada por 30 cm de pedra, terra ou madeira, 2,5 cm de metal ou uma fina folha de chumbo."),
        s("55-retirada-expedita","Retirada Acelerada",1,"Transmutação","1 ação bônus","Pessoal","V, S","Concentração, até 10 minutos","Feiticeiro, Bruxo, Mago",
            "Você se move com velocidade sobrenatural para escapar do perigo.",
            rules="Até a magia terminar, você pode realizar a ação Disparada como uma ação bônus em cada um dos seus turnos."),
        s("55-vida-falsa","Vitalidade Vazia",1,"Necromancia","1 ação","Pessoal","V, S, M (uma pequena quantidade de álcool)","1 hora","Mago",
            "Você recebe uma reserva temporária de vitalidade alimentada por energia necrótica.",
            damage="Recebe 2d4 + 4 pontos de vida temporários.",
            rules="Os pontos de vida temporários permanecem até serem perdidos ou a magia terminar; não se acumulam com outros PV temporários.",
            up="Recebe 5 PV temporários adicionais por nível do espaço acima do 1º."),
        s("55-armadura-arcana","Armadura Arcana",1,"Abjuração","1 ação","Toque","V, S, M (um pedaço de couro curtido)","8 horas","Feiticeiro, Mago",
            "Uma força mágica envolve uma criatura voluntária que não esteja usando armadura.",
            rules="A CA base do alvo passa a ser 13 + o modificador de Destreza. A magia termina antecipadamente se o alvo vestir uma armadura."),
        s("55-escudo","Escudo",1,"Abjuração","1 reação, quando você é atingido por um ataque ou escolhido por Mísseis Mágicos","Pessoal","V, S","1 rodada","Feiticeiro, Mago",
            "Uma barreira invisível de força protege você contra ataques e projéteis mágicos.",
            rules="Você recebe +5 de bônus na CA, inclusive contra o ataque que acionou a reação, até o início do seu próximo turno. Durante a duração, você não sofre dano de Mísseis Mágicos."),
        s("55-imagem-silenciosa","Imagem Silenciosa",1,"Ilusão","1 ação","18 m","V, S, M (um pouco de lã)","Concentração, até 10 minutos","Bardo, Feiticeiro, Mago",
            "Você cria a imagem visual de um objeto, criatura ou fenômeno.",
            area="Cubo de até 4,5 m de lado.",
            rules="A imagem é puramente visual e não produz som, cheiro ou outros efeitos sensoriais. Com uma ação, você pode movê-la para outro ponto dentro do alcance e alterar sua aparência para que o movimento pareça natural. Interação física revela a ilusão; uma criatura também pode usar uma ação e um teste de Investigação contra sua CD de magia para discerni-la."),
        s("55-servo-invisivel","Servo Invisível",1,"Conjuração","1 ação ou ritual","18 m","V, S, M (um pedaço de barbante e madeira)","1 hora","Bardo, Bruxo, Mago",
            "Uma força invisível e sem mente surge para executar tarefas simples sob seu comando.",
            rules="O servo tem CA 10, 1 PV e Força 2; não pode atacar. Uma vez por turno, como ação bônus, você pode comandá-lo mentalmente a mover-se até 4,5 m e interagir com um objeto. Ele pode buscar, limpar, consertar, dobrar roupas, acender fogo, servir comida e executar tarefas semelhantes. Se for reduzido a 0 PV ou receber ordem para se afastar mais de 18 m de você, a magia termina."),
        s("55-localizar-animais-plantas","Localizar Animais ou Plantas",2,"Adivinhação","1 ação ou ritual","Pessoal","V, S, M (pelo de cão de caça)","Instantânea","Bardo, Druida, Patrulheiro",
            "Você sente a direção e a distância até o exemplar mais próximo de uma espécie escolhida.",
            rules="Descreva ou nomeie uma espécie específica de Besta, criatura Planta ou planta não mágica. Você descobre a direção e a distância até a criatura ou planta mais próxima desse tipo em um raio de 8 km, se houver alguma."),
        s("55-tempestade-granizo","Nevasca",3,"Conjuração","1 ação","45 m","V, S, M (um guarda-chuva em miniatura)","Concentração, até 1 minuto","Druida, Feiticeiro, Mago",
            "Granizo e chuva congelante tomam a área, obscurecendo a visão e derrubando criaturas.",
            area="Cilindro de 6 m de raio e 12 m de altura.",
            save="Destreza; falha: Caído e perde a Concentração.",
            rules="A área fica Pesadamente Obscurecida, o solo torna-se Terreno Difícil e chamas expostas se apagam. Uma criatura que entre na área pela primeira vez em um turno ou comece seu turno nela faz o teste de resistência; em falha, fica Caída e perde a Concentração."),
        s("55-guardioes-espirituais","Guardiões Espirituais",3,"Conjuração","1 ação","Pessoal","V, S, M (um pergaminho de oração)","Concentração, até 10 minutos","Clérigo",
            "Espíritos protetores giram ao seu redor e ferem criaturas hostis que se aproximam.",
            area="Emanação de 4,5 m centrada em você.",
            damage="3d8 radiante se você for Bom ou Neutro; 3d8 necrótico se for Mau.",
            save="Sabedoria; metade do dano em sucesso.",
            rules="Você pode designar criaturas que não serão afetadas. A velocidade das demais criaturas na área é reduzida à metade. Uma criatura faz o teste quando a emanação entra em seu espaço, quando entra nela ou quando termina o turno nela; cada criatura só faz esse teste uma vez por turno.",
            up="+1d8 de dano por nível do espaço acima do 3º."),
        s("55-moldar-pedra","Moldar Rochas",4,"Transmutação","1 ação","Toque","V, S, M (argila macia)","Instantânea","Clérigo, Druida, Mago",
            "Você remodela uma peça de pedra, alterando sua forma, criando aberturas ou transformando sua superfície. A magia permite trabalhar o material sem ferramentas comuns, sendo útil para abrir passagens, produzir objetos simples ou modificar estruturas de pedra existentes.",
            area="Objeto de pedra Médio ou menor, ou seção de pedra com até 1,5 m em cada dimensão.",
            rules="Você pode transformar uma rocha em arma, estátua ou cofre, abrir uma passagem em uma parede de até 1,5 m de espessura ou moldar uma porta para fechá-la. O objeto criado pode ter até duas dobradiças e um trinco, mas não pode conter detalhes mecânicos finos."),
        s("55-muralha-gelo","Muralha de Gelo",6,"Evocação","1 ação","36 m","V, S, M (um pequeno fragmento de quartzo)","Concentração, até 10 minutos","Mago",
            "Você ergue uma parede de gelo sólido que bloqueia a passagem e divide o campo de batalha. A estrutura pode servir como cobertura ou obstáculo, e sua superfície congelada pode ser escalada ou destruída conforme sua resistência e as condições do confronto.",
            area="Parede de até dez painéis contíguos de 3 m × 3 m; pode assumir a forma de uma cúpula ou esfera.",
            damage="10d6 de dano de frio quando surge; 5d6 de dano de frio quando uma seção se rompe.",
            save="Destreza; metade do dano inicial em sucesso.",
            rules="Criaturas no espaço da parede quando ela surge fazem o teste de resistência. A parede é sólida e pode ser destruída; uma seção rompida libera ar gélido que causa dano de frio a criaturas próximas."),
        s("55-santuario-privado","Santuário Particular de Mordenkainen",4,"Abjuração","10 minutos","36 m","V, S, M (uma fina folha de chumbo)","24 horas","Mago",
            "Você protege uma área contra espionagem, comunicação e deslocamento mágicos.",
            area="Cubo de 1,5 m a 30 m de lado.",
            rules="Ao conjurar, escolha quais proteções serão aplicadas: som não atravessa a barreira; a área parece escura e enevoada pelo lado de fora; sensores de Adivinhação não entram nem atravessam a barreira; criaturas na área não podem ser alvos de magias de Adivinhação; teletransporte não entra nem sai; ou viagem planar é bloqueada. Conjurar no mesmo local diariamente por 365 dias torna a proteção permanente.",
            up="O lado do cubo aumenta em 30 m por nível do espaço acima do 4º."),
        s("55-controlar-clima","Controlar o Clima",8,"Transmutação","10 minutos","Pessoal (raio de 8 km)","V, S, M (incenso aceso)","Concentração, até 8 horas","Clérigo, Druida, Mago",
            "Você assume o controle gradual das condições climáticas ao seu redor.",
            area="Raio de 8 km centrado em você.",
            rules="Você precisa estar ao ar livre para conjurar a magia e ela termina se entrar em um recinto fechado. Pode alterar precipitação, temperatura e vento, mudando cada condição um estágio por vez. Cada alteração leva 1d4 × 10 minutos para se completar; quando a magia termina, o clima retorna gradualmente ao normal."),
        s("55-palavra-divina","Palavra Sagrada",7,"Evocação","1 ação bônus","9 m","V","Instantânea","Clérigo",
            "Você pronuncia uma palavra sagrada que sobrecarrega criaturas escolhidas.",
            area="Qualquer número de criaturas escolhidas no alcance.",
            save="Carisma; sucesso: nenhum efeito.",
            rules="Em falha, um alvo com 41–50 PV fica Surdo por 1 minuto; com 31–40 PV, fica Cego e Surdo por 10 minutos; com 21–30 PV, fica Cego, Surdo e Atordoado por 1 hora; com 20 PV ou menos, morre. Celestiais, Elementais, Fadas e Corruptores que falhem são enviados ao plano de origem e não podem retornar por 24 horas, salvo por Desejo."),
        s("55-muralha-prismatica","Muralha Prismática",9,"Abjuração","1 ação","18 m","V, S","10 minutos","Bardo, Mago",
            "Uma parede opaca de luz multicolorida surge com sete camadas de proteção.",
            area="Parede de até 27 m de comprimento, 9 m de altura e 2,5 cm de espessura; alternativamente, globo de até 9 m de diâmetro.",
            damage="As cinco primeiras camadas causam 12d6 de dano, respectivamente fogo, ácido, elétrico, veneno e frio.",
            save="Destreza para as camadas coloridas de dano; Constituição e Sabedoria para os efeitos das demais camadas.",
            rules="As sete camadas são vermelha, laranja, amarela, verde, azul, anil e violeta. Cada uma exige uma condição específica para ser destruída. A camada anil pode restringir e petrificar; a violeta pode cegar e banir para outro plano. Criaturas que tentem atravessar são afetadas sucessivamente pelas camadas que ainda existirem."),
        s("55-conjurar-fada","Conjurar Feérico",6,"Conjuração","1 ação","18 m","V, S","Concentração, até 10 minutos","Druida",
            "Você invoca um espírito Médio do Reino das Fadas para atacar seus inimigos.",
            area="Espírito Médio em um espaço desocupado que você possa ver dentro do alcance.",
            damage="3d12 + seu modificador de habilidade de conjuração de dano psíquico.",
            attack="Ataque mágico corpo a corpo contra uma criatura a até 1,5 m do espírito.",
            rules="O espírito surge em um espaço desocupado que você possa ver. Ao aparecer, pode atacar uma criatura a até 1,5 m; em acerto, causa o dano e deixa o alvo Amedrontado até o início do seu próximo turno, com você e o espírito como fontes do medo. Nos turnos seguintes, como ação bônus, você pode teletransportá-lo até 9 m para um espaço desocupado visível e repetir o ataque.",
            up="+2d12 de dano por nível do espaço acima do 6º.")
    ) else emptyList()
}



private fun nextSpellBatch17(edition: String): List<LibrarySpell> {
    if (edition != "5.5e") return emptyList()
    val source = "SRD 5.2.1 (2024), resumo mecânico em português"
    fun s(id:String,n:String,l:Int,school:String,time:String,range:String,comp:String,dur:String,classes:String,desc:String,
          area:String?=null,damage:String?=null,save:String?=null,attack:String?=null,rules:String?=null,up:String?=null)=LibrarySpell(
        id=id,name=n,level=l,school=school,castingTime=time,range=range,components=comp,duration=dur,classes=classes,
        description=desc,source=source,areaOfEffect=area,damageOrHealing=damage,savingThrow=save,attack=attack,mechanics=rules,higherLevels=up
    )
    return listOf(
                s("55-conjurar-elemental","Conjurar Elemental",5,"Conjuração","1 ação","18 m","V, S","Concentração, até 10 minutos","Druida, Mago",
            "Você conjura um espírito Grande e intangível dos Planos Elementais em um espaço desocupado dentro do alcance. Escolha ar (Elétrico), terra (Trovejante), fogo (Fogo) ou água (Frio); o elemento determina o tipo de dano.",
            area="Espírito Grande em um espaço desocupado dentro do alcance.",
            damage="8d8 de dano do tipo escolhido; 4d8 em testes repetidos que falham.",
            save="Destreza; falha: dano total e condição Contido. Sucesso: não fica Contido e não sofre dano.",
            rules="Quando uma criatura que você possa ver entra no espaço do espírito ou começa o turno a até 1,5 m dele, você pode forçá-la a fazer o teste, desde que o espírito não esteja contendo outra criatura. Em falha, sofre 8d8 e fica Contida até a magia terminar. No início de cada um dos turnos da criatura Contida, ela repete o teste; em falha, sofre 4d8 adicionais, e em sucesso deixa de ficar Contida.",
            up="+2d8 de dano por nível do espaço acima do 5º."),
        s("55-conjurar-seres-floresta","Conjurar Seres da Floresta",4,"Conjuração","1 ação","Pessoal","V, S","Concentração, até 10 minutos","Druida, Patrulheiro",
            "Espíritos da natureza dançam ao seu redor em uma emanação protetora e ofensiva.",
            area="Emanação de 3 m centrada em você.",
            damage="5d8 de dano de força; metade em sucesso.",
            save="Sabedoria; falha: dano total. Sucesso: metade do dano.",
            rules="Quando a emanação entra no espaço de uma criatura que você possa ver, quando uma criatura visível entra nela ou termina o turno nela, você pode forçá-la a fazer o teste. Cada criatura só faz esse teste uma vez por turno. Enquanto a magia durar, você também pode realizar Desengajar como ação bônus.",
            up="+1d8 de dano por nível do espaço acima do 4º."),
        s("55-contagio","Contágio",5,"Necromancia","1 ação","Toque","V, S","7 dias","Clérigo, Druida",
            "Seu toque transmite uma doença mágica que começa a comprometer o corpo da criatura atingida. A enfermidade se manifesta por sintomas debilitantes e pode enfraquecer diferentes capacidades do alvo, tornando-o progressivamente mais vulnerável enquanto a magia se desenvolve.",
            damage="11d8 de dano necrótico.",
            save="Constituição; sucesso: nenhum dano e evita a condição Envenenado.",
            rules="Em falha, o alvo sofre o dano e fica Envenenado. Escolha um atributo ao conjurar; enquanto Envenenado, o alvo tem Desvantagem nos testes de resistência desse atributo. Ao fim de cada turno, repete o teste até obter três sucessos ou três falhas. Três sucessos encerram a magia; três falhas fazem a condição durar 7 dias. Efeitos que removeriam Envenenado exigem novo teste de Constituição ou não encerram a condição."),
        s("55-eterealidade","Eterealidade",7,"Conjuração","1 ação","Pessoal","V, S","Até 8 horas","Bardo, Clérigo, Feiticeiro, Bruxo, Mago",
            "Você atravessa para a Fronteira Etérea, onde o Plano Etéreo se sobrepõe ao seu plano atual.",
            rules="Você permanece na Fronteira Etérea pela duração e pode mover-se em qualquer direção; mover-se verticalmente custa o dobro do deslocamento. Você percebe o plano de origem em tons de cinza e não enxerga além de 18 m. Só pode afetar e ser afetado por criaturas, objetos e efeitos no Plano Etéreo. Ao terminar, retorna ao espaço correspondente; se estiver ocupado, surge no espaço desocupado mais próximo e sofre dano de força igual ao dobro da distância percorrida. A magia termina imediatamente se conjurada no Plano Etéreo ou em um plano que não faça fronteira com ele.",
            up="Para cada nível do espaço acima do 7º, escolha até três criaturas voluntárias adicionais, que devem estar a até 3 m de você ao conjurar."),
        s("55-esfera-congelante","Esfera Congelante de Otiluke",6,"Evocação","1 ação","90 m","V, S, M (pequena esfera de cristal)","Instantânea","Feiticeiro, Mago",
            "Um globo de frio extremo dispara até o ponto escolhido e explode em uma esfera congelante.",
            area="Esfera de 18 m de raio.",
            damage="10d6 de dano de frio.",
            save="Constituição; metade do dano em sucesso.",
            rules="Se atingir um corpo de água, congela uma camada de 15 cm em uma área quadrada de 9 m de lado por 1 minuto; criaturas nadando na superfície ficam Contidas no gelo e podem usar uma ação e Atletismo (Força) contra sua CD para se libertar. Você pode reter o globo ao concluir a conjuração; ele pode ser lançado ou arremessado com funda, explodindo ao atingir algo ou após 1 minuto.",
            up="+1d6 de dano por nível do espaço acima do 6º."),
        s("55-rajada-vento","Lufada de Vento",2,"Evocação","1 ação","Pessoal","V, S, M (uma semente de leguminosa)","Concentração, até 1 minuto","Druida, Patrulheiro, Feiticeiro, Mago",
            "Uma corrente de vento forte sopra de você em uma direção escolhida.",
            area="Linha de 18 m de comprimento e 3 m de largura.",
            save="Força; falha: empurrado 4,5 m para longe de você.",
            rules="Uma criatura na linha faz o teste quando a linha surge e novamente se terminar o turno nela. Mover-se em direção a você pela linha custa o dobro do deslocamento. O vento dispersa gases e vapores, apaga chamas desprotegidas e pode extinguir chamas protegidas; como ação bônus em turnos posteriores, você pode mudar a direção da linha."),
        s("55-raio-solar","Raio Solar",6,"Evocação","1 ação","Pessoal","V, S, M (lente de aumento)","Concentração, até 1 minuto","Clérigo, Druida, Feiticeiro, Mago",
            "Um feixe de luz solar irrompe de você em uma linha que queima e cega criaturas.",
            area="Linha de 18 m de comprimento e 1,5 m de largura.",
            damage="6d8 de dano radiante.",
            save="Constituição; falha: dano total e condição Cego até o início do seu próximo turno. Sucesso: metade do dano.",
            rules="Enquanto a magia durar, você pode usar uma ação Mágica para criar outra linha radiante. Um ponto de luz acima de você emite Luz Plena em um raio de 9 m e Penumbra por mais 9 m; essa luz é considerada luz solar."),
        s("55-telecinese", "Telecinese", 5, "Transmutação", "1 ação", "18 m", "V, S", "Concentração, até 10 minutos", "Feiticeiro, Mago",
            "Você move ou manipula criaturas e objetos à distância usando apenas a força do pensamento.",
            save = "Força para criaturas ou objetos vestidos/carregados.",
            rules = "Quando conjura a magia e, nos turnos seguintes, como Ação Mágica, escolha uma criatura ou objeto Enorme ou menor que possa ver no alcance. Pode afetar o mesmo alvo a cada rodada ou escolher outro; ao trocar de alvo, o efeito anterior termina. Criatura: o alvo faz um teste de resistência de Força; em falha, você o move até 9 m em qualquer direção dentro do alcance, ele fica Contido até o fim do seu próximo turno e, se for erguido no ar, permanece suspenso. Ele cai ao fim do seu próximo turno, a menos que você use esta opção nele novamente e ele falhe no teste. Objeto: um objeto não vestido nem carregado é movido automaticamente até 9 m. Se estiver vestido ou carregado, o portador faz um teste de Força; em falha, você puxa o objeto e o move até 9 m. Você também pode exercer controle preciso, como manipular uma ferramenta simples, abrir uma porta ou recipiente, guardar ou retirar um objeto de um recipiente aberto ou despejar o conteúdo de um frasco."),
        s("55-muralha-forca","Muralha de Força",5,"Evocação","1 ação","36 m","V, S, M (fragmento de vidro)","Concentração, até 10 minutos","Mago",
            "Uma parede invisível de força surge em uma orientação escolhida.",
            area="Domo ou esfera de até 3 m de raio, ou superfície plana com dez painéis contíguos de 3 m × 3 m.",
            rules="A parede tem 6 mm de espessura. Se surgir atravessando o espaço de uma criatura, ela é empurrada para um dos lados, à sua escolha. Nada atravessa fisicamente a parede; ela é imune a dano e não pode ser dissipada por Dissipar Magia. Desintegrar destrói a parede instantaneamente. Ela também se estende ao Plano Etéreo e bloqueia passagem etérea."),
        s("55-muralha-pedra", "Muralha de Pedra", 5, "Evocação", "1 ação", "36 m", "V, S, M (um cubo de granito)", "Concentração, até 10 minutos", "Druida, Feiticeiro, Mago",
            "Uma muralha não mágica de pedra sólida surge em um ponto escolhido no alcance, formada por painéis contíguos que podem ser moldados.",
            area = "Dez painéis contíguos de 3 m × 3 m e 15 cm de espessura; alternativamente, painéis de 3 m × 6 m com 7,5 cm de espessura.",
            save = "Destreza; se obtiver sucesso ao ficar completamente cercada, a criatura pode usar a Reação para se mover até seu deslocamento e sair do cerco.",
            rules = "Se a muralha cortar o espaço de uma criatura quando surgir, ela é empurrada para um dos lados, à sua escolha. Se uma criatura ficar cercada por todos os lados pela muralha ou pela muralha e outra superfície sólida, pode fazer o teste de Destreza; em sucesso, usa a Reação para se mover até seu deslocamento e deixar o cerco. A muralha pode ter qualquer forma, não precisa ser vertical nem repousar sobre uma fundação firme, mas deve fundir-se e ser sustentada solidamente por pedra existente; pode formar pontes ou rampas. Se criar um vão maior que 6 m, reduza pela metade o tamanho dos painéis para criar apoios. Você pode moldar ameias simples. Cada painel tem CA 15, 30 PV por 2,5 cm de espessura e Imunidade a dano venenoso e psíquico. Um painel reduzido a 0 PV é destruído e pode causar o colapso dos painéis conectados, a critério do Mestre. Se mantiver a Concentração durante toda a duração, a muralha torna-se permanente e não pode ser dissipada."),
        s("55-mudanca-plano","Transição Planar",7,"Conjuração","1 ação","Toque","V, S, M (haste metálica bifurcada de pelo menos 250 PO, sintonizada a um plano)","Instantânea","Clérigo, Druida, Feiticeiro, Bruxo, Mago",
            "Você e um grupo voluntário atravessam para outro plano de existência.",
            area="Você e até oito criaturas voluntárias que deem as mãos em círculo.",
            rules="Escolha um destino em outro plano em termos gerais; o Mestre determina o ponto exato de chegada. Alternativamente, se conhecer a sequência de símbolos de um Círculo de Teletransporte em outro plano, pode chegar a ele. Se o círculo não comportar todas as criaturas, elas aparecem nos espaços desocupados mais próximos."),
        s("55-criar-comida-agua","Criar Comida e Água",3,"Conjuração","1 ação","9 m","V, S","Instantânea","Clérigo, Paladino",
            "Você cria alimento nutritivo e água potável no chão ou em recipientes dentro do alcance.",
            damage="Cria 20 kg de comida e 114 litros de água fresca.",
            rules="A comida é sem sabor, mas nutritiva, e pode ter a aparência de qualquer alimento escolhido. A comida estraga após 24 horas se não for consumida; a água é limpa e própria para beber."),
        s("55-detectar-pensamentos","Detectar Pensamentos",2,"Adivinhação","1 ação","Pessoal","V, S, M (uma moeda de cobre)","Concentração, até 1 minuto","Bardo, Feiticeiro, Mago",
            "Você percebe a presença de mentes próximas e pode sondar os pensamentos de uma criatura.",
            area="Raio de 9 m centrado em você.",
            save="Sabedoria; sucesso ao sondar profundamente: a magia termina.",
            rules="Sentir Pensamentos: detecta a presença de criaturas que conheçam idiomas ou sejam telepáticas, sem ler seus pensamentos. Ler Pensamentos: escolha uma criatura visível ou detectada no raio e descubra o que ocupa sua mente no momento. Em uma ação Mágica posterior, você pode sondar mais fundo; a criatura faz teste de Sabedoria. Em falha, você descobre seu raciocínio, emoções e algo importante para ela; em sucesso, a magia termina. A magia é bloqueada por 30 cm de pedra, terra ou madeira, 2,5 cm de metal ou uma fina folha de chumbo."),
        s("55-polimorfia","Polimorfia",4,"Transmutação","1 ação","18 m","V, S, M (casulo de lagarta)","Concentração, até 1 hora","Bardo, Druida, Feiticeiro, Mago",
            "Você transforma uma criatura visível em uma Besta cuja categoria de desafio não ultrapasse a dela.",
            save="Sabedoria; sucesso: a criatura não é transformada.",
            rules="Em falha, o alvo assume a forma de uma Besta escolhida por você com ND igual ou inferior ao ND do alvo (ou ao nível, se não tiver ND). As estatísticas são substituídas pelo bloco da Besta, mas o alvo mantém alinhamento, personalidade, tipo de criatura, PV e Dados de Vida. Recebe PV temporários iguais aos PV da forma da Besta; se esses PV temporários chegarem a 0, a magia termina antecipadamente. O alvo não pode falar nem conjurar magias, e seu equipamento se funde à nova forma.")
    )
}



private fun nextSpellBatch18(edition: String): List<LibrarySpell> {
    if (edition != "5.5e") return emptyList()
    val source = "SRD 5.2.1 (2024), resumo mecânico em português"
    fun s(id:String,n:String,l:Int,school:String,time:String,range:String,comp:String,dur:String,classes:String,desc:String,
          area:String?=null,damage:String?=null,save:String?=null,attack:String?=null,rules:String?=null,up:String?=null)=LibrarySpell(
        id=id,name=n,level=l,school=school,castingTime=time,range=range,components=comp,duration=dur,classes=classes,
        description=desc,source=source,areaOfEffect=area,damageOrHealing=damage,savingThrow=save,attack=attack,mechanics=rules,higherLevels=up
    )
    return listOf(
                s("55-conjurar-elementais-menores","Conjurar Elementais Menores",4,"Conjuração","1 ação","Pessoal","V, S","Concentração, até 10 minutos","Druida, Mago",
            "Espíritos dos Planos Elementais circulam ao seu redor, fortalecendo todos os seus ataques contra inimigos próximos.",
            area="Emanação de 4,5 m centrada em você.",
            damage="+2d8 de dano ácido, frio, fogo ou elétrico em cada ataque que acerte uma criatura dentro da emanação.",
            rules="Escolha ácido, frio, fogo ou elétrico ao realizar cada ataque que acerte um alvo dentro da Emanação. O solo dentro da Emanação torna-se Terreno Difícil para seus inimigos.",
            up="+2d8 de dano adicional por nível do espaço acima do 4º."),
        s("55-adivinhacao","Adivinhação",4,"Adivinhação","1 ação ou ritual","Pessoal","V, S, M (incenso no valor mínimo de 25 PO, consumido)","Instantânea","Clérigo, Druida, Mago",
            "Você consulta uma divindade ou seus servos sobre um acontecimento futuro específico.",
            rules="Faça uma pergunta sobre um objetivo, evento ou atividade que ocorrerá nos próximos 7 dias. O Mestre responde com verdade, normalmente em uma frase curta ou rima enigmática. A resposta não considera circunstâncias que possam mudar, como a conjuração de outras magias. Cada conjuração adicional antes de concluir um Descanso Longo tem chance cumulativa de 25% de não receber resposta."),
        s("55-cao-fiel","Cão Fiel de Mordenkainen",4,"Conjuração","1 ação","9 m","V, S, M (apito de prata)","8 horas","Mago",
            "Você conjura um cão de guarda fantasmagórico em um espaço desocupado visível.",
            area="O cão alerta criaturas Pequenas ou maiores que se aproximem a até 9 m sem dizer a senha definida.",
            damage="4d8 de dano de força.",
            save="Destreza; falha: sofre 4d8 de dano de força.",
            rules="Somente você vê o cão; ele é intangível e invulnerável. Possui Visão Verdadeira a até 9 m. No início de cada um de seus turnos, tenta morder um inimigo a até 1,5 m. A magia termina após 8 horas ou se você e o cão ficarem separados por mais de 91 m. Em turnos posteriores, você pode usar uma ação Mágica para movê-lo até 9 m."),
        s("55-assassino-fantasmagorico","Assassino Fantasmagórico",4,"Ilusão","1 ação","36 m","V, S","Concentração, até 1 minuto","Bardo, Mago",
            "Você invade os pesadelos de uma criatura e cria a imagem de seus maiores medos, visível apenas para ela.",
            damage="4d10 de dano psíquico por falha no teste de resistência.",
            save="Sabedoria; falha: sofre 4d10 de dano psíquico e tem Desvantagem em testes de habilidade e jogadas de ataque pela duração. Sucesso: metade do dano e a magia termina.",
            rules="Ao final de cada turno do alvo, ele repete o teste de Sabedoria. Em falha, sofre novamente o dano psíquico; em sucesso, a magia termina.",
            up="+1d10 de dano por nível do espaço acima do 4º."),
        s("55-esguicho-prismatico","Rajada Prismática",7,"Evocação","1 ação","Pessoal","V, S","Instantânea","Bardo, Feiticeiro, Mago",
            "Você libera oito raios de luz em um cone de 18 m. Cada criatura no cone faz um teste de resistência de Destreza e recebe o efeito de uma cor, determinada por uma rolagem de 1d8. Um resultado especial pode atingir a criatura com dois raios.",
            area="Cone de 18 m.",
            damage="12d6 de dano de fogo, ácido, elétrico, veneno ou frio, conforme o resultado 1–5 do d8; metade em sucesso no teste de Destreza.",
            save="Destreza: cada criatura faz um teste inicial. Em sucesso, sofre metade do dano nos resultados 1–5 e evita os efeitos 6–7. Se falhar, aplica-se o efeito da cor; o resultado 6 exige testes adicionais de Constituição, e o 7 exige teste adicional de Sabedoria.",
            rules="Resolva cada criatura separadamente. Primeiro, ela faz um teste de resistência de Destreza. Depois, role 1d8 para definir seu raio: 1 vermelho (fogo), 2 laranja (ácido), 3 amarelo (elétrico), 4 verde (veneno), 5 azul (frio), 6 índigo, 7 violeta ou 8 especial. Resultados 1–5: em falha no teste de Destreza, sofre 12d6 de dano do tipo indicado; em sucesso, sofre metade. Resultado 6 — Índigo: em falha, fica Contida. No fim de cada um dos turnos dela, faz um teste de Constituição; três sucessos encerram a condição, mas três falhas a deixam Petrificada até ser libertada por um efeito como Restauração Maior. Os sucessos e falhas não precisam ser consecutivos. Resultado 7 — Violeta: em falha, fica Cega. No início do próximo turno de quem conjurou a magia, faz um teste de Sabedoria; em sucesso, a cegueira termina. Em falha, a cegueira também termina, mas a criatura é teletransportada para outro plano escolhido pelo Mestre. Resultado 8 — Especial: é atingida por dois raios. Role 1d8 duas vezes para determinar os dois efeitos; se sair 8, role novamente até obter outro resultado."),
        s("55-raio-escaldante","Raio Escaldante",2,"Evocação","1 ação","36 m","V, S","Instantânea","Feiticeiro, Mago",
            "Você dispara três raios flamejantes que podem atingir um ou vários alvos.",
            damage="2d6 de dano de fogo por raio que acerte.",
            attack="Três ataques mágicos à distância, um para cada raio.",
            rules="Você pode direcionar os raios a um único alvo ou distribuí-los entre criaturas visíveis no alcance. Cada raio exige sua própria jogada de ataque.",
            up="+1 raio por nível do espaço acima do 2º."),
        s("55-alterar-forma","Alterar Forma",9,"Transmutação","1 ação","Pessoal","V, S, M (diadema de jade no valor mínimo de 1.500 PO)","Concentração, até 1 hora","Druida, Mago",
            "Você assume a forma de outra criatura elegível e pode mudar de forma durante a duração.",
            rules="A criatura escolhida deve ter ND não superior ao seu nível ou ND, deve ser um tipo que você já tenha visto e não pode ser Constructo nem Morto-Vivo. Ao conjurar, recebe PV temporários iguais aos PV da primeira forma assumida; os restantes desaparecem quando a magia termina. Suas estatísticas são substituídas pelo bloco da forma, mas você mantém tipo de criatura, tendência, personalidade, Inteligência, Sabedoria, Carisma, PV, Dados de Vida, proficiências, capacidade de comunicação e Conjuração, se possuir. Com uma ação Mágica, pode assumir outra forma elegível. Escolha se o equipamento cai no chão ou muda para se ajustar ao novo corpo."),
        s("55-estilhacar","Estilhaçar",2,"Evocação","1 ação","18 m","V, S, M (fragmento de mica)","Instantânea","Bardo, Feiticeiro, Mago",
            "Um estrondo explosivo reverbera em um ponto escolhido e fere criaturas e objetos próximos.",
            area="Esfera de 3 m de raio.",
            damage="3d8 de dano trovejante.",
            save="Constituição; metade do dano em sucesso. Constructos fazem o teste com Desvantagem.",
            rules="Objetos não mágicos na área que não estejam sendo vestidos ou carregados também sofrem o dano.",
            up="+1d8 de dano por nível do espaço acima do 2º."),
        s("55-sono","Sono",1,"Encantamento","1 ação","18 m","V, S, M (uma pitada de areia ou pétalas de rosa)","Concentração, até 1 minuto","Bardo, Feiticeiro, Mago",
            "Você envolve criaturas próximas a um ponto escolhido em um encanto que as conduz ao sono.",
            area="Esfera de 1,5 m de raio centrada em um ponto no alcance.",
            save="Sabedoria; falha no primeiro teste: Incapacitado até o fim do próximo turno; falha no segundo: Inconsciente pela duração.",
            rules="Cada criatura escolhida na área faz o teste de Sabedoria. Quem falhar fica Incapacitado até o fim do próximo turno e então repete o teste. Quem falhar novamente fica Inconsciente até a magia terminar. O efeito termina para uma criatura se ela sofrer dano ou se alguém a até 1,5 m usar uma ação para sacudi-la. Criaturas que não dormem, como Elfos, ou que sejam imunes à condição Exaustão passam automaticamente nos testes.")
    )
}



private fun nextSpellBatch19(edition: String): List<LibrarySpell> {
    val source = if (edition == "5.5e") "SRD 5.2.1 (2024), resumo mecânico em português" else "SRD 5.1 (2014), resumo mecânico em português"
    fun s(id:String,n:String,l:Int,school:String,time:String,range:String,comp:String,dur:String,classes:String,desc:String,
          area:String?=null,damage:String?=null,save:String?=null,attack:String?=null,rules:String?=null,up:String?=null)=LibrarySpell(
        id=id,name=n,level=l,school=school,castingTime=time,range=range,components=comp,duration=dur,classes=classes,
        description=desc,source=source,areaOfEffect=area,damageOrHealing=damage,savingThrow=save,attack=attack,mechanics=rules,higherLevels=up
    )
    return if (edition == "5.5e") listOf(
        s("55-curar-ferimentos-massa","Curar Ferimentos em Massa",5,"Abjuração","1 ação","18 m","V, S","Instantânea","Bardo, Clérigo, Druida",
            "Uma onda de energia restauradora se espalha a partir de um ponto visível e alcança várias criaturas.",
            area="Esfera de 9 m de raio centrada em um ponto no alcance.",
            damage="Cada alvo recupera 5d8 + seu modificador de habilidade de conjuração em pontos de vida.",
            rules="Escolha até seis criaturas na esfera. Cada alvo recupera os pontos de vida indicados.",
            up="+1d8 de cura por nível do espaço acima do 5º.")
    ) else listOf(
        s("5e-curar-ferimentos-massa","Curar Ferimentos em Massa",5,"Evocação","1 ação","18 m","V, S","Instantânea","Bardo, Clérigo, Druida",
            "Uma onda de energia restauradora se espalha a partir de um ponto escolhido e alcança várias criaturas.",
            area="Esfera de 9 m de raio centrada em um ponto no alcance.",
            damage="Cada alvo recupera 3d8 + seu modificador de habilidade de conjuração em pontos de vida.",
            rules="Escolha até seis criaturas na esfera. A magia não afeta Mortos-Vivos nem Constructos.",
            up="+1d8 de cura por nível do espaço acima do 5º."),
        s("5e-raio-lunar","Raio Lunar",2,"Evocação","1 ação","36 m","V, S, M (sementes de uma planta lunar e um fragmento de feldspato opalescente)","Concentração, até 1 minuto","Druida",
            "Uma coluna de luz prateada desce sobre uma área e queima criaturas com energia radiante.",
            area="Cilindro de 1,5 m de raio e 12 m de altura.",
            damage="2d10 de dano radiante.",
            save="Constituição; metade do dano em sucesso.",
            rules="Uma criatura faz o teste quando entra na área pela primeira vez em um turno ou começa o turno nela. Metamorfos fazem o teste com Desvantagem; se falharem, retornam à forma original e não podem assumir outra forma até saírem da luz. Em turnos posteriores, você pode usar uma ação para mover o feixe até 18 m.",
            up="+1d10 de dano por nível do espaço acima do 2º.")
    )
}


private fun nextSpellBatch20(edition: String): List<LibrarySpell> {
    if (edition != "5.5e") return emptyList()
    val source = "SRD 5.2.1 (2024), resumo mecânico em português"
    fun s(
        id: String, name: String, level: Int, school: String, time: String, range: String,
        comp: String, duration: String, classes: String, description: String,
        area: String? = null, damage: String? = null, save: String? = null,
        attack: String? = null, rules: String? = null, up: String? = null
    ) = LibrarySpell(
        id = id, name = name, level = level, school = school, castingTime = time,
        range = range, components = comp, duration = duration, classes = classes,
        description = description, source = source, areaOfEffect = area,
        damageOrHealing = damage, savingThrow = save, attack = attack,
        mechanics = rules, higherLevels = up
    )

    return listOf(
        s(
            "55-aquecer-metal", "Aquecer Metal", 2, "Transmutação", "1 ação", "18 m",
            "V, S, M (um pedaço de ferro e uma chama)", "Concentração, até 1 minuto",
            "Bardo, Druida",
            "Você escolhe um objeto metálico manufaturado que possa ver no alcance, como uma arma ou uma armadura média ou pesada de metal, e o aquece até ficar incandescente.",
            damage = "2d8 de dano de fogo quando a magia é conjurada e novamente com ação bônus nos turnos seguintes.",
            save = "Constituição; se estiver segurando ou vestindo o objeto e sofrer o dano, o alvo deve passar ou soltar o objeto, se puder.",
            rules = "Uma criatura em contato físico com o objeto sofre o dano quando a magia é conjurada. Enquanto mantiver a Concentração, você pode usar uma ação bônus em cada turno posterior para causar o dano novamente, desde que o objeto permaneça no alcance. Se a criatura não puder ou não quiser soltar o objeto após falhar no teste de Constituição, terá Desvantagem nas jogadas de ataque e nos testes de habilidade até o início do seu próximo turno.",
            up = "O dano aumenta em 1d8 por nível do espaço acima do 2º."
        ),
        s(
            "55-heroismo", "Heroísmo", 1, "Encantamento", "1 ação", "Toque",
            "V, S", "Concentração, até 1 minuto", "Bardo, Paladino",
            "Você imbui uma criatura voluntária de coragem sobrenatural, protegendo-a do medo e renovando sua resistência enquanto a magia durar.",
            damage = "No início de cada turno do alvo, ele recebe pontos de vida temporários iguais ao seu modificador de habilidade de conjuração.",
            rules = "A criatura tocada fica imune à condição Amedrontado. No início de cada um dos turnos dela, recebe a quantidade indicada de pontos de vida temporários. Esses pontos não se acumulam com outros pontos de vida temporários; o alvo mantém apenas a reserva escolhida conforme as regras normais.",
            up = "Você pode escolher uma criatura adicional por nível do espaço acima do 1º."
        )
    )
}



private fun nextSpellBatch21(edition: String): List<LibrarySpell> {
    val source = if (edition == "5.5e") "SRD 5.2.1 (2024), resumo mecânico em português" else "SRD 5.1 (2014), resumo mecânico em português"
    fun wish(id: String, rules: String) = LibrarySpell(
        id = id, name = "Desejo", level = 9, school = "Conjuração",
        castingTime = "1 ação", range = "Pessoal", components = "V",
        duration = "Instantânea", classes = "Feiticeiro, Mago",
        description = "Você profere um desejo capaz de alterar a realidade. O uso mais simples reproduz outra magia sem exigir seus requisitos; usos mais amplos podem realizar feitos extraordinários, mas também expõem o conjurador a consequências severas.",
        source = source, mechanics = rules
    )
    return if (edition == "5.5e") listOf(
        wish("55-desejo",
            "Você pode reproduzir qualquer magia de 8º círculo ou inferior, sem cumprir seus requisitos ou fornecer componentes. Como alternativa, escolha um destes efeitos: criar um objeto não mágico de até 25.000 PO, com dimensão máxima de 91,5 m; restaurar todos os seus PV e os de até 20 criaturas visíveis, encerrando nelas os efeitos tratados por Restauração Maior; conceder resistência permanente a um tipo de dano a até 10 criaturas; conceder a até 10 criaturas imunidade a uma magia ou efeito mágico por 8 horas; substituir um Talento seu por outro para o qual seja elegível, desde que o Talento antigo não seja pré-requisito de outra característica; ou forçar a repetição de uma rolagem feita na última rodada, escolhendo Vantagem ou Desvantagem e decidindo se mantém o resultado novo ou o original. Um desejo diferente desses efeitos fica a critério do Mestre e pode falhar, ser parcial ou produzir consequências imprevistas. Desejos com consequências amplas podem atrair inimigos poderosos; tentativas de afetar Sigil ou a Senhora da Dor falham, e alterações que atinjam divindades podem provocar intervenção divina. Se o desejo não apenas reproduzir outra magia, você sofre estresse: até concluir um Descanso Longo, cada magia que conjurar causa a você 1d10 de dano necrótico por círculo, sem possibilidade de reduzir ou evitar esse dano. Sua Força cai para 3 por 2d4 dias; cada dia em que descansar e realizar somente atividade leve reduz o tempo restante em 2 dias. Há 33% de chance de você nunca mais conseguir conjurar Desejo."
        )
    ) else listOf(
        wish("5e-desejo",
            "Você pode reproduzir qualquer magia de 8º círculo ou inferior, sem cumprir seus requisitos ou fornecer componentes. Como alternativa, escolha um destes efeitos: criar um objeto não mágico de até 25.000 PO, com dimensão máxima de 91,5 m; restaurar todos os PV de até 20 criaturas visíveis e encerrar nelas os efeitos tratados por Restauração Maior; conceder resistência a um tipo de dano à sua escolha a até 10 criaturas; conceder a até 10 criaturas imunidade a uma magia ou efeito mágico por 8 horas; ou forçar a repetição de uma rolagem feita na última rodada, escolhendo Vantagem ou Desvantagem e decidindo se mantém o resultado novo ou o original. Um desejo diferente desses efeitos fica a critério do Mestre e pode falhar, ser parcial ou produzir consequências imprevistas. Se o desejo não apenas reproduzir outra magia, você sofre estresse: até concluir um Descanso Longo, cada magia que conjurar causa a você 1d10 de dano necrótico por círculo, sem possibilidade de reduzir ou evitar esse dano. Sua Força cai para 3 por 2d4 dias; cada dia em que descansar e realizar somente atividade leve reduz o tempo restante em 2 dias. Há 33% de chance de você nunca mais conseguir conjurar Desejo."
        )
    )
}



private fun nextSpellBatch22(edition: String): List<LibrarySpell> {
    val source = if (edition == "5.5e") "SRD 5.2.1, resumo mecânico em português" else "SRD 5.1, resumo mecânico em português"
    fun s(
        id: String, name: String, level: Int, school: String, time: String, range: String,
        components: String, duration: String, classes: String, description: String,
        area: String? = null, damage: String? = null, save: String? = null,
        attack: String? = null, rules: String? = null, up: String? = null
    ) = LibrarySpell(
        id = id, name = name, level = level, school = school, castingTime = time,
        range = range, components = components, duration = duration, classes = classes,
        description = description, source = source, areaOfEffect = area,
        damageOrHealing = damage, savingThrow = save, attack = attack,
        mechanics = rules, higherLevels = up
    )

    return if (edition == "5.5e") listOf(
        s("55-bolha-acida", "Bolha Ácida", 0, "Evocação", "1 ação", "18 m", "V, S", "Instantânea", "Feiticeiro, Mago",
            "Você cria uma bolha de ácido em um ponto dentro do alcance, onde ela explode em uma esfera que corrói as criaturas atingidas.",
            area = "Esfera de 1,5 m de raio centrada em um ponto no alcance.",
            damage = "1d6 de dano ácido a cada criatura na esfera.",
            save = "Destreza; cada criatura na esfera faz o teste e sofre o dano em falha.",
            rules = "Cada criatura na esfera de 1,5 m de raio centrada no ponto escolhido deve realizar um teste de resistência de Destreza. Em falha, sofre 1d6 de dano ácido.",
            up = "O dano aumenta em 1d6 nos níveis de personagem 5, 11 e 17."),
        s("55-perdicao", "Perdição", 1, "Encantamento", "1 ação", "9 m", "V, S, M (uma gota de sangue)", "Concentração, até 1 minuto", "Bardo, Clérigo, Bruxo",
            "Até três criaturas que você possa ver no alcance fazem testes de resistência de Carisma. Em falha, ficam afetadas pela maldição.",
            save = "Carisma; falha: subtrai 1d4 de jogadas de ataque e testes de resistência.",
            rules = "Enquanto a magia durar, cada alvo que falhou no teste subtrai 1d4 de cada jogada de ataque e teste de resistência.",
            up = "Você pode escolher uma criatura adicional para cada nível do espaço acima do 1º."),
        s("55-nublar", "Nublar", 2, "Ilusão", "1 ação", "Pessoal", "V", "Concentração, até 1 minuto", "Feiticeiro, Mago",
            "Sua imagem se torna instável e difícil de acompanhar, fazendo ataques parecerem atravessar uma silhueta imprecisa.",
            rules = "Ataques contra você têm Desvantagem. Uma criatura que não dependa da visão ou consiga perceber ilusões ignora esse benefício."),
        s("55-convocar-relampagos", "Convocar Relâmpagos", 3, "Conjuração", "1 ação", "36 m", "V, S", "Concentração, até 10 minutos", "Druida",
            "Uma nuvem de tempestade surge acima de você e descarrega relâmpagos contra pontos escolhidos na área.",
            area = "Cilindro de 18 m de altura e 18 m de raio", damage = "Dano elétrico conforme o espaço usado",
            save = "Destreza; sucesso reduz o dano à metade.",
            rules = "Você pode usar uma ação em turnos posteriores para invocar outro relâmpago enquanto mantiver a Concentração."),
        s("55-rogar-maldicao", "Rogar Maldição", 3, "Necromancia", "1 ação", "Toque", "V, S", "Concentração, até 1 minuto", "Bardo, Clérigo, Mago",
            "Você toca uma criatura e a submete a uma maldição que enfraquece uma de suas capacidades.",
            save = "Sabedoria; sucesso evita a maldição.",
            rules = "Escolha o efeito da maldição conforme a descrição da magia. A maldição exige Concentração nesta versão resumida."),
        s("55-malogro", "Malogro", 4, "Necromancia", "1 ação", "9 m", "V, S", "Instantânea", "Druida, Feiticeiro, Bruxo, Mago",
            "Energia necrótica drena a vitalidade de uma criatura que você possa ver.",
            damage = "8d8 de dano necrótico; plantas e criaturas vegetais sofrem efeito ampliado.",
            save = "Constituição; sucesso reduz o dano à metade.",
            rules = "A magia não afeta mortos-vivos nem constructos."),
        s("55-movimentacao-livre", "Movimentação Livre", 4, "Abjuração", "1 ação", "Toque", "V, S, M (uma tira de couro)", "1 hora", "Bardo, Clérigo, Druida, Patrulheiro",
            "Você toca uma criatura e a protege de efeitos que restringem seus movimentos.",
            rules = "O alvo ignora terreno difícil não mágico e tem benefícios contra efeitos que o paralisem, restrinjam ou reduzam seu deslocamento. A magia também permite mover-se e atacar normalmente debaixo d'água."),
                s("55-compulsao", "Compulsão", 4, "Encantamento", "1 ação", "9 m", "V, S", "Concentração, até 1 minuto", "Bardo",
            "Você encanta criaturas visíveis à sua escolha dentro do alcance e as conduz em uma direção.",
            save = "Sabedoria; falha: condição Enfeitiçado.",
            rules = "Enquanto a magia durar, você pode usar uma ação bônus para indicar uma direção horizontal em relação a você. Cada alvo Enfeitiçado deve usar o máximo possível do próprio deslocamento no próximo turno para seguir essa direção pelo caminho mais seguro. Depois de se mover assim, o alvo repete o teste de Sabedoria; em sucesso, a magia termina para ele."),
        s("55-comunhao-natureza", "Comunhão com a Natureza", 5, "Adivinhação", "1 minuto (ritual)", "Pessoal", "V, S", "Instantânea", "Druida, Patrulheiro",
            "Você se conecta ao ambiente natural para obter informações sobre o território ao redor.",
            area = "Até 4,8 km ao ar livre; raio de 90 m em cavernas e outros ambientes naturais subterrâneos. A magia não funciona onde a natureza foi substituída por construções, como castelos ou povoados.",
            rules = "Escolha até três fatos: localizações de povoados e portais planares; uma criatura de ND 10 ou superior entre os tipos especificados; o tipo predominante de planta, mineral ou Besta; ou corpos d'água. Você aprende os fatos escolhidos sobre a área da magia."),
        s("55-contato-extraplanar", "Contato Extraplanar", 5, "Adivinhação", "1 minuto (ritual)", "Pessoal", "V", "1 minuto", "Bruxo, Mago",
            "Você estabelece contato mental com uma entidade de outro plano para obter conhecimento especializado.",
            save = "Inteligência; falha pode causar dano psíquico e impedir novas conjurações temporariamente.",
            rules = "Faça até cinco perguntas. As respostas são curtas e podem ser enigmáticas."),
        s("55-criacao", "Criação", 5, "Ilusão", "1 minuto", "9 m", "V, S, M (pequeno pedaço de matéria do mesmo tipo do objeto)", "Especial", "Feiticeiro, Mago",
            "Você cria temporariamente um objeto não mágico feito de matéria vegetal, mineral ou metal, respeitando os limites da magia.",
            rules = "A duração depende do material criado: matéria vegetal dura mais, enquanto materiais minerais e metais desaparecem em períodos menores."),
        s("55-imobilizar-monstro", "Imobilizar Monstro", 5, "Encantamento", "1 ação", "27 m", "V, S, M (uma pequena peça reta de ferro)", "Concentração, até 1 minuto", "Bardo, Bruxo, Feiticeiro, Mago",
            "Você tenta paralisar uma criatura que consiga ver dentro do alcance.",
            save = "Sabedoria; falha: condição Paralisado.",
            rules = "O alvo repete o teste de resistência ao final de cada turno, encerrando o efeito em caso de sucesso."),
                s("55-nevoa-mortal", "Névoa Mortal", 5, "Conjuração", "1 ação", "36 m", "V, S", "Concentração, até 10 minutos", "Feiticeiro, Mago",
            "Você cria uma esfera de névoa amarelo-esverdeada tóxica que obscurece a visão e se desloca lentamente.",
            area = "Esfera de 6 m de raio",
            damage = "5d8 de dano de veneno; metade em sucesso.",
            save = "Constituição; falha: dano total. Sucesso: metade do dano.",
            rules = "A área fica Pesadamente Obscurecida. Cada criatura na esfera faz o teste quando a esfera surge, quando ela se move para o espaço da criatura, quando a criatura entra na esfera ou termina o turno nela. Cada criatura só faz esse teste uma vez por turno. A esfera se move 3 m para longe de você no início de cada um dos seus turnos. Um vento forte dispersa a névoa e encerra a magia.",
            up = "+1d8 de dano por nível do espaço acima do 5º."),
        s("55-reviver-mortos", "Reviver os Mortos", 5, "Necromancia", "1 hora", "Toque", "V, S, M (um diamante de 500 PO, consumido)", "Instantânea", "Bardo, Clérigo, Paladino",
            "Você devolve a vida a uma criatura morta recentemente, desde que seu corpo esteja disponível.",
            rules = "A magia não pode restaurar criaturas mortas há mais de dez dias e não restaura membros ausentes."),
        s("55-circulo-morte", "Círculo da Morte", 6, "Necromancia", "1 ação", "45 m", "V, S, M (pó de pérola negra no valor de pelo menos 500 PO)", "Instantânea", "Feiticeiro, Bruxo, Mago",
            "Energia necrótica se expande a partir de um ponto escolhido e atinge todas as criaturas em uma grande esfera.",
            area = "Esfera de 18 m de raio centrada em um ponto no alcance", damage = "8d8 de dano necrótico",
            save = "Constituição; sucesso reduz o dano à metade.",
            rules = "Cada criatura na esfera faz um teste de resistência de Constituição. Em falha, sofre 8d8 de dano necrótico; em sucesso, sofre metade.",
            up = "+2d8 de dano por nível do espaço acima do 6º."),
        s("55-corrente-relampagos", "Corrente de Relâmpagos", 6, "Evocação", "1 ação", "45 m", "V, S, M (um pouco de pelo, âmbar, vidro ou três alfinetes de prata)", "Instantânea", "Feiticeiro, Mago",
            "Um raio salta de um alvo para outras criaturas próximas, atingindo vários inimigos com eletricidade.",
            damage = "10d8 de dano elétrico", save = "Destreza; sucesso reduz o dano à metade.",
            rules = "Após atingir o primeiro alvo, o raio pode saltar para até três criaturas adicionais dentro da distância indicada.",
            up = "+1 alvo adicional por nível do espaço acima do 6º."),
                s("55-globo-invulnerabilidade", "Globo de Invulnerabilidade", 6, "Abjuração", "1 ação", "Pessoal", "V, S, M (uma conta de vidro)", "Concentração, até 1 minuto", "Feiticeiro, Mago",
            "Uma barreira imóvel e cintilante surge ao seu redor e protege a área contra magias de círculo inferior.",
            area = "Emanação de 3 m centrada em você.",
            rules = "Magias de 5º círculo ou inferior conjuradas de fora da barreira não podem afetar nada dentro dela. A magia ainda pode escolher criaturas ou objetos no interior como alvos, mas não produz efeito neles; áreas de efeito também excluem a região protegida.",
            up = "A barreira bloqueia magias de um círculo adicional por nível do espaço acima do 6º."),
        s("55-dedo-morte", "Dedo da Morte", 7, "Necromancia", "1 ação", "18 m", "V, S", "Instantânea", "Feiticeiro, Bruxo, Mago",
            "Energia necrótica atravessa o corpo de uma criatura, podendo matá-la instantaneamente.",
            damage = "7d8 + 30 de dano necrótico", save = "Constituição; sucesso reduz o dano à metade.",
            rules = "Um humanoide morto por esta magia pode erguer-se posteriormente como zumbi sob seu controle."),
                s("55-jaula-forca", "Jaula de Força", 7, "Evocação", "1 ação", "30 m", "V, S, M (pó de rubi no valor de 1.500 PO ou mais, consumido)", "1 hora", "Bardo, Bruxo, Mago",
            "Uma prisão invisível e imóvel de força mágica surge ao redor de uma área escolhida dentro do alcance; você escolhe formato de jaula ou caixa sólida.",
            area = "Jaula: cubo de até 6 m de lado, com barras de 1,3 cm separadas por 1,3 cm. Caixa sólida: cubo de até 3 m de lado.",
            rules = "Criaturas completamente dentro ficam presas; criaturas parcialmente dentro ou grandes demais são empurradas para fora. Na forma de jaula, magias podem atravessar as barras; na caixa sólida, matéria não passa e magias não podem ser conjuradas para dentro ou para fora. Sair por meios não mágicos é impossível. Teleporte ou viagem planar exige teste de Carisma; sucesso permite escapar, falha desperdiça a magia ou efeito. A prisão também bloqueia viagem pelo Plano Etéreo e não pode ser dissipada por Dissipar Magia."),
                s("55-tempestade-fogo", "Tempestade de Fogo", 7, "Evocação", "1 ação", "45 m", "V, S", "Instantânea", "Clérigo, Druida, Feiticeiro",
            "Uma tempestade de chamas surge na área escolhida, composta por cubos de fogo contíguos.",
            area = "Até dez cubos de 3 m de lado, cada um contíguo a pelo menos outro.",
            damage = "7d10 de dano de fogo.",
            save = "Destreza; falha: dano total. Sucesso: metade do dano.",
            rules = "Cada criatura na área faz o teste de resistência. Objetos inflamáveis na área que não estejam sendo vestidos ou carregados começam a queimar."),
                s("55-palavra-poder-atordoar", "Palavra de Poder: Atordoar", 8, "Encantamento", "1 ação", "18 m", "V", "Instantânea", "Bardo, Bruxo, Feiticeiro, Mago",
            "Você profere uma palavra de poder que sobrecarrega a mente de uma criatura.",
            save = "Constituição; a criatura Atordoada repete o teste ao final de cada turno, encerrando a condição em sucesso.",
            rules = "Se o alvo tiver 150 PV ou menos, fica Atordoado. Se tiver mais de 150 PV, seu deslocamento se torna 0 até o início do seu próximo turno."),
        s("55-chuva-meteoros", "Chuva de Meteoros", 9, "Evocação", "1 ação", "1,6 km", "V, S", "Instantânea", "Feiticeiro, Mago",
            "Quatro meteoros flamejantes caem do céu e explodem em uma região escolhida.",
            area = "Quatro esferas de 12 m de raio", damage = "20d6 de fogo + 20d6 de concussão",
            save = "Destreza; sucesso reduz o dano à metade.",
            rules = "As áreas podem se sobrepor. A explosão incendeia objetos inflamáveis que não estejam sendo vestidos ou carregados."),
                s("55-palavra-poder-matar", "Palavra de Poder: Matar", 9, "Encantamento", "1 ação", "18 m", "V", "Instantânea", "Bardo, Bruxo, Feiticeiro, Mago",
            "Você profere uma palavra de poder que tenta encerrar a vida de uma criatura visível.",
            damage = "Se o alvo tiver mais de 100 PV, sofre 12d12 de dano psíquico.",
            rules = "Se o alvo tiver 100 PV ou menos, morre instantaneamente. Se tiver mais de 100 PV, sofre 12d12 de dano psíquico."),
        s("55-parar-tempo", "Parar o Tempo", 9, "Transmutação", "1 ação", "Pessoal", "V", "Instantânea", "Feiticeiro, Mago",
            "Você interrompe brevemente o fluxo temporal para todas as criaturas, exceto você.",
            rules = "Você recebe 1d4 + 1 turnos consecutivos. A magia termina se uma ação sua afetar outra criatura ou um objeto carregado por ela."),
        s("55-portal", "Portal", 9, "Conjuração", "1 ação", "18 m", "V, S, M (diamante de pelo menos 5.000 PO)", "Concentração, até 1 minuto", "Clérigo, Feiticeiro, Bruxo, Mago",
            "Você abre um portal para outro plano ou local, criando uma passagem circular no espaço.",
            area = "Abertura circular de 1,5 m a 6 m de diâmetro, orientável em qualquer direção",
            rules = "O destino pode ser visto através do portal. A passagem tem frente e verso em cada plano, mas só pode ser atravessada pela frente; quem passa surge no espaço desocupado mais próximo do outro lado. Divindades e governantes planares podem impedir a abertura em sua presença ou domínio. Ao conjurar, você pode dizer o nome exato de uma criatura específica; pseudônimo, título ou apelido não funciona. Se ela estiver em outro plano, o portal abre perto dela e a transporta para o espaço desocupado mais próximo do seu lado. Isso não lhe dá controle sobre a criatura: ela não se torna sua aliada nem é obrigada a cooperar; pode ir embora, atacar ou ajudar, conforme o Mestre decidir."),
        s("55-previsao", "Sexto Sentido", 9, "Adivinhação", "1 minuto", "Toque", "V, S, M (uma pena de beija-flor)", "8 horas", "Bardo, Druida, Bruxo, Mago",
            "Você toca uma criatura e concede a ela uma percepção sobrenatural do futuro próximo.",
            rules = "O alvo não pode ser surpreendido, tem Vantagem em jogadas de ataque, testes de habilidade e testes de resistência, e outras criaturas têm Desvantagem em ataques contra ele.")
    ) else listOf(
        s("5e-taumaturgia", "Taumaturgia", 0, "Transmutação", "1 ação", "9 m", "V", "Até 1 minuto", "Clérigo",
            "Você manifesta pequenos prodígios sobrenaturais, como alterar sua voz, fazer chamas tremularem ou produzir tremores discretos.",
            rules = "Você pode manter até três efeitos de 1 minuto ativos ao mesmo tempo, conforme as opções da magia."),
        s("5e-graxa", "Graxa", 1, "Conjuração", "1 ação", "18 m", "V, S, M (manteiga ou pele de porco)", "1 minuto", "Mago",
            "Uma camada escorregadia cobre o chão em uma área, dificultando a passagem e derrubando criaturas.",
            area = "Quadrado de 3 m", save = "Destreza; falha: condição Caído.",
            rules = "A área é terreno difícil. Criaturas que entram nela ou começam o turno nela fazem o teste."),
        s("5e-identificacao", "Identificação", 1, "Adivinhação", "1 minuto (ritual)", "Toque", "V, S, M (pérola de 100 PO e pena de coruja)", "Instantânea", "Bardo, Mago",
            "Você examina um objeto ou criatura e descobre suas propriedades mágicas e efeitos ativos.",
            rules = "A magia revela propriedades, modo de uso, cargas e necessidade de sintonia de um item. Não revela maldições."),
        s("5e-repreensao-infernal", "Repreensão Infernal", 1, "Evocação", "1 reação, ao sofrer dano de criatura visível", "18 m", "V, S", "Instantânea", "Bruxo",
            "Você responde a uma agressão com chamas infernais que atingem a criatura responsável.",
            damage = "2d10 de dano de fogo", save = "Destreza; sucesso reduz o dano à metade.",
            up = "+1d10 de dano por nível do espaço acima do 1º."),
        s("5e-nublar", "Nublar", 2, "Ilusão", "1 ação", "Pessoal", "V", "Concentração, até 1 minuto", "Feiticeiro, Mago",
            "Sua imagem se torna instável e difícil de acompanhar, fazendo ataques parecerem atravessar uma silhueta imprecisa.",
            rules = "Ataques contra você têm Desvantagem. Uma criatura que não dependa da visão ou consiga perceber ilusões ignora esse benefício."),
        s("5e-convocar-relampagos", "Convocar Relâmpagos", 3, "Conjuração", "1 ação", "36 m", "V, S", "Concentração, até 10 minutos", "Druida",
            "Uma nuvem de tempestade aparece acima de você e descarrega relâmpagos em pontos escolhidos.",
            area = "Cilindro de 18 m de altura e 18 m de raio", damage = "3d10 de dano elétrico",
            save = "Destreza; sucesso reduz o dano à metade.",
            rules = "Você pode usar uma ação em turnos posteriores para invocar outro relâmpago enquanto mantiver a Concentração.",
            up = "+1d10 de dano por nível do espaço acima do 3º."),
        s("5e-rogar-maldicao", "Rogar Maldição", 3, "Necromancia", "1 ação", "Toque", "V, S", "Concentração, até 1 minuto", "Bardo, Clérigo, Mago",
            "Você toca uma criatura e a submete a uma maldição que enfraquece uma de suas capacidades.",
            save = "Sabedoria; sucesso evita o efeito.",
            rules = "Escolha um efeito de maldição conforme a magia. A versão de 2014 pode durar mais se for conjurada com espaços superiores."),
        s("5e-tempestade-granizo", "Tempestade de Granizo", 3, "Conjuração", "1 ação", "45 m", "V, S, M (uma pitada de poeira e gotas de água)", "Concentração, até 1 minuto", "Druida, Feiticeiro, Mago",
            "Uma tempestade de chuva congelante cobre uma área, obscurece a visão e dificulta o deslocamento.",
            area = "Cilindro de 6 m de raio e 6 m de altura", damage = "5d6 de dano de concussão",
            save = "Destreza; sucesso reduz o dano inicial à metade.",
            rules = "O terreno fica difícil e criaturas podem cair no chão."),
        s("5e-espiritos-guardioes", "Espíritos Guardiões", 3, "Conjuração", "1 ação", "Pessoal", "V, S, M (símbolo sagrado)", "Concentração, até 10 minutos", "Clérigo",
            "Espíritos protetores circulam ao seu redor e ferem criaturas hostis que se aproximem.",
            area = "Esfera de 4,5 m de raio", damage = "3d8 de dano radiante ou necrótico",
            save = "Sabedoria; sucesso reduz o dano à metade.",
            rules = "A área ao redor de você é terreno difícil para criaturas hostis."),
        s("5e-malogro", "Malogro", 4, "Necromancia", "1 ação", "9 m", "V, S", "Instantânea", "Druida, Feiticeiro, Bruxo, Mago",
            "Energia necrótica drena a vitalidade de uma criatura que você possa ver.",
            damage = "8d8 de dano necrótico", save = "Constituição; sucesso reduz o dano à metade.",
            rules = "A magia é especialmente eficaz contra plantas e não afeta mortos-vivos nem constructos."),
        s("5e-metamorfose", "Metamorfose", 4, "Transmutação", "1 ação", "18 m", "V, S, M (um casulo de lagarta)", "Concentração, até 1 hora", "Bardo, Druida, Feiticeiro, Mago",
            "Você transforma uma criatura em uma besta cujo nível de desafio não ultrapasse o limite permitido pela magia.",
            save = "Sabedoria; falha: o alvo assume a forma escolhida.",
            rules = "O alvo usa as estatísticas da nova forma e retorna à forma original quando a transformação termina ou seus pontos de vida chegam a 0."),
        s("5e-movimentacao-livre", "Movimentação Livre", 4, "Abjuração", "1 ação", "Toque", "V, S, M (uma tira de couro)", "1 hora", "Bardo, Clérigo, Druida, Patrulheiro",
            "Você protege uma criatura contra efeitos que prendem, paralisam ou reduzem seu deslocamento.",
            rules = "O alvo ignora terreno difícil não mágico e pode se mover e atacar normalmente debaixo d'água."),
        s("5e-dominar-besta", "Dominar Besta", 4, "Encantamento", "1 ação", "18 m", "V, S", "Concentração, até 1 minuto", "Druida, Feiticeiro",
            "Você tenta controlar mentalmente uma besta que possa ver.",
            save = "Sabedoria; falha: condição Enfeitiçado e controle mental.",
            rules = "Você mantém um vínculo telepático com o alvo e pode emitir comandos. O alvo repete a resistência quando sofre dano."),
        s("5e-moldar-rochas", "Moldar Rochas", 4, "Transmutação", "1 ação", "Toque", "V, S, M (argila macia)", "Instantânea", "Clérigo, Druida, Mago",
            "Você molda um bloco de pedra em qualquer forma que se adapte ao material e ao volume disponíveis.",
            rules = "Pode criar uma abertura, fechar uma passagem, formar degraus ou transformar a superfície em relevo, sem criar objetos de mecanismo complexo."),
        s("5e-comunhao-natureza", "Comunhão com a Natureza", 5, "Adivinhação", "1 minuto (ritual)", "Pessoal", "V, S", "Instantânea", "Druida, Patrulheiro",
            "Você se conecta ao ambiente natural e obtém conhecimento sobre a região ao redor.",
            area = "Até 4,8 km ao ar livre; raio de 90 m em cavernas e outros ambientes naturais subterrâneos. A magia não funciona onde a natureza foi substituída por construções, como masmorras ou povoados.",
            rules = "Escolha até três fatos: terreno e corpos d'água; plantas, minerais, animais ou povos predominantes; celestiais, feéricos, ínferos, elementais ou mortos-vivos poderosos; influências de outros planos; ou edifícios. Você aprende os fatos escolhidos sobre a área da magia."),
        s("5e-contato-extraplanar", "Contato Extraplanar", 5, "Adivinhação", "1 minuto (ritual)", "Pessoal", "V", "1 minuto", "Bruxo, Mago",
            "Você estabelece contato mental com uma entidade de outro plano para obter conhecimento especializado.",
            save = "Inteligência; falha pode causar dano psíquico e impedir novas conjurações temporariamente.",
            rules = "Faça até cinco perguntas. As respostas são curtas e podem ser enigmáticas."),
        s("5e-muralha-energia", "Muralha de Energia", 5, "Evocação", "1 ação", "36 m", "V, S, M (um fragmento de vidro)", "Concentração, até 10 minutos", "Mago",
            "Uma barreira invisível e indestrutível de força surge em uma orientação escolhida por você.",
            rules = "A muralha pode formar painéis, uma cúpula ou uma esfera. Nada físico atravessa a barreira, que também se estende ao Plano Etéreo."),
        s("5e-nevoa-mortal", "Névoa Mortal", 5, "Conjuração", "1 ação", "36 m", "V, S", "Concentração, até 10 minutos", "Feiticeiro, Mago",
            "Você cria uma nuvem tóxica que se espalha pelo ambiente e envenena criaturas que permanecem nela.",
            area = "Esfera de 6 m de raio", damage = "5d8 de dano de veneno por turno",
            save = "Constituição; sucesso reduz o dano à metade.",
            rules = "A nuvem é fortemente obscurecida e se desloca conforme as condições descritas pela magia."),
        s("5e-reviver-mortos", "Reviver os Mortos", 5, "Necromancia", "1 hora", "Toque", "V, S, M (um diamante de 500 PO, consumido)", "Instantânea", "Bardo, Clérigo, Paladino",
            "Você devolve a vida a uma criatura morta recentemente, desde que seu corpo esteja disponível.",
            rules = "A magia não pode restaurar criaturas mortas há mais de dez dias e não restaura membros ausentes."),
        s("5e-criar-mortos-vivos", "Criar Mortos-Vivos", 6, "Necromancia", "1 minuto", "3 m", "V, S, M (um pote de argila com terra de sepultura, um pote de argila com água salobra e uma ônix negra de 150 PO para cada cadáver)", "Instantânea", "Clérigo, Bruxo, Mago",
            "Conjurada somente à noite, esta magia anima até três cadáveres de humanoides Médios ou Pequenos como Carniçais sob seu controle.",
            rules = "Como ação bônus, você comanda mentalmente qualquer Carniçal criado por esta magia que esteja a até 36 m de você. Pode comandar vários ao mesmo tempo com a mesma ordem, definindo suas ações e movimentos no próximo turno ou dando uma instrução geral. Sem ordens, eles apenas se defendem de criaturas hostis; uma ordem continua sendo seguida até ser concluída. Cada Carniçal permanece sob seu controle por 24 horas. Antes do fim desse prazo, você pode conjurar esta magia novamente sobre até três Carniçais criados por ela para renovar o controle, sem animar novos cadáveres.",
            up = "Espaço de 7º círculo: quatro Carniçais. 8º círculo: cinco Carniçais ou dois ghasts ou wights. 9º círculo: seis Carniçais, três ghasts ou wights, ou duas Múmias."),
        s("5e-circulo-morte", "Círculo da Morte", 6, "Necromancia", "1 ação", "45 m", "V, S, M (pó de pérola negra de 500 PO)", "Instantânea", "Feiticeiro, Bruxo, Mago",
            "Uma esfera de energia negativa se expande a partir de um ponto escolhido dentro do alcance e afeta todas as criaturas na área.",
            area = "Esfera de 18 m de raio", damage = "8d6 de dano necrótico",
            save = "Constituição; sucesso reduz o dano à metade.",
            up = "+2d6 de dano por nível do espaço acima do 6º."),
        s("5e-corrente-relampagos", "Corrente de Relâmpagos", 6, "Evocação", "1 ação", "45 m", "V, S, M (um pouco de pelo, âmbar, vidro ou três alfinetes de prata)", "Instantânea", "Feiticeiro, Mago",
            "Um raio salta de um alvo para outras criaturas próximas, atingindo vários inimigos com eletricidade.",
            damage = "10d8 de dano elétrico", save = "Destreza; sucesso reduz o dano à metade.",
            rules = "Após atingir o primeiro alvo, o raio pode saltar para até três criaturas adicionais dentro da distância indicada."),
        s("5e-dedo-morte", "Dedo da Morte", 7, "Necromancia", "1 ação", "18 m", "V, S", "Instantânea", "Feiticeiro, Bruxo, Mago",
            "Energia necrótica atravessa o corpo de uma criatura, podendo matá-la instantaneamente.",
            damage = "7d8 + 30 de dano necrótico", save = "Constituição; sucesso reduz o dano à metade.",
            rules = "Um humanoide morto por esta magia pode erguer-se posteriormente como zumbi sob seu controle."),
        s("5e-forma-eterea", "Forma Etérea", 7, "Transmutação", "1 ação", "Pessoal", "V, S", "Até 8 horas", "Bardo, Clérigo, Feiticeiro, Bruxo, Mago",
            "Você atravessa o Véu e passa ao Plano Etéreo, podendo mover-se por obstáculos do Plano Material.",
            rules = "Enquanto estiver no Plano Etéreo, você não pode afetar nem ser afetado por criaturas do Plano Material, salvo exceções da regra."),
        s("5e-jaula-forca", "Jaula de Força", 7, "Evocação", "1 ação", "30 m", "V, S, M (pó de rubi no valor de 1.500 PO)", "1 hora", "Bardo, Bruxo, Mago",
            "Uma prisão invisível de força envolve uma área ou criatura, impedindo a passagem física e a fuga por meios comuns.",
            area = "Cubo de 6 m ou cela de 3 m", rules = "A barreira bloqueia matéria e magia de transporte e não pode ser danificada."),
        s("5e-viagem-planar", "Viagem Planar", 7, "Conjuração", "1 ação", "Toque", "V, S, M (bastão metálico bifurcado)", "Instantânea", "Clérigo, Druida, Feiticeiro, Bruxo, Mago",
            "Você e criaturas voluntárias próximas são transportados para outro plano de existência.",
            rules = "O destino pode ser um plano específico ou um ponto de referência que você conheça. Um foco afinado ao plano pretendido é necessário."),
        s("5e-palavra-atordoar", "Palavra de Poder: Atordoar", 8, "Encantamento", "1 ação", "18 m", "V", "Instantânea", "Bardo, Bruxo, Feiticeiro, Mago",
            "Você profere uma palavra de poder que atordoa uma criatura enfraquecida.",
            save = "Constituição; a criatura Atordoada repete o teste ao final de cada turno, encerrando a condição em sucesso.",
            rules = "Se o alvo tiver 150 PV ou menos, fica Atordoado; acima desse limite, a magia não produz efeito. A criatura Atordoada repete o teste de resistência de Constituição ao final de cada turno, encerrando a condição em sucesso."),
        s("5e-chuva-meteoros", "Chuva de Meteoros", 9, "Evocação", "1 ação", "1,6 km", "V, S", "Instantânea", "Feiticeiro, Mago",
            "Quatro meteoros flamejantes caem do céu e explodem em uma região escolhida.",
            area = "Quatro esferas de 12 m de raio", damage = "20d6 de fogo + 20d6 de concussão",
            save = "Destreza; sucesso reduz o dano à metade."),
        s("5e-palavra-matar", "Palavra de Poder: Matar", 9, "Encantamento", "1 ação", "18 m", "V", "Instantânea", "Bardo, Bruxo, Feiticeiro, Mago",
            "Você pronuncia uma palavra de poder que encerra a vida de uma criatura enfraquecida.",
            rules = "Se o alvo tiver 100 PV ou menos, morre; acima desse limite, a magia não produz efeito."),
        s("5e-portal", "Portal", 9, "Conjuração", "1 ação", "18 m", "V, S, M (diamante de pelo menos 5.000 PO)", "Concentração, até 1 minuto", "Clérigo, Feiticeiro, Mago",
            "Você abre um portal para outro plano ou local, criando uma passagem circular no espaço.",
            area = "Abertura circular de 1,5 m a 6 m de diâmetro, orientável em qualquer direção",
            rules = "A passagem tem frente e verso em cada plano, mas só pode ser atravessada pela frente; quem passa surge no espaço desocupado mais próximo do outro lado. Divindades e governantes planares podem impedir a abertura em sua presença ou domínio. Ao conjurar, você pode dizer o nome exato de uma criatura específica; pseudônimo, título ou apelido não funciona. Se ela estiver em outro plano, o portal abre perto dela e a puxa para o espaço desocupado mais próximo do seu lado. Isso não lhe dá controle ou poder especial sobre a criatura: ela não se torna sua aliada nem é obrigada a cooperar; pode ir embora, atacar ou ajudar, conforme o Mestre decidir.")
    )
}



private fun nextSpellBatch23(edition: String): List<LibrarySpell> {
    val source = if (edition == "5.5e") "SRD 5.2.1, resumo mecânico em português" else "SRD 5.1, resumo mecânico em português"
    fun s(
        id: String, name: String, level: Int, school: String, time: String, range: String,
        components: String, duration: String, classes: String, description: String,
        area: String? = null, damage: String? = null, save: String? = null,
        attack: String? = null, rules: String? = null, up: String? = null
    ) = LibrarySpell(
        id = id, name = name, level = level, school = school, castingTime = time,
        range = range, components = components, duration = duration, classes = classes,
        description = description, source = source, areaOfEffect = area,
        damageOrHealing = damage, savingThrow = save, attack = attack,
        mechanics = rules, higherLevels = up
    )

    return if (edition == "5.5e") listOf(
        s("55-fogo-fadas", "Fogo das Fadas", 1, "Evocação", "1 ação", "18 m", "V", "Concentração, até 1 minuto", "Bardo, Druida",
            "Luzes coloridas envolvem objetos e criaturas em uma área, revelando alvos ocultos e facilitando ataques contra eles.",
            area = "Cubo de 6 m", save = "Destreza; sucesso evita o efeito.",
            rules = "Os objetos e criaturas afetados emitem Penumbra em um raio de 3 m e não podem se beneficiar da condição Invisível. Jogadas de ataque contra um alvo afetado têm Vantagem se o atacante puder vê-lo."),
        s("55-leque-cromatico", "Leque Cromático", 1, "Ilusão", "1 ação", "Pessoal", "V, S, M (uma pitada de areia colorida)", "Instantânea", "Feiticeiro, Mago",
            "Uma explosão de cores intensas parte de você e ofusca criaturas próximas.",
            area = "Cone de 4,5 m", rules = "A magia afeta criaturas conforme os pontos de vida atuais delas; alvos mais debilitados são os primeiros a ficar cegos."),
        s("55-aliado-extraplanar", "Aliado Extraplanar", 6, "Conjuração", "10 minutos", "18 m", "V, S", "Instantânea", "Clérigo",
            "Você solicita ajuda a uma entidade extraplanar, que pode enviar um celestial, elemental ou outro aliado para negociar uma tarefa.",
            rules = "A entidade não é obrigada a servir gratuitamente. O serviço e a recompensa são negociados conforme a natureza da criatura."),
        s("55-bola-fogo-adiavel", "Bola de Fogo Adiável", 7, "Evocação", "1 ação", "45 m", "V, S, M (uma pequena bola de guano de morcego e enxofre)", "Concentração, até 1 minuto", "Feiticeiro, Mago",
            "Uma esfera flamejante permanece suspensa no ponto escolhido e acumula energia até explodir.",
            area = "Esfera de 6 m de raio", damage = "12d6 de dano de fogo", save = "Destreza; sucesso reduz o dano à metade.",
            rules = "A explosão pode ser adiada enquanto você mantiver a Concentração. O dano aumenta em 1d6 para cada rodada de espera, até o limite da magia."),
        s("55-sexto-sentido", "Sexto Sentido", 9, "Adivinhação", "1 minuto", "Toque", "V, S, M (uma pena de beija-flor)", "8 horas", "Bardo, Druida, Bruxo, Mago",
            "Você toca uma criatura e concede a ela uma percepção sobrenatural dos acontecimentos futuros.",
            rules = "O alvo não pode ser surpreendido, tem Vantagem em jogadas de ataque, testes de habilidade e testes de resistência, e ataques contra ele têm Desvantagem."),
    ) else listOf(
        s("5e-marca-cacador", "Marca do Caçador", 1, "Adivinhação", "1 ação bônus", "27 m", "V", "Concentração, até 1 hora", "Patrulheiro",
            "Você marca uma criatura que possa ver como sua presa, mantendo sua atenção presa ao alvo.",
            damage = "+1d6 de dano adicional quando você acerta o alvo com um ataque usando arma.",
            rules = "Você também tem Vantagem em testes de Sabedoria (Percepção ou Sobrevivência) para encontrá-lo. Se o alvo chegar a 0 PV, você pode transferir a marca com uma ação bônus."),
    )
}



private fun nextSpellBatch24(edition: String): List<LibrarySpell> {
    if (edition != "5.5e") return emptyList()
    val source = "SRD 5.2.1 (2024), resumo mecânico em português"
    fun s(
        id: String, name: String, level: Int, school: String, time: String, range: String,
        components: String, duration: String, classes: String, description: String,
        area: String? = null, damage: String? = null, save: String? = null,
        attack: String? = null, rules: String? = null, up: String? = null
    ) = LibrarySpell(
        id = id, name = name, level = level, school = school, castingTime = time,
        range = range, components = components, duration = duration, classes = classes,
        description = description, source = source, areaOfEffect = area,
        damageOrHealing = damage, savingThrow = save, attack = attack,
        mechanics = rules, higherLevels = up
    )

    return listOf(
        s(
            "55-ilusao-programada", "Ilusão Programada", 6, "Ilusão", "1 ação", "36 m",
            "V, S, M (lã e pó de jade no valor de 25 PO)", "Até ser dissipada", "Bardo, Mago",
            "Você cria uma ilusão de uma cena, objeto ou criatura que permanece inativa até que uma condição específica ocorra.",
            area = "Cubo de até 9 m",
            rules = "A ilusão pode incluir sons e outros efeitos sensoriais. Ao definir a condição de ativação, você estabelece o que a ilusão fará e por quanto tempo ela se manifestará; depois de ativada, a cena se repete conforme o roteiro programado."
        ),
        s(
            "55-transporte-plantas", "Transporte via Plantas", 6, "Conjuração", "1 ação", "3 m",
            "V, S", "1 rodada", "Druida",
            "Você cria um elo mágico entre duas plantas Grandes ou maiores, permitindo a passagem instantânea entre elas.",
            rules = "Escolha uma planta dentro do alcance e outra que você tenha visto ou tocado no mesmo plano. Uma criatura pode entrar em uma planta e sair pela outra gastando 1,5 m de deslocamento. A passagem permanece aberta até o início do seu próximo turno."
        ),
        s(
            "55-projetar-imagem", "Projetar Imagem", 7, "Ilusão", "1 ação", "800 km",
            "V, S, M (uma pequena réplica sua feita de materiais no valor de 5 PO)", "Concentração, até 1 dia",
            "Bardo, Mago",
            "Você cria uma cópia ilusória de si mesmo em um local dentro do alcance, que pode falar e agir conforme suas instruções.",
            rules = "A imagem não tem substância e não pode causar dano nem manipular objetos. Você pode ver e ouvir através dela, alternar seus sentidos com os dela e movê-la com uma ação. Se sofrer dano, a ilusão desaparece."
        )
    )
}


private fun nextSpellBatch25(edition: String): List<LibrarySpell> {
    fun s(
        id: String, n: String, l: Int, school: String, time: String, range: String,
        comp: String, dur: String, classes: String, desc: String, source: String,
        area: String? = null, damage: String? = null, save: String? = null,
        rules: String? = null, up: String? = null
    ) = LibrarySpell(
        id = id, name = n, level = l, school = school, castingTime = time,
        range = range, components = comp, duration = dur, classes = classes,
        description = desc, source = source, areaOfEffect = area,
        damageOrHealing = damage, savingThrow = save, mechanics = rules,
        higherLevels = up
    )
    val entries = listOf(
        s("supp-xge-abidalzimshorridwilting", "Definhamento Horrendo de Abi-Dalzim", 8, "Necromancia", "1 ação", "45 m", "V, S, M", "Instantânea", "Conforme a lista de classes da fonte oficial", "Você extrai a umidade das criaturas numa grande área, causando dano necrótico devastador; plantas comuns também definham.", "Xanathar's Guide to Everything (XGE)", null, "Necrótico", "Constituição", null, null),
        s("supp-xge-absorbelements", "Absorver Elementos", 1, "Abjuração", "1 reação", "Pessoal", "S", "Até 1 rodada", "Conforme a lista de classes da fonte oficial", "Como reação ao sofrer dano elemental, você absorve parte da energia, ganha resistência e fortalece seu próximo ataque corpo a corpo.", "Xanathar's Guide to Everything (XGE)", null, null, null, null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-xge-aganazzarsscorcher", "Chama Escaldante de Aganazzar", 2, "Evocação", "1 ação", "9 m", "V, S, M", "Instantânea", "Conforme a lista de classes da fonte oficial", "Uma linha de fogo irrompe de você e queima as criaturas atingidas.", "Xanathar's Guide to Everything (XGE)", null, "Fogo", "Destreza", null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-xge-beastbond", "Vínculo Bestial", 1, "Adivinhação", "1 ação", "Toque", "V, S, M", "Concentração, até 10 minutos", "Conforme a lista de classes da fonte oficial", "Você cria um elo telepático com uma besta aliada, facilitando a coordenação entre vocês.", "Xanathar's Guide to Everything (XGE)", null, null, null, null, null),
        s("supp-xge-bonesoftheearth", "Ossos da Terra", 6, "Transmutação", "1 ação", "36 m", "V, S", "Instantânea", "Conforme a lista de classes da fonte oficial", "Pilares de pedra explodem do solo, elevando terreno e podendo esmagar ou prender criaturas.", "Xanathar's Guide to Everything (XGE)", null, "Contundente", "Destreza", null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-xge-catapult", "Catapulta", 1, "Transmutação", "1 ação", "18 m", "S", "Instantânea", "Feiticeiro, Mago, Artífice", "Você arremessa um objeto não vestido ou carregado em linha reta como um projétil contundente.", "Elemental Evil Player's Companion (EEPC)", null, "3d8 de dano contundente", "Destreza", null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-xge-catnap", "Sesta Mágica", 3, "Encantamento", "1 ação", "9 m", "S, M", "Até 10 minutos", "Conforme a lista de classes da fonte oficial", "Até três criaturas voluntárias adormecem por um breve período, podendo concluir um descanso curto.", "Xanathar's Guide to Everything (XGE)", null, null, null, null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-xge-causefear", "Causar Medo", 1, "Necromancia", "1 ação", "18 m", "V", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Uma criatura é tomada pelo medo e fica amedrontada enquanto a magia durar.", "Xanathar's Guide to Everything (XGE)", null, null, "Sabedoria", null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-xge-ceremony", "Cerimônia", 1, "Abjuração", "1 hora", "Toque", "V, S, M", "Instantânea", "Conforme a lista de classes da fonte oficial", "Você realiza um rito sagrado escolhido, como consagração, casamento ou funeral, com efeito mágico.", "Xanathar's Guide to Everything (XGE)", null, null, null, "Pode ser conjurada como ritual.", null),
        s("supp-xge-chaosbolt", "Raio do Caos", 1, "Evocação", "1 ação", "36 m", "V, S", "Instantânea", "Conforme a lista de classes da fonte oficial", "Você dispara um projétil de energia caótica cujo tipo de dano e possíveis ricochetes variam aleatoriamente.", "Xanathar's Guide to Everything (XGE)", null, "Ácido, Frio, Fogo, Energia, Elétrico, Veneno, Psíquico, Trovejante", null, null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-xge-charmmonster", "Enfeitiçar Monstro", 4, "Encantamento", "1 ação", "9 m", "V, S", "Até 1 hora", "Conforme a lista de classes da fonte oficial", "Você enfeitiça uma criatura, que passa a considerar você amigável temporariamente.", "Xanathar's Guide to Everything (XGE)", null, null, "Sabedoria", null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-xge-controlflames", "Controlar Chamas", 0, "Transmutação", "1 ação", "18 m", "S", "Instantânea ou Até 1 hora", "Conforme a lista de classes da fonte oficial", "Você altera uma chama não mágica, podendo ampliá-la, apagá-la, mudar sua luz ou formar imagens.", "Xanathar's Guide to Everything (XGE)", null, null, null, null, null),
        s("supp-xge-controlwinds", "Controlar Ventos", 5, "Transmutação", "1 ação", "90 m", "V, S", "Concentração, até 1 hora", "Conforme a lista de classes da fonte oficial", "Você controla o ar numa grande área e escolhe um efeito de vento que persiste enquanto mantiver a magia.", "Xanathar's Guide to Everything (XGE)", null, null, "Força", null, null),
        s("supp-xge-createbonfire", "Criar Fogueira", 0, "Conjuração", "1 ação", "18 m", "V, S", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Você cria uma fogueira mágica que queima criaturas que ocupem seu espaço.", "Xanathar's Guide to Everything (XGE)", null, "Fogo", "Destreza", null, null),
        s("supp-xge-createhomunculus", "Criar Homúnculo", 6, "Transmutação", "1 hora", "Toque", "V, S, M", "Instantânea", "Conforme a lista de classes da fonte oficial", "Você cria um homúnculo ligado a você, que pode atuar como servo e auxiliar mágico.", "Xanathar's Guide to Everything (XGE)", null, null, null, null, null),
        s("supp-xge-crownofstars", "Coroa Estelar", 7, "Evocação", "1 ação", "Pessoal", "V, S", "Até 1 hora", "Conforme a lista de classes da fonte oficial", "Sete orbes estelares orbitam sua cabeça e podem ser lançados contra alvos como projéteis radiantes.", "Xanathar's Guide to Everything (XGE)", null, "Radiante", null, null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-xge-dansemacabre", "Dança Macabra", 5, "Necromancia", "1 ação", "18 m", "V, S", "Concentração, até 1 hora", "Conforme a lista de classes da fonte oficial", "Você anima cadáveres próximos como mortos-vivos e os comanda durante a duração.", "Xanathar's Guide to Everything (XGE)", null, null, null, null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-xge-dawn", "Aurora", 5, "Evocação", "1 ação", "18 m", "V, S, M", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Uma coluna de luz solar ilumina a área e fere criaturas expostas a ela.", "Xanathar's Guide to Everything (XGE)", null, "Radiante", "Constituição", null, null),
        s("supp-xge-druidgrove", "Bosque Druídico", 6, "Abjuração", "10 minutos", "Toque", "V, S, M", "Até 24 horas", "Conforme a lista de classes da fonte oficial", "Você protege uma área natural com espíritos e efeitos defensivos da natureza.", "Xanathar's Guide to Everything (XGE)", null, null, null, null, null),
        s("supp-xge-dustdevil", "Demônio da Poeira", 2, "Conjuração", "1 ação", "18 m", "V, S, M", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Você invoca um redemoinho de poeira que fere e desloca criaturas próximas.", "Xanathar's Guide to Everything (XGE)", null, "Contundente", "Força", null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-xge-earthtremor", "Tremor Terrestre", 1, "Evocação", "1 ação", "3 m", "V, S", "Instantânea", "Conforme a lista de classes da fonte oficial", "Você provoca um tremor que derruba criaturas e torna o solo difícil de atravessar.", "Xanathar's Guide to Everything (XGE)", null, "Contundente", "Destreza", null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-xge-earthbind", "Prender à Terra", 2, "Transmutação", "1 ação", "90 m", "V", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Você prende uma criatura ao solo com faixas mágicas, reduzindo sua capacidade de voar.", "Xanathar's Guide to Everything (XGE)", null, null, "Força", null, null),
        s("supp-xge-elementalbane", "Flagelo Elemental", 4, "Transmutação", "1 ação", "27 m", "V, S", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Você amaldiçoa uma criatura, enfraquecendo sua proteção contra um tipo de dano elemental escolhido.", "Xanathar's Guide to Everything (XGE)", null, "Ácido, Frio, Fogo, Elétrico, Trovejante", "Constituição", null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-xge-enemiesabound", "Inimigos por Toda Parte", 3, "Encantamento", "1 ação", "36 m", "V, S", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Você embaralha a percepção de uma criatura, fazendo-a confundir aliados e inimigos.", "Xanathar's Guide to Everything (XGE)", null, null, "Inteligência", null, null),
        s("supp-xge-enervation", "Drenar Vitalidade", 5, "Necromancia", "1 ação", "18 m", "V, S", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Um tentáculo de trevas drena a força vital de um alvo e transfere parte da energia ao conjurador.", "Xanathar's Guide to Everything (XGE)", null, "Necrótico", "Destreza", null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-xge-eruptingearth", "Terra em Erupção", 3, "Transmutação", "1 ação", "36 m", "V, S, M", "Instantânea", "Conforme a lista de classes da fonte oficial", "O solo explode numa área, lançando pedras e causando dano contundente às criaturas atingidas.", "Xanathar's Guide to Everything (XGE)", null, "Contundente", "Destreza", null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-xge-farstep", "Passo Distante", 5, "Conjuração", "1 ação bônus", "Pessoal", "V", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Você se teleporta repetidamente para espaços desocupados que possa ver.", "Xanathar's Guide to Everything (XGE)", null, null, null, null, null),
        s("supp-xge-findgreatersteed", "Encontrar Montaria Superior", 4, "Conjuração", "10 minutos", "9 m", "V, S", "Instantânea", "Conforme a lista de classes da fonte oficial", "Você invoca o espírito de uma montaria poderosa, que assume uma forma escolhida.", "Xanathar's Guide to Everything (XGE)", null, null, null, null, null),
        s("supp-xge-flamearrows", "Flechas Flamejantes", 3, "Transmutação", "1 ação", "Toque", "V, S", "Concentração, até 1 hora", "Conforme a lista de classes da fonte oficial", "Você encanta munições de uma aljava; os projéteis atingem alvos com dano de fogo adicional.", "Xanathar's Guide to Everything (XGE)", null, "Fogo", null, null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-xge-frostbite", "Mordida Gélida", 0, "Evocação", "1 ação", "18 m", "V, S", "Instantânea", "Conforme a lista de classes da fonte oficial", "Uma crosta de frio atinge uma criatura, causa dano e prejudica seu próximo ataque com arma.", "Xanathar's Guide to Everything (XGE)", null, "Frio", "Constituição", null, null),
        s("supp-xge-guardianofnature", "Guardião da Natureza", 4, "Transmutação", "1 ação bônus", "Pessoal", "V", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Um espírito natural transforma você numa fera primitiva ou numa árvore colossal, concedendo benefícios de combate.", "Xanathar's Guide to Everything (XGE)", null, "Energia", null, null, null),
        s("supp-xge-gust", "Rajada", 0, "Transmutação", "1 ação", "9 m", "V, S", "Instantânea", "Conforme a lista de classes da fonte oficial", "Você comanda uma rajada breve para empurrar uma criatura ou mover um objeto leve.", "Xanathar's Guide to Everything (XGE)", null, null, "Força", null, null),
        s("supp-xge-healingspirit", "Espírito Curativo", 2, "Conjuração", "1 ação bônus", "18 m", "V, S", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Um espírito da natureza aparece e restaura os ferimentos de criaturas que passem por seu espaço.", "Xanathar's Guide to Everything (XGE)", null, null, null, null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-xge-holyweapon", "Arma Sagrada", 5, "Evocação", "1 ação bônus", "Toque", "V, S", "Concentração, até 1 hora", "Conforme a lista de classes da fonte oficial", "Você imbui uma arma com poder sagrado, acrescentando dano radiante aos ataques e permitindo uma explosão luminosa.", "Xanathar's Guide to Everything (XGE)", null, "Radiante", "Constituição", null, null),
        s("supp-xge-iceknife", "Faca de Gelo", 1, "Conjuração", "1 ação", "18 m", "S, M", "Instantânea", "Conforme a lista de classes da fonte oficial", "Você lança um estilhaço de gelo que explode, ferindo o alvo e criaturas próximas com frio.", "Xanathar's Guide to Everything (XGE)", null, "Frio, Perfurante", "Destreza", null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-xge-illusorydragon", "Dragão Ilusório", 8, "Ilusão", "1 ação", "36 m", "S", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Você manifesta um dragão ilusório gigantesco que aterroriza e ataca criaturas.", "Xanathar's Guide to Everything (XGE)", null, "Ácido, Frio, Fogo, Elétrico, Necrótico, Veneno", "Sabedoria, Inteligência", null, null),
        s("supp-xge-immolation", "Imolação", 5, "Evocação", "1 ação", "27 m", "V", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Chamas envolvem uma criatura, causando dano e mantendo-a queimando enquanto a magia durar.", "Xanathar's Guide to Everything (XGE)", null, "Fogo", "Destreza", null, null),
        s("supp-xge-infernalcalling", "Convocação Infernal", 5, "Conjuração", "1 minuto", "27 m", "V, S, M", "Concentração, até 1 hora", "Conforme a lista de classes da fonte oficial", "Você invoca um diabo dos Nove Infernos e tenta mantê-lo sob controle.", "Xanathar's Guide to Everything (XGE)", null, null, null, null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-xge-infestation", "Infestação", 0, "Conjuração", "1 ação", "9 m", "V, S, M", "Instantânea", "Conforme a lista de classes da fonte oficial", "Uma nuvem de parasitas atinge uma criatura, causando dano venenoso e podendo fazê-la se mover aleatoriamente.", "Xanathar's Guide to Everything (XGE)", null, "Veneno", "Constituição", null, null),
        s("supp-xge-investitureofflame", "Investidura das Chamas", 6, "Transmutação", "1 ação", "Pessoal", "V, S", "Concentração, até 10 minutos", "Conforme a lista de classes da fonte oficial", "Você se envolve em chamas que não o ferem e recebe poderes ofensivos e defensivos de fogo.", "Xanathar's Guide to Everything (XGE)", null, "Fogo", "Destreza", null, null),
        s("supp-xge-investitureofice", "Investidura do Gelo", 6, "Transmutação", "1 ação", "Pessoal", "V, S", "Concentração, até 10 minutos", "Conforme a lista de classes da fonte oficial", "Você se reveste de gelo, ganha proteção contra frio e capacidades ligadas à neve e ao congelamento.", "Xanathar's Guide to Everything (XGE)", null, "Frio", "Constituição", null, null),
        s("supp-xge-investitureofstone", "Investidura da Pedra", 6, "Transmutação", "1 ação", "Pessoal", "V, S", "Concentração, até 10 minutos", "Conforme a lista de classes da fonte oficial", "Pedras cobrem seu corpo, concedendo resistência e capacidade de manipular rocha.", "Xanathar's Guide to Everything (XGE)", null, null, "Destreza", null, null),
        s("supp-xge-investitureofwind", "Investidura do Vento", 6, "Transmutação", "1 ação", "Pessoal", "V, S", "Concentração, até 10 minutos", "Conforme a lista de classes da fonte oficial", "Ventos cercam seu corpo, dificultam ataques à distância e permitem voar.", "Xanathar's Guide to Everything (XGE)", null, "Contundente", "Constituição", null, null),
        s("supp-xge-invulnerability", "Invulnerabilidade", 9, "Abjuração", "1 ação", "Pessoal", "V, S, M", "Concentração, até 10 minutos", "Conforme a lista de classes da fonte oficial", "Você se torna imune a todo dano enquanto a magia permanecer ativa.", "Xanathar's Guide to Everything (XGE)", null, null, null, null, null),
        s("supp-xge-lifetransference", "Transferência de Vida", 3, "Necromancia", "1 ação", "9 m", "V, S", "Instantânea", "Conforme a lista de classes da fonte oficial", "Você sacrifica parte da própria vitalidade para restaurar uma quantidade maior de pontos de vida de outra criatura.", "Xanathar's Guide to Everything (XGE)", null, "Necrótico", null, null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-xge-maddeningdarkness", "Escuridão Enlouquecedora", 8, "Evocação", "1 ação", "45 m", "V, M", "Concentração, até 10 minutos", "Conforme a lista de classes da fonte oficial", "Uma esfera de escuridão mágica sufoca a luz e enlouquece criaturas que permanecem nela.", "Xanathar's Guide to Everything (XGE)", null, "Psíquico", "Sabedoria", null, null),
        s("supp-xge-maelstrom", "Vórtice Aquático", 5, "Evocação", "1 ação", "36 m", "V, S, M", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Um vórtice de água surge numa área, arrastando criaturas e dificultando sua movimentação.", "Xanathar's Guide to Everything (XGE)", null, "Contundente", "Força", null, null),
        s("supp-xge-magicstone", "Pedra Mágica", 0, "Transmutação", "1 ação bônus", "Toque", "V, S", "Até 1 minuto", "Conforme a lista de classes da fonte oficial", "Você imbui pequenas pedras com magia para que sejam arremessadas como projéteis mágicos.", "Xanathar's Guide to Everything (XGE)", null, "Contundente", null, null, null),
        s("supp-xge-masspolymorph", "Metamorfose em Massa", 9, "Transmutação", "1 ação", "36 m", "V, S, M", "Concentração, até 1 hora", "Conforme a lista de classes da fonte oficial", "Você transforma várias criaturas em novas formas, sujeitas às limitações da magia.", "Xanathar's Guide to Everything (XGE)", null, null, "Sabedoria", null, null),
        s("supp-xge-maximiliansearthengrasp", "Aperto Terrestre de Maximilian", 2, "Transmutação", "1 ação", "9 m", "V, S, M", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Uma mão de terra surge do solo para agarrar e esmagar uma criatura.", "Xanathar's Guide to Everything (XGE)", null, "Contundente", "Força", null, null),
        s("supp-xge-melfsminutemeteors", "Meteoros Minúsculos de Melf", 3, "Evocação", "1 ação", "Pessoal", "V, S, M", "Concentração, até 10 minutos", "Conforme a lista de classes da fonte oficial", "Pequenos meteoros orbitam você e podem ser lançados para explodir em pontos escolhidos.", "Xanathar's Guide to Everything (XGE)", null, "Fogo", "Destreza", null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-xge-mentalprison", "Prisão Mental", 6, "Ilusão", "1 ação", "18 m", "S", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Uma criatura é aprisionada numa cela ilusória que pune quem tenta atravessá-la ou resistir ao efeito.", "Xanathar's Guide to Everything (XGE)", null, "Psíquico", "Inteligência", null, null),
        s("supp-xge-mightyfortress", "Fortaleza Imponente", 8, "Conjuração", "1 minuto", "1.6 km", "V, S, M", "Instantânea", "Conforme a lista de classes da fonte oficial", "Uma fortaleza de pedra irrompe do chão, criando uma estrutura defensiva completa.", "Xanathar's Guide to Everything (XGE)", null, null, null, null, null),
        s("supp-xge-mindspike", "Espinho Mental", 2, "Adivinhação", "1 ação", "18 m", "S", "Concentração, até 1 hora", "Conforme a lista de classes da fonte oficial", "Você invade a mente de uma criatura, causando dano psíquico e permitindo rastrear sua localização.", "Xanathar's Guide to Everything (XGE)", null, "Psíquico", "Sabedoria", null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-xge-moldearth", "Moldar Terra", 0, "Transmutação", "1 ação", "9 m", "S", "Instantânea ou Até 1 hora", "Conforme a lista de classes da fonte oficial", "Você move, molda ou colore pequenas porções de terra e pedra.", "Xanathar's Guide to Everything (XGE)", null, null, null, null, null),
        s("supp-xge-negativeenergyflood", "Inundação de Energia Negativa", 5, "Necromancia", "1 ação", "18 m", "V, M", "Instantânea", "Conforme a lista de classes da fonte oficial", "Energia negativa atinge uma criatura, causando dano necrótico ou criando um morto-vivo se o alvo morrer.", "Xanathar's Guide to Everything (XGE)", null, "Necrótico", "Constituição", null, null),
        s("supp-xge-powerwordpain", "Palavra de Poder: Dor", 7, "Encantamento", "1 ação", "18 m", "V", "Instantânea", "Conforme a lista de classes da fonte oficial", "Uma palavra de poder provoca dor incapacitante numa criatura já enfraquecida.", "Xanathar's Guide to Everything (XGE)", null, null, "Constituição", null, null),
        s("supp-xge-primalsavagery", "Selvageria Primitiva", 0, "Transmutação", "1 ação", "Pessoal", "S", "Instantânea", "Conforme a lista de classes da fonte oficial", "Seus dentes ou unhas se transformam numa arma corrosiva para um ataque corpo a corpo.", "Xanathar's Guide to Everything (XGE)", null, "Ácido", null, null, null),
        s("supp-xge-primordialward", "Proteção Primordial", 6, "Abjuração", "1 ação", "Pessoal", "V, S", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Você ganha resistência a vários tipos de dano elemental e pode reagir para absorver energia recebida.", "Xanathar's Guide to Everything (XGE)", null, null, null, null, null),
        s("supp-xge-psychicscream", "Grito Psíquico", 9, "Encantamento", "1 ação", "27 m", "S", "Instantânea", "Conforme a lista de classes da fonte oficial", "Uma explosão psíquica atinge várias mentes, causando dano e podendo atordoar os alvos.", "Xanathar's Guide to Everything (XGE)", null, "Psíquico", "Inteligência", null, null),
        s("supp-xge-pyrotechnics", "Pirotecnia", 2, "Transmutação", "1 ação", "18 m", "V, S", "Instantânea", "Conforme a lista de classes da fonte oficial", "Você apaga uma chama não mágica e a transforma em fogos ofuscantes ou numa nuvem de fumaça.", "Xanathar's Guide to Everything (XGE)", null, null, "Constituição", null, null),
        s("supp-xge-scatter", "Dispersar", 6, "Conjuração", "1 ação", "9 m", "V", "Instantânea", "Conforme a lista de classes da fonte oficial", "Você teleporta várias criaturas para espaços desocupados escolhidos dentro dos limites da magia.", "Xanathar's Guide to Everything (XGE)", null, null, "Sabedoria", null, null),
        s("supp-xge-shadowblade", "Lâmina Sombria", 2, "Ilusão", "1 ação bônus", "Pessoal", "V, S", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Você cria uma espada de sombras que causa dano psíquico e pode ser usada em combate.", "Xanathar's Guide to Everything (XGE)", null, "Psíquico", null, null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-xge-shadowofmoil", "Sombra de Moil", 4, "Necromancia", "1 ação", "Pessoal", "V, S, M", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Sombras flamejantes obscurecem você e ferem criaturas que conseguem atingi-lo.", "Xanathar's Guide to Everything (XGE)", null, "Necrótico", null, null, null),
        s("supp-xge-shapewater", "Moldar Água", 0, "Transmutação", "1 ação", "9 m", "S", "Instantânea ou Até 1 hora", "Conforme a lista de classes da fonte oficial", "Você move, congela ou anima pequenas porções de água com efeitos simples.", "Xanathar's Guide to Everything (XGE)", null, null, null, null, null),
        s("supp-xge-sickeningradiance", "Radiação Nauseante", 4, "Evocação", "1 ação", "36 m", "V, S", "Concentração, até 10 minutos", "Conforme a lista de classes da fonte oficial", "Uma luz esverdeada se espalha pela área, irradiando energia nociva e causando exaustão.", "Xanathar's Guide to Everything (XGE)", null, "Radiante", "Constituição", null, null),
        s("supp-xge-skillempowerment", "Aprimorar Perícia", 5, "Transmutação", "1 ação", "Toque", "V, S", "Concentração, até 1 hora", "Conforme a lista de classes da fonte oficial", "Você concede a uma criatura domínio excepcional sobre uma perícia escolhida.", "Xanathar's Guide to Everything (XGE)", null, null, null, null, null),
        s("supp-xge-skywrite", "Escrita Celeste", 2, "Transmutação", "1 ação", "À vista", "V, S", "Concentração, até 1 hora", "Conforme a lista de classes da fonte oficial", "Palavras formadas por nuvens aparecem no céu e permanecem visíveis por algum tempo.", "Xanathar's Guide to Everything (XGE)", null, null, null, "Pode ser conjurada como ritual.", null),
        s("supp-xge-snare", "Armadilha", 1, "Abjuração", "1 minuto", "Toque", "S, M", "Até 8 horas", "Conforme a lista de classes da fonte oficial", "Você prepara um círculo mágico oculto que captura uma criatura que passe por ele.", "Xanathar's Guide to Everything (XGE)", null, null, "Destreza", null, null),
        s("supp-xge-snillocssnowballswarm", "Enxame de Bolas de Neve de Snilloc", 2, "Evocação", "1 ação", "27 m", "V, S, M", "Instantânea", "Conforme a lista de classes da fonte oficial", "Uma saraivada de bolas de neve mágicas explode numa área e causa dano de frio.", "Xanathar's Guide to Everything (XGE)", null, "Frio", "Destreza", null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-xge-soulcage", "Cárcere da Alma", 6, "Necromancia", "1 reação", "18 m", "V, S, M", "Até 8 horas", "Conforme a lista de classes da fonte oficial", "Você aprisiona a alma de um humanoide que acabou de morrer numa pequena gaiola mágica.", "Xanathar's Guide to Everything (XGE)", null, null, null, null, null),
        s("supp-xge-steelwindstrike", "Golpe do Vento de Aço", 5, "Conjuração", "1 ação", "9 m", "S, M", "Instantânea", "Conforme a lista de classes da fonte oficial", "Você desaparece num movimento veloz e ataca até cinco criaturas com golpes mágicos.", "Xanathar's Guide to Everything (XGE)", null, "Energia", null, null, null),
        s("supp-xge-stormsphere", "Esfera Tempestuosa", 4, "Evocação", "1 ação", "45 m", "V, S", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Uma esfera de ventos violentos prejudica criaturas e permite lançar relâmpagos contra alvos.", "Xanathar's Guide to Everything (XGE)", null, "Contundente, Elétrico", "Força", null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-xge-summongreaterdemon", "Invocar Demônio Maior", 4, "Conjuração", "1 ação", "18 m", "V, S, M", "Concentração, até 1 hora", "Conforme a lista de classes da fonte oficial", "Você invoca um demônio poderoso e tenta impor sua vontade à criatura.", "Xanathar's Guide to Everything (XGE)", null, null, "Carisma", null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-xge-summonlesserdemons", "Invocar Demônios Menores", 3, "Conjuração", "1 ação", "18 m", "V, S, M", "Concentração, até 1 hora", "Conforme a lista de classes da fonte oficial", "Você atrai vários demônios menores, que surgem de forma perigosa e pouco previsível.", "Xanathar's Guide to Everything (XGE)", null, null, null, null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-xge-synapticstatic", "Estática Sináptica", 5, "Encantamento", "1 ação", "36 m", "V, S", "Instantânea", "Conforme a lista de classes da fonte oficial", "Uma explosão psíquica atinge uma área e confunde a mente das criaturas afetadas.", "Xanathar's Guide to Everything (XGE)", null, "Psíquico", "Inteligência, Constituição", null, null),
        s("supp-xge-templeofthegods", "Templo dos Deuses", 7, "Conjuração", "1 hora", "36 m", "V, S, M", "Até 24 horas", "Conforme a lista de classes da fonte oficial", "Você ergue um templo mágico protegido, com efeitos sagrados e espaço para fiéis.", "Xanathar's Guide to Everything (XGE)", null, null, "Carisma", null, null),
        s("supp-xge-tenserstransformation", "Transformação de Tenser", 6, "Transmutação", "1 ação", "Pessoal", "V, S, M", "Concentração, até 10 minutos", "Conforme a lista de classes da fonte oficial", "Você se transforma num combatente sobrenatural, ganhando vigor e capacidades marciais.", "Xanathar's Guide to Everything (XGE)", null, "Energia", "Constituição", null, null),
        s("supp-xge-thunderstep", "Passo Trovejante", 3, "Conjuração", "1 ação", "27 m", "V", "Instantânea", "Conforme a lista de classes da fonte oficial", "Você se teleporta envolto num estrondo que fere criaturas próximas ao ponto de partida.", "Xanathar's Guide to Everything (XGE)", null, "Trovejante", "Constituição", null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-xge-thunderclap", "Estouro Trovejante", 0, "Evocação", "1 ação", "1.5 m", "S", "Instantânea", "Conforme a lista de classes da fonte oficial", "Um estrondo súbito explode ao seu redor e fere criaturas próximas.", "Xanathar's Guide to Everything (XGE)", null, "Trovejante", "Constituição", null, null),
        s("supp-xge-tidalwave", "Onda de Maré", 3, "Conjuração", "1 ação", "36 m", "V, S, M", "Instantânea", "Conforme a lista de classes da fonte oficial", "Uma onda de água desaba sobre uma área, causando dano e podendo derrubar criaturas.", "Xanathar's Guide to Everything (XGE)", null, "Contundente", "Destreza", null, null),
        s("supp-xge-tinyservant", "Servo Minúsculo", 3, "Transmutação", "1 minuto", "Toque", "V, S", "Até 8 horas", "Conforme a lista de classes da fonte oficial", "Você anima um objeto minúsculo e o transforma num servo obediente.", "Xanathar's Guide to Everything (XGE)", null, null, null, null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-xge-tollthedead", "Toque dos Mortos", 0, "Necromancia", "1 ação", "18 m", "V, S", "Instantânea", "Conforme a lista de classes da fonte oficial", "O som de um sino fúnebre fere uma criatura, causando dano maior se ela já estiver ferida.", "Xanathar's Guide to Everything (XGE)", null, "Necrótico", "Sabedoria", null, null),
        s("supp-xge-transmuterock", "Transmutar Rocha", 5, "Transmutação", "1 ação", "36 m", "V, S, M", "Permanente", "Conforme a lista de classes da fonte oficial", "Você transforma pedra em lama ou lama em pedra, remodelando o terreno.", "Xanathar's Guide to Everything (XGE)", null, "Contundente", "Força, Destreza", null, null),
        s("supp-xge-vitriolicsphere", "Esfera Vitriólica", 4, "Evocação", "1 ação", "45 m", "V, S, M", "Instantânea", "Conforme a lista de classes da fonte oficial", "Uma esfera de ácido explode numa área e corrói as criaturas atingidas.", "Xanathar's Guide to Everything (XGE)", null, "Ácido", "Destreza", null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-xge-walloflight", "Muralha de Luz", 5, "Evocação", "1 ação", "36 m", "V, S, M", "Concentração, até 10 minutos", "Conforme a lista de classes da fonte oficial", "Você cria uma muralha de luz radiante que fere, cega e pode disparar feixes.", "Xanathar's Guide to Everything (XGE)", null, "Radiante", "Constituição", null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-xge-wallofsand", "Muralha de Areia", 3, "Evocação", "1 ação", "27 m", "V, S, M", "Concentração, até 10 minutos", "Conforme a lista de classes da fonte oficial", "Uma muralha de areia giratória bloqueia a visão e dificulta a passagem.", "Xanathar's Guide to Everything (XGE)", null, null, null, null, null),
        s("supp-xge-wallofwater", "Muralha de Água", 3, "Evocação", "1 ação", "18 m", "V, S, M", "Concentração, até 10 minutos", "Conforme a lista de classes da fonte oficial", "Você ergue uma parede de água que interfere em projéteis e reduz certos efeitos de fogo.", "Xanathar's Guide to Everything (XGE)", null, null, null, null, null),
        s("supp-xge-wardingwind", "Vento Protetor", 2, "Evocação", "1 ação", "Pessoal", "V", "Concentração, até 10 minutos", "Conforme a lista de classes da fonte oficial", "Um vento protetor gira ao seu redor, dispersa gases e atrapalha ataques e sons.", "Xanathar's Guide to Everything (XGE)", null, null, null, null, null),
        s("supp-xge-waterysphere", "Esfera Aquática", 4, "Conjuração", "1 ação", "27 m", "V, S, M", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Você cria uma esfera de água que prende criaturas e pode movê-las.", "Xanathar's Guide to Everything (XGE)", null, null, "Força", null, null),
        s("supp-xge-whirlwind", "Redemoinho", 7, "Evocação", "1 ação", "90 m", "V, M", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Um redemoinho poderoso ergue criaturas e pode arremessá-las.", "Xanathar's Guide to Everything (XGE)", null, "Contundente", "Destreza, Força", null, null),
        s("supp-xge-wordofradiance", "Palavra Radiante", 0, "Evocação", "1 ação", "1.5 m", "V, M", "Instantânea", "Conforme a lista de classes da fonte oficial", "Uma palavra divina libera luz ardente que fere criaturas escolhidas próximas.", "Xanathar's Guide to Everything (XGE)", null, "Radiante", "Constituição", null, null),
        s("supp-xge-wrathofnature", "Ira da Natureza", 5, "Evocação", "1 ação", "36 m", "V, S", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Você desperta árvores, rochas e vegetação para atacar inimigos na área.", "Xanathar's Guide to Everything (XGE)", null, "Contundente, Cortante", "Destreza, Força", null, null),
        s("supp-xge-zephyrstrike", "Golpe de Zéfiro", 1, "Transmutação", "1 ação bônus", "Pessoal", "V", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Você se move sem provocar ataques de oportunidade e fortalece um golpe com velocidade sobrenatural.", "Xanathar's Guide to Everything (XGE)", null, "Energia", null, null, null),
        s("supp-tce-bladeofdisaster", "Lâmina do Desastre", 9, "Conjuração", "1 ação bônus", "18 m", "V, S", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Uma fenda planar em forma de lâmina ataca criaturas e objetos com cortes devastadores.", "Tasha's Cauldron of Everything (TCE)", null, "Energia", null, null, null),
        s("supp-tce-boomingblade", "Lâmina Trovejante", 0, "Evocação", "1 ação", "Raio de 1.5 m", "S, M", "Até 1 rodada", "Conforme a lista de classes da fonte oficial", "Você ataca com uma arma envolta em energia trovejante; o alvo sofre dano extra se se mover.", "Tasha's Cauldron of Everything (TCE)", "Raio de 1.5 m", "Trovejante", null, null, null),
        s("supp-tce-dreamoftheblueveil", "Sonho do Véu Azul", 7, "Conjuração", "10 minutos", "6 m", "V, S, M", "Até 6 horas", "Conforme a lista de classes da fonte oficial", "Você e aliados adormecem e viajam em sonho até outro mundo do Plano Material.", "Tasha's Cauldron of Everything (TCE)", null, null, null, null, null),
        s("supp-tce-greenflameblade", "Lâmina de Chama Verde", 0, "Evocação", "1 ação", "Raio de 1.5 m", "S, M", "Instantânea", "Conforme a lista de classes da fonte oficial", "Você ataca com uma arma flamejante e o fogo salta para outra criatura próxima.", "Tasha's Cauldron of Everything (TCE)", "Raio de 1.5 m", "Fogo", null, null, null),
        s("supp-tce-intellectfortress", "Fortaleza Intelectual", 3, "Abjuração", "1 ação", "9 m", "V", "Concentração, até 1 hora", "Conforme a lista de classes da fonte oficial", "Uma criatura recebe resistência a dano psíquico e vantagem em testes de resistência mentais.", "Tasha's Cauldron of Everything (TCE)", null, null, null, null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-tce-lightninglure", "Isca Relampejante", 0, "Evocação", "1 ação", "Raio de 4.5 m", "V", "Instantânea", "Conforme a lista de classes da fonte oficial", "Um chicote elétrico atinge uma criatura e pode puxá-la em sua direção.", "Tasha's Cauldron of Everything (TCE)", "Raio de 4.5 m", "Elétrico", "Força", null, null),
        s("supp-tce-mindsliver", "Farpas Mentais", 0, "Encantamento", "1 ação", "18 m", "V", "Até 1 rodada", "Conforme a lista de classes da fonte oficial", "Você injeta energia psíquica na mente do alvo, causando dano e prejudicando sua próxima resistência.", "Tasha's Cauldron of Everything (TCE)", null, "Psíquico", "Inteligência", null, null),
        s("supp-tce-spiritshroud", "Sudário Espiritual", 3, "Necromancia", "1 ação bônus", "Pessoal", "V, S", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Espíritos cercam você, fortalecendo seus ataques e dificultando a recuperação e o movimento de inimigos.", "Tasha's Cauldron of Everything (TCE)", null, "Radiante, Necrótico, Frio", null, null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-tce-summonaberration", "Invocar Aberração", 4, "Conjuração", "1 ação", "27 m", "V, S, M", "Concentração, até 1 hora", "Conforme a lista de classes da fonte oficial", "Você invoca um espírito aberrante que assume forma escolhida e luta sob suas ordens.", "Tasha's Cauldron of Everything (TCE)", null, null, null, null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-tce-summonbeast", "Invocar Fera", 2, "Conjuração", "1 ação", "27 m", "V, S, M", "Concentração, até 1 hora", "Conforme a lista de classes da fonte oficial", "Você invoca um espírito bestial que assume uma forma animal e luta ao seu lado.", "Tasha's Cauldron of Everything (TCE)", null, null, null, null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-tce-summoncelestial", "Invocar Celestial", 5, "Conjuração", "1 ação", "27 m", "V, S, M", "Concentração, até 1 hora", "Conforme a lista de classes da fonte oficial", "Você invoca um espírito celestial em forma angelical para auxiliá-lo em combate.", "Tasha's Cauldron of Everything (TCE)", null, null, null, null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-tce-summonconstruct", "Invocar Construto", 4, "Conjuração", "1 ação", "27 m", "V, S, M", "Concentração, até 1 hora", "Conforme a lista de classes da fonte oficial", "Você invoca um espírito construto que assume um corpo material e combate sob seu comando.", "Tasha's Cauldron of Everything (TCE)", null, null, null, null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-tce-summonelemental", "Invocar Elemental", 4, "Conjuração", "1 ação", "27 m", "V, S, M", "Concentração, até 1 hora", "Conforme a lista de classes da fonte oficial", "Você invoca um espírito elemental que assume a forma de um elemento escolhido.", "Tasha's Cauldron of Everything (TCE)", null, null, null, null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-tce-summonfey", "Invocar Feérico", 3, "Conjuração", "1 ação", "27 m", "V, S, M", "Concentração, até 1 hora", "Conforme a lista de classes da fonte oficial", "Você invoca um espírito feérico cuja personalidade e aparência afetam suas capacidades.", "Tasha's Cauldron of Everything (TCE)", null, null, null, null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-tce-summonfiend", "Invocar Ínfero", 6, "Conjuração", "1 ação", "27 m", "V, S, M", "Concentração, até 1 hora", "Conforme a lista de classes da fonte oficial", "Você invoca um espírito ínfero que assume uma forma demoníaca ou diabólica.", "Tasha's Cauldron of Everything (TCE)", null, null, null, null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-tce-summonshadowspawn", "Invocar Criatura das Sombras", 3, "Conjuração", "1 ação", "27 m", "V, S, M", "Concentração, até 1 hora", "Conforme a lista de classes da fonte oficial", "Você invoca uma criatura sombria moldada por emoções negativas.", "Tasha's Cauldron of Everything (TCE)", null, null, null, null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-tce-summonundead", "Invocar Morto-Vivo", 3, "Necromancia", "1 ação", "27 m", "V, S, M", "Concentração, até 1 hora", "Conforme a lista de classes da fonte oficial", "Você invoca um espírito morto-vivo que assume uma forma macabra escolhida.", "Tasha's Cauldron of Everything (TCE)", null, null, null, null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-tce-swordburst", "Explosão de Espadas", 0, "Conjuração", "1 ação", "Raio de 1.5 m", "V", "Instantânea", "Conforme a lista de classes da fonte oficial", "Lâminas espectrais giram ao seu redor e ferem criaturas próximas.", "Tasha's Cauldron of Everything (TCE)", "Raio de 1.5 m", "Energia", "Destreza", null, null),
        s("supp-tce-tashascausticbrew", "Mistura Cáustica de Tasha", 1, "Evocação", "1 ação", "Linha de 9 m", "V, S, M", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Você lança um jato de ácido em linha, cobrindo criaturas atingidas e corroendo-as.", "Tasha's Cauldron of Everything (TCE)", "Linha de 9 m", "Ácido", "Destreza", null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-tce-tashasmindwhip", "Chicote Mental de Tasha", 2, "Encantamento", "1 ação", "27 m", "V", "Até 1 rodada", "Conforme a lista de classes da fonte oficial", "Um ataque psíquico causa dano e limita as ações disponíveis ao alvo no próximo turno.", "Tasha's Cauldron of Everything (TCE)", null, "Psíquico", "Inteligência", null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-tce-tashasotherworldlyguise", "Disfarce Sobrenatural de Tasha", 6, "Transmutação", "1 ação bônus", "Pessoal", "V, S, M", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Você assume uma forma sobrenatural ligada aos planos superiores ou inferiores, recebendo capacidades de combate.", "Tasha's Cauldron of Everything (TCE)", null, null, null, null, null),
        s("supp-egw-darkstar", "Estrela Negra", 8, "Evocação", "1 ação", "45 m", "V, S, M", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Uma esfera de gravidade e escuridão abrange a área, esmagando e prendendo criaturas.", "Explorer's Guide to Wildemount (EGW)", null, "Energia", "Constituição", null, null),
        s("supp-egw-fortunesfavor", "Favor da Fortuna", 2, "Adivinhação", "1 minuto", "18 m", "V, S, M", "Até 1 hora", "Conforme a lista de classes da fonte oficial", "Você concede a uma criatura um fragmento de sorte que pode ser gasto para repetir uma rolagem.", "Explorer's Guide to Wildemount (EGW)", null, null, null, null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-egw-giftofalacrity", "Dádiva da Alacridade", 1, "Adivinhação", "1 minuto", "Toque", "V, S", "Até 8 horas", "Conforme a lista de classes da fonte oficial", "Você toca uma criatura e melhora sua prontidão, acrescentando bônus às rolagens de iniciativa.", "Explorer's Guide to Wildemount (EGW)", null, null, null, null, null),
        s("supp-egw-gravityfissure", "Fissura Gravitacional", 6, "Evocação", "1 ação", "Linha de 30 m", "V, S, M", "Instantânea", "Conforme a lista de classes da fonte oficial", "Uma fissura de energia gravitacional atravessa uma linha e esmaga criaturas no caminho.", "Explorer's Guide to Wildemount (EGW)", "Linha de 30 m", "Energia", "Constituição", null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-egw-gravitysinkhole", "Sumidouro Gravitacional", 4, "Evocação", "1 ação", "36 m", "V, S, M", "Instantânea", "Conforme a lista de classes da fonte oficial", "Uma esfera de gravidade intensa puxa criaturas para o centro e as esmaga.", "Explorer's Guide to Wildemount (EGW)", null, "Energia", "Constituição", null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-egw-immovableobject", "Objeto Imóvel", 2, "Transmutação", "1 ação", "Toque", "V, S, M", "Até 1 hora", "Conforme a lista de classes da fonte oficial", "Você fixa magicamente um objeto no espaço, tornando-o extremamente difícil de mover.", "Explorer's Guide to Wildemount (EGW)", null, null, null, null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-egw-magnifygravity", "Ampliar Gravidade", 1, "Transmutação", "1 ação", "18 m", "V, S", "Até 1 rodada", "Conforme a lista de classes da fonte oficial", "A gravidade aumenta momentaneamente numa área, ferindo e dificultando o movimento das criaturas.", "Explorer's Guide to Wildemount (EGW)", null, "Energia", "Constituição", null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-egw-pulsewave", "Onda Pulsante", 3, "Evocação", "1 ação", "Cone de 9 m", "V, S", "Instantânea", "Conforme a lista de classes da fonte oficial", "Uma onda de pressão empurra ou puxa criaturas e objetos numa área em forma de cone.", "Explorer's Guide to Wildemount (EGW)", "Cone de 9 m", "Energia", "Constituição", null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-egw-ravenousvoid", "Vazio Voraz", 9, "Evocação", "1 ação", "300 m", "V, S, M", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Você cria uma esfera gravitacional devastadora que atrai e comprime tudo ao redor.", "Explorer's Guide to Wildemount (EGW)", null, "Energia", "Força", null, null),
        s("supp-egw-realitybreak", "Ruptura da Realidade", 8, "Conjuração", "1 ação", "18 m", "V, S, M", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Você rompe barreiras da realidade e submete uma criatura a distorções temporais e dimensionais.", "Explorer's Guide to Wildemount (EGW)", null, "Psíquico, Energia, Frio", "Sabedoria, Destreza", null, null),
        s("supp-egw-sappingsting", "Ferroada Debilitante", 0, "Necromancia", "1 ação", "9 m", "V, S", "Instantânea", "Conforme a lista de classes da fonte oficial", "Um ferrão de energia necromântica drena vitalidade e pode derrubar o alvo.", "Explorer's Guide to Wildemount (EGW)", null, "Necrótico", "Constituição", null, null),
        s("supp-egw-temporalshunt", "Desvio Temporal", 5, "Transmutação", "1 reação", "36 m", "V, S", "Até 1 rodada", "Conforme a lista de classes da fonte oficial", "Você remove uma criatura por um instante do fluxo temporal, fazendo um ataque ou magia errar.", "Explorer's Guide to Wildemount (EGW)", null, null, "Sabedoria", null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-egw-tetheressence", "Vínculo Essencial", 7, "Necromancia", "1 ação", "18 m", "V, S, M", "Concentração, até 1 hora", "Conforme a lista de classes da fonte oficial", "Você liga duas criaturas por um vínculo mágico que compartilha efeitos entre elas.", "Explorer's Guide to Wildemount (EGW)", null, null, "Constituição", null, null),
        s("supp-egw-timeravage", "Devastação Temporal", 9, "Necromancia", "1 ação", "27 m", "V, S, M", "Instantânea", "Conforme a lista de classes da fonte oficial", "Você força uma criatura a sofrer envelhecimento acelerado e devastação física.", "Explorer's Guide to Wildemount (EGW)", null, "Necrótico", "Constituição", null, null),
        s("supp-egw-wristpocket", "Bolso Dimensional", 2, "Conjuração", "1 ação", "Pessoal", "S", "Concentração, até 1 hora", "Conforme a lista de classes da fonte oficial", "Você guarda um objeto pequeno numa dimensão extradimensional ligada à sua mão.", "Explorer's Guide to Wildemount (EGW)", null, null, null, "Pode ser conjurada como ritual.", null),
        s("supp-ftd-ashardalonsstride", "Passada de Ashardalon", 3, "Transmutação", "1 ação bônus", "Pessoal", "V, S", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Chamas dracônicas envolvem seus passos, aumentam sua velocidade e queimam criaturas próximas.", "Fizban's Treasury of Dragons (FTD)", null, "Fogo", null, null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-ftd-draconictransformation", "Transformação Dracônica", 7, "Transmutação", "1 ação bônus", "Pessoal", "V, S, M", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Você assume aspectos de dragão, ganhando sentidos, voo e um sopro de energia.", "Fizban's Treasury of Dragons (FTD)", null, "Energia", "Destreza", null, null),
        s("supp-ftd-fizbansplatinumshield", "Escudo de Platina de Fizban", 6, "Abjuração", "1 ação bônus", "18 m", "V, S, M", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Um escudo prateado protege uma criatura, oferecendo defesas dracônicas e uma reação protetora.", "Fizban's Treasury of Dragons (FTD)", null, null, null, null, null),
        s("supp-ftd-nathairsmischief", "Travessura de Nathair", 2, "Ilusão", "1 ação", "18 m", "S, M", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Você preenche uma área com magia feérica e dracônica, produzindo efeitos aleatórios e imprevisíveis.", "Fizban's Treasury of Dragons (FTD)", null, null, "Destreza, Sabedoria", null, null),
        s("supp-ftd-raulothimspsychiclance", "Lança Psíquica de Raulothim", 4, "Encantamento", "1 ação", "36 m", "V", "Instantânea", "Conforme a lista de classes da fonte oficial", "Uma lança psíquica atinge uma criatura, causando dano mental e podendo incapacitá-la.", "Fizban's Treasury of Dragons (FTD)", null, "Psíquico", "Inteligência", null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-ftd-rimesbindingice", "Gelo Restritivo de Rime", 2, "Evocação", "1 ação", "Cone de 9 m", "S, M", "Instantânea", "Conforme a lista de classes da fonte oficial", "Um cone de frio causa dano e prende criaturas numa camada de gelo.", "Fizban's Treasury of Dragons (FTD)", "Cone de 9 m", "Frio", "Constituição", null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-ftd-summondraconicspirit", "Invocar Espírito Dracônico", 5, "Conjuração", "1 ação", "18 m", "V, S, M", "Concentração, até 1 hora", "Conforme a lista de classes da fonte oficial", "Você invoca o espírito de um dragão para lutar ao seu lado.", "Fizban's Treasury of Dragons (FTD)", null, null, "Destreza", null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-ggr-encodethoughts", "Codificar Pensamentos", 0, "Encantamento", "1 ação", "Pessoal", "S", "Até 8 horas", "Conforme a lista de classes da fonte oficial", "Você retira uma memória ou ideia da mente e a transforma num fio de pensamento visível e transferível.", "Guildmasters' Guide to Ravnica (GGR)", null, null, null, null, null),
        s("supp-ai-distortvalue", "Distorcer Valor", 1, "Ilusão", "1 minuto", "Toque", "V", "Até 8 horas", "Conforme a lista de classes da fonte oficial", "Você altera a aparência de um objeto para influenciar sua avaliação de valor.", "Acquisitions Incorporated (AI)", null, null, null, null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-ai-fastfriends", "Amigos Rápidos", 3, "Encantamento", "1 ação", "9 m", "V", "Concentração, até 1 hora", "Conforme a lista de classes da fonte oficial", "Você influencia um humanoide para que ele coopere com uma tarefa durante a magia.", "Acquisitions Incorporated (AI)", null, null, "Sabedoria", null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-ai-giftofgab", "Dom da Lábia", 2, "Encantamento", "1 reação", "Pessoal", "V, S, R", "Instantânea", "Conforme a lista de classes da fonte oficial", "Você altera as lembranças recentes de ouvintes para ocultar o que acabou de dizer.", "Acquisitions Incorporated (AI)", null, null, null, null, null),
        s("supp-ai-incitegreed", "Incitar Ganância", 3, "Encantamento", "1 ação", "9 m", "V, S, M", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Uma joia mágica desperta cobiça em criaturas que veem você, atraindo sua atenção e obediência.", "Acquisitions Incorporated (AI)", null, null, "Sabedoria", null, null),
        s("supp-ai-jimsglowingcoin", "Moeda Brilhante de Jim", 2, "Encantamento", "1 ação", "18 m", "S, M, R", "Até 1 minuto", "Conforme a lista de classes da fonte oficial", "Você lança uma moeda brilhante que distrai e pode atrair criaturas para um ponto.", "Acquisitions Incorporated (AI)", null, null, "Sabedoria", null, null),
        s("supp-ai-jimsmagicmissile", "Míssil Mágico de Jim", 1, "Evocação", "1 ação", "36 m", "V, S, R", "Instantânea", "Conforme a lista de classes da fonte oficial", "Você lança projéteis mágicos imprevisíveis que causam dano e podem ricochetear.", "Acquisitions Incorporated (AI)", null, "Energia", null, null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-ai-motivationalspeech", "Discurso Motivacional", 3, "Encantamento", "1 minuto", "18 m", "V", "Até 1 hora", "Conforme a lista de classes da fonte oficial", "Você inspira aliados com palavras mágicas, concedendo vigor temporário e proteção mental.", "Acquisitions Incorporated (AI)", null, null, null, null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-aag-airbubble", "Bolha de Ar", 2, "Conjuração", "1 ação", "18 m", "S", "Até 24 horas", "Conforme a lista de classes da fonte oficial", "Uma bolha de ar fresco envolve a cabeça de uma criatura e permite respirar em ambientes sem ar.", "Astral Adventurer's Guide (AAG)", null, null, null, null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-aag-createspelljamminghelm", "Criar Leme de Navegação", 5, "Transmutação", "1 ação", "Toque", "V, S, M", "Instantânea", "Conforme a lista de classes da fonte oficial", "Você transforma uma cadeira em um leme mágico capaz de conduzir uma nave spelljamming.", "Astral Adventurer's Guide (AAG)", null, null, null, null, null),
        s("supp-bmt-antagonize", "Antagonizar", 3, "Encantamento", "1 ação", "9 m", "V, S, M", "Instantânea", "Conforme a lista de classes da fonte oficial", "Você provoca uma criatura com magia, causando dano psíquico e forçando-a a direcionar sua hostilidade.", "The Book of Many Things (BMT)", null, "Psíquico", "Sabedoria", null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-bmt-spiritofdeath", "Espírito da Morte", 4, "Necromancia", "1 ação", "18 m", "V, S, M", "Concentração, até 1 hora", "Conforme a lista de classes da fonte oficial", "Você invoca um espírito que personifica a morte e luta usando um bloco de estatísticas próprio.", "The Book of Many Things (BMT)", null, null, null, null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-bmt-sprayofcards", "Leque de Cartas", 2, "Conjuração", "1 ação", "Cone de 4.5 m", "V, S, M", "Instantânea", "Conforme a lista de classes da fonte oficial", "Um cone de cartas espectrais corta e confunde criaturas na área.", "The Book of Many Things (BMT)", "Cone de 4.5 m", "Energia", "Destreza", null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-scc-borrowedknowledge", "Conhecimento Emprestado", 2, "Adivinhação", "1 ação", "Pessoal", "V, S, M", "Até 1 hora", "Conforme a lista de classes da fonte oficial", "Você recebe temporariamente proficiência numa perícia na qual não é proficiente.", "Strixhaven: A Curriculum of Chaos (SCC)", null, null, null, null, null),
        s("supp-scc-kineticjaunt", "Passo Cinético", 2, "Transmutação", "1 ação bônus", "Pessoal", "S", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Seus movimentos tornam-se fluidos e acrobáticos, permitindo atravessar espaços e evitar obstáculos.", "Strixhaven: A Curriculum of Chaos (SCC)", null, "Energia", null, null, null),
        s("supp-scc-silverybarbs", "Farpas Prateadas", 1, "Encantamento", "1 reação", "18 m", "V", "Instantânea", "Conforme a lista de classes da fonte oficial", "Você interfere numa rolagem bem-sucedida e concede a uma criatura aliada uma oportunidade de sorte.", "Strixhaven: A Curriculum of Chaos (SCC)", null, null, null, null, null),
        s("supp-scc-vortexwarp", "Distorção de Vórtice", 2, "Conjuração", "1 ação", "27 m", "V, S", "Instantânea", "Conforme a lista de classes da fonte oficial", "Você dobra o espaço para teleportar uma criatura para outro ponto dentro do alcance.", "Strixhaven: A Curriculum of Chaos (SCC)", null, null, "Constituição", null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-scc-witherandbloom", "Murchar e Florescer", 2, "Necromancia", "1 ação", "18 m", "V, S, M", "Instantânea", "Conforme a lista de classes da fonte oficial", "Energia de morte fere criaturas numa área, enquanto você pode restaurar a vitalidade de um aliado.", "Strixhaven: A Curriculum of Chaos (SCC)", null, "Necrótico", "Constituição", null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-idrotf-createmagen", "Criar Magen", 7, "Transmutação", "1 hora", "Toque", "V, S, M", "Instantânea", "Conforme a lista de classes da fonte oficial", "Você anima um corpo artificial e cria um magen obediente.", "Icewind Dale: Rime of the Frostmaiden (IDRotF)", null, null, null, null, null),
        s("supp-idrotf-frostfingers", "Dedos Gélidos", 1, "Evocação", "1 ação", "Cone de 4.5 m", "V, S", "Instantânea", "Conforme a lista de classes da fonte oficial", "Um cone de frio gélido atinge criaturas à sua frente.", "Icewind Dale: Rime of the Frostmaiden (IDRotF)", "Cone de 4.5 m", "Frio", "Constituição", null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-llk-flockoffamiliars", "Bando de Familiares", 2, "Conjuração", "1 minuto", "Toque", "V, S", "Concentração, até 1 hora", "Conforme a lista de classes da fonte oficial", "Você invoca temporariamente três familiares espirituais em formas animais.", "Lost Laboratory of Kwalish (LLK)", null, null, null, null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-llk-galdersspeedycourier", "Mensageiro Veloz de Galder", 4, "Conjuração", "1 ação", "3 m", "V, S, M (25 PO em moedas ou minerais equivalentes, consumidos)", "Até 10 minutos", "Conforme a lista de classes da fonte oficial", "Você invoca um elemental do ar que transporta rapidamente uma mensagem, objeto ou carga pequena.", "Lost Laboratory of Kwalish (LLK)", null, null, null, null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-llk-galderstower", "Torre de Galder", 3, "Conjuração", "10 minutos", "9 m", "V, S, M", "Até 24 horas", "Conforme a lista de classes da fonte oficial", "Você conjura uma torre de vários andares com espaço protegido para descanso e abrigo.", "Lost Laboratory of Kwalish (LLK)", null, null, null, null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-sato-gateseal", "Selo de Portal", 4, "Abjuração", "1 minuto", "18 m", "V, S, M", "Até 24 horas", "Conforme a lista de classes da fonte oficial", "Você fortalece os limites planares de uma área, fechando portais e impedindo sua abertura.", "Planescape: Sigil and the Outlands (SatO)", null, null, null, null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-sato-warpsense", "Sentir Portais", 2, "Adivinhação", "1 ação", "Pessoal", "V, S, M", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Você detecta a presença e a localização aproximada de portais próximos, mesmo que estejam inativos.", "Planescape: Sigil and the Outlands (SatO)", null, null, null, null, null)
    )
    return if (edition == "5.5e") entries.filterNot { it.id.substringAfterLast("-") in setOf(
        "catnap", "enervation", "illusorydragon", "invulnerability",
        "negativeenergyflood", "powerwordpain", "witherandbloom", "bladeofdisaster"
    ) } else entries
}

private fun nextSpellBatch26(edition: String): List<LibrarySpell> {
    if (edition != "5.5e") return emptyList()
    fun s(
        id: String, n: String, l: Int, school: String, time: String, range: String,
        comp: String, dur: String, classes: String, desc: String, source: String,
        area: String? = null, damage: String? = null, save: String? = null,
        rules: String? = null, up: String? = null
    ) = LibrarySpell(
        id = id, name = n, level = l, school = school, castingTime = time,
        range = range, components = comp, duration = dur, classes = classes,
        description = desc, source = source, areaOfEffect = area,
        damageOrHealing = damage, savingThrow = save, mechanics = rules,
        higherLevels = up
    )
    return listOf(
        s("supp-au-auraofevasion", "Aura de Evasão", 7, "Abjuração", "1 ação", "Emanação de 9 m", "V, S", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Uma aura acelera reflexos e concede proteção a você e aliados contra efeitos que exigem testes de Destreza.", "Arcana Unleashed (2026)", "Emanação de 9 m", null, "Destreza", null, null),
        s("supp-au-battlefamiliar", "Familiar de Batalha", 2, "Conjuração", "1 ação", "3 m", "V, S, M", "Até 1 hora", "Conforme a lista de classes da fonte oficial", "Você invoca um familiar celestial, feérico ou ínfero mais preparado para auxiliar em combate.", "Arcana Unleashed (2026)", null, null, null, null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-au-catnap", "Sesta Mágica", 3, "Encantamento", "1 ação", "9 m", "S, M", "Até 10 minutos", "Conforme a lista de classes da fonte oficial", "Até três criaturas voluntárias adormecem por um breve período, podendo concluir um descanso curto.", "Arcana Unleashed (2026)", null, null, null, null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-au-detonate", "Detonar", 9, "Evocação", "1 ação", "150 m", "V, S, M", "Instantânea", "Conforme a lista de classes da fonte oficial", "Você implanta uma semente explosiva numa criatura, que detona e espalha energia flamejante.", "Arcana Unleashed (2026)", null, "Fogo", "Constituição, Destreza", null, null),
        s("supp-au-disruptivetune", "Melodia Disruptiva", 2, "Abjuração", "1 ação", "36 m", "V, S", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Uma melodia perturbadora quebra a concentração e prejudica a resistência de criaturas na área.", "Arcana Unleashed (2026)", null, null, "Constituição", null, null),
        s("supp-au-distorteddistance", "Distância Distorcida", 4, "Ilusão", "1 ação", "36 m", "V, S", "Concentração, até 10 minutos", "Conforme a lista de classes da fonte oficial", "Você distorce distâncias numa região, confundindo deslocamento e percepção espacial de criaturas.", "Arcana Unleashed (2026)", null, "Psíquico", "Inteligência", null, null),
        s("supp-au-duelingground", "Campo de Duelo", 2, "Abjuração", "10 minutos", "Toque", "V, S, M", "Até 1 hora", "Conforme a lista de classes da fonte oficial", "Você cria uma arena mágica que estabelece condições especiais para um duelo entre criaturas.", "Arcana Unleashed (2026)", null, null, null, "Pode ser conjurada como ritual.", "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-au-enervation", "Drenar Vitalidade", 5, "Necromancia", "1 ação", "18 m", "V, S", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Um tentáculo de trevas drena a força vital de um alvo e transfere parte da energia ao conjurador.", "Arcana Unleashed (2026)", null, "Necrótico", "Destreza", null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-au-entrancingmirrors", "Espelhos Fascinantes", 8, "Ilusão", "1 ação", "27 m", "V, S, M", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Espelhos ilusórios confundem criaturas e podem prendê-las em reflexos enganosos.", "Arcana Unleashed (2026)", null, "Psíquico", "Inteligência", null, null),
        s("supp-au-festeringblast", "Explosão Supurante", 4, "Necromancia", "1 ação", "Linha de 18 m", "V, S", "Até 1 minuto", "Conforme a lista de classes da fonte oficial", "Uma linha de miasma necromântico causa dano e enfraquece criaturas atingidas.", "Arcana Unleashed (2026)", "Linha de 18 m", "Necrótico, Veneno", "Constituição", null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-au-fracturedawareness", "Percepção Fraturada", 7, "Adivinhação", "1 ação", "36 m", "V, S", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Visões conflitantes de futuros possíveis confundem uma criatura e prejudicam sua percepção.", "Arcana Unleashed (2026)", null, "Psíquico", "Inteligência", null, null),
        s("supp-au-graveground", "Solo Sepulcral", 5, "Necromancia", "1 ação", "36 m", "V, S, M", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Mãos esqueléticas emergem do solo, causando dano e dificultando o movimento numa área.", "Arcana Unleashed (2026)", null, "Necrótico", "Força", null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-au-hindsight", "Visão do Passado", 9, "Adivinhação", "10 minutos", "150 m", "V, S, M", "Concentração, até 1 hora", "Conforme a lista de classes da fonte oficial", "Você observa visões de acontecimentos ocorridos no local durante os últimos dez anos.", "Arcana Unleashed (2026)", null, null, null, null, null),
        s("supp-au-illusorydragon", "Dragão Ilusório", 8, "Ilusão", "1 ação", "36 m", "S", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Você manifesta um dragão ilusório gigantesco que aterroriza e ataca criaturas.", "Arcana Unleashed (2026)", null, "Ácido, Frio, Fogo, Elétrico, Necrótico, Veneno", "Inteligência, Sabedoria", null, null),
        s("supp-au-inflictdoubt", "Instilar Dúvida", 3, "Encantamento", "1 ação", "36 m", "V, S", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Você planta dúvida na mente de uma criatura, prejudicando suas jogadas e decisões.", "Arcana Unleashed (2026)", null, null, "Sabedoria", null, null),
        s("supp-au-invulnerability", "Invulnerabilidade", 9, "Abjuração", "1 ação", "Pessoal", "V, S, M", "Concentração, até 10 minutos", "Conforme a lista de classes da fonte oficial", "Você se torna imune a todo dano enquanto a magia permanecer ativa.", "Arcana Unleashed (2026)", null, null, null, null, null),
        s("supp-au-ironbody", "Corpo de Ferro", 8, "Transmutação", "1 ação", "Toque", "V, S, M", "Concentração, até 1 hora", "Conforme a lista de classes da fonte oficial", "Uma criatura voluntária transforma-se em metal vivo e recebe defesas extraordinárias.", "Arcana Unleashed (2026)", null, null, null, null, null),
        s("supp-au-lightningring", "Anel Relampejante", 8, "Evocação", "1 ação bônus", "Emanação de 3 m", "V, S, M", "Concentração, até 10 minutos", "Conforme a lista de classes da fonte oficial", "Um anel de eletricidade cerca você e descarrega relâmpagos contra criaturas próximas.", "Arcana Unleashed (2026)", "Emanação de 3 m", "Elétrico, Trovejante", "Constituição, Destreza", null, null),
        s("supp-au-momentofprescience", "Momento de Presciência", 8, "Adivinhação", "1 reação", "Pessoal", "V, S", "Instantânea", "Conforme a lista de classes da fonte oficial", "Sua intuição mágica transforma uma falha decisiva numa rolagem perfeita ou faz um ataque errar.", "Arcana Unleashed (2026)", null, null, null, null, null),
        s("supp-au-mordenkainenslucubration", "Lucubração de Mordenkainen", 5, "Adivinhação", "1 ação", "Pessoal", "V, S", "Instantânea", "Conforme a lista de classes da fonte oficial", "Você recupera espaços de magia já gastos, dentro dos limites definidos pela magia.", "Arcana Unleashed (2026)", null, null, null, null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-au-negativeenergyflood", "Inundação de Energia Negativa", 5, "Necromancia", "1 ação", "18 m", "V, M", "Instantânea", "Conforme a lista de classes da fonte oficial", "Energia negativa atinge uma criatura, causando dano necrótico ou criando um morto-vivo se o alvo morrer.", "Arcana Unleashed (2026)", null, "Necrótico", "Constituição", null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-au-powerwordpain", "Palavra de Poder: Dor", 7, "Encantamento", "1 ação", "18 m", "V", "Até 1 minuto", "Conforme a lista de classes da fonte oficial", "Uma palavra de poder provoca dor incapacitante numa criatura já enfraquecida.", "Arcana Unleashed (2026)", null, "Energia", "Constituição", null, null),
        s("supp-au-reweavefate", "Recompor o Destino", 7, "Adivinhação", "1 reação", "18 m", "S", "Instantânea", "Conforme a lista de classes da fonte oficial", "Você altera um fio do destino e permite que uma criatura repita uma rolagem que falhou.", "Arcana Unleashed (2026)", null, null, null, null, null),
        s("supp-au-spiritlantern", "Lanterna Espiritual", 5, "Necromancia", "1 ação", "Pessoal", "V, S, M", "Até 10 minutos", "Conforme a lista de classes da fonte oficial", "Uma lanterna espectral captura fragmentos de almas de inimigos que morrem nas proximidades.", "Arcana Unleashed (2026)", null, "Necrótico", "Constituição", null, null),
        s("supp-au-summondinosaur", "Invocar Dinossauro", 6, "Conjuração", "1 ação", "27 m", "V, S, M", "Concentração, até 1 hora", "Conforme a lista de classes da fonte oficial", "Você invoca o espírito de um dinossauro ancestral em forma escolhida para lutar por você.", "Arcana Unleashed (2026)", null, null, null, null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-au-summonplant", "Invocar Planta", 5, "Conjuração", "1 ação", "27 m", "V, S, M", "Concentração, até 1 hora", "Conforme a lista de classes da fonte oficial", "Você invoca o espírito de uma planta animada, que combate usando uma forma escolhida.", "Arcana Unleashed (2026)", null, null, null, null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-au-transfix", "Fixar", 7, "Encantamento", "1 ação", "Pessoal", "V, S", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Uma aparência sobrenatural fascina uma criatura e a prende num estado de encantamento.", "Arcana Unleashed (2026)", null, "Psíquico", "Carisma", null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-au-uncertainfooting", "Passos Incertos", 2, "Ilusão", "1 ação", "36 m", "V, S, M", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Obstáculos ilusórios confundem criaturas e prejudicam seu deslocamento.", "Arcana Unleashed (2026)", null, null, "Inteligência", null, null),
        s("supp-au-visionofelapsingeons", "Visão das Eras Passageiras", 9, "Ilusão", "1 ação", "36 m", "V, S", "Até 1 minuto", "Conforme a lista de classes da fonte oficial", "Uma criatura acredita ver eras passando ao redor, sofrendo dano psíquico e efeitos debilitantes.", "Arcana Unleashed (2026)", null, "Psíquico", "Inteligência", null, null),
        s("supp-au-wailofthebanshee", "Lamento da Banshee", 9, "Necromancia", "1 ação", "18 m", "V", "Instantânea", "Conforme a lista de classes da fonte oficial", "Um grito sobrenatural pode matar criaturas enfraquecidas e ferir gravemente as demais.", "Arcana Unleashed (2026)", null, "Psíquico", "Constituição", null, null),
        s("supp-au-wavesofexhaustion", "Ondas de Exaustão", 5, "Necromancia", "1 ação bônus", "Cone de 18 m", "V, S, M", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Uma onda de energia cinzenta atinge criaturas e acumula níveis de exaustão.", "Arcana Unleashed (2026)", "Cone de 18 m", null, "Constituição", null, null),
        s("supp-au-witherandbloom", "Murchar e Florescer", 2, "Necromancia", "1 ação", "18 m", "V, S, M", "Instantânea", "Conforme a lista de classes da fonte oficial", "Energia de morte fere criaturas numa área, enquanto você pode restaurar a vitalidade de um aliado.", "Arcana Unleashed (2026)", null, "Necrótico", "Constituição", null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-au-zoneofamicability", "Zona de Amabilidade", 4, "Encantamento", "1 ação", "Emanação de 18 m", "V, S", "Até 10 minutos", "Conforme a lista de classes da fonte oficial", "Uma aura facilita interações sociais e melhora a chance de influenciar criaturas.", "Arcana Unleashed (2026)", "Emanação de 18 m", null, null, null, null),
        s("supp-frhof-alustrielsmooncloak", "Manto Lunar de Alustriel", 5, "Abjuração", "1 ação", "Emanação de 6 m", "V, S, M", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Uma aura de luar protege aliados próximos contra dano de frio, eletricidade e radiante.", "Forgotten Realms: Heroes of Faerûn (2025)", "Emanação de 6 m", null, null, null, null),
        s("supp-frhof-backlash", "Retaliação", 4, "Abjuração", "1 reação", "18 m", "V", "Instantânea", "Conforme a lista de classes da fonte oficial", "Você reduz o dano recebido e pode devolver parte da energia ao agressor.", "Forgotten Realms: Heroes of Faerûn (2025)", null, "Energia", "Constituição", null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-frhof-bladeofdisaster", "Lâmina do Desastre", 9, "Conjuração", "1 ação bônus", "18 m", "V, S", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Uma fenda planar em forma de lâmina ataca criaturas e objetos com cortes devastadores.", "Forgotten Realms: Heroes of Faerûn (2025)", null, "Energia", null, null, null),
        s("supp-frhof-cacophonicshield", "Escudo Cacofônico", 3, "Evocação", "1 ação", "Emanação de 3 m", "V, S", "Concentração, até 10 minutos", "Conforme a lista de classes da fonte oficial", "Reverberações trovejantes cercam você e ferem criaturas que se aproximem.", "Forgotten Realms: Heroes of Faerûn (2025)", "Emanação de 3 m", "Trovejante", "Constituição", null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-frhof-conjureconstructs", "Conjurar Construtos", 3, "Conjuração", "1 ação", "18 m", "V, S, M", "Concentração, até 10 minutos", "Conforme a lista de classes da fonte oficial", "Você invoca espíritos construtos que atacam e protegem uma área sob seu comando.", "Forgotten Realms: Heroes of Faerûn (2025)", null, "Energia", "Destreza", null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-frhof-deatharmor", "Armadura da Morte", 2, "Necromancia", "1 ação", "Toque", "V, S, M", "Até 1 hora", "Conforme a lista de classes da fonte oficial", "Uma aura sombria protege uma criatura e fere inimigos que a atingem corpo a corpo.", "Forgotten Realms: Heroes of Faerûn (2025)", null, "Necrótico", null, null, null),
        s("supp-frhof-deryanshelpfulhomunculi", "Homúnculos Prestativos de Deryan", 2, "Conjuração", "1 ação", "Pessoal", "V, S, M", "Até 8 horas", "Conforme a lista de classes da fonte oficial", "Você invoca homúnculos espirituais que auxiliam em tarefas e perícias.", "Forgotten Realms: Heroes of Faerûn (2025)", null, null, null, "Pode ser conjurada como ritual.", null),
        s("supp-frhof-dirge", "Canto Fúnebre", 6, "Encantamento", "1 ação", "Emanação de 18 m", "V", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Uma aura fúnebre impede a recuperação de vida e pune criaturas que permaneçam próximas.", "Forgotten Realms: Heroes of Faerûn (2025)", "Emanação de 18 m", "Necrótico", "Constituição", null, null),
        s("supp-frhof-doomtide", "Maré da Ruína", 4, "Conjuração", "1 ação", "36 m", "V, S, M", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Uma névoa negra se espalha e causa efeitos nocivos às criaturas dentro dela.", "Forgotten Realms: Heroes of Faerûn (2025)", null, "Psíquico", "Sabedoria", null, null),
        s("supp-frhof-elminsterseffulgentspheres", "Esferas Radiantes de Elminster", 6, "Evocação", "1 ação", "Pessoal", "V, S, M", "Até 1 hora", "Conforme a lista de classes da fonte oficial", "Esferas cromáticas orbitam você e podem ser consumidas para proteção ou ataques elementais.", "Forgotten Realms: Heroes of Faerûn (2025)", null, "Ácido, Frio, Fogo, Elétrico, Trovejante", null, null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-frhof-elminsterselusion", "Evasão de Elminster", 2, "Abjuração", "1 ação bônus", "Pessoal", "V, S", "Concentração, até 10 minutos", "Conforme a lista de classes da fonte oficial", "Proteções arcanas fortalecem suas resistências contra magias e efeitos mágicos.", "Forgotten Realms: Heroes of Faerûn (2025)", null, null, null, null, null),
        s("supp-frhof-holystarofmystra", "Estrela Sagrada de Mystra", 8, "Evocação", "1 ação bônus", "Pessoal", "V, S", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Uma estrela mágica flutua sobre você e dispara projéteis de energia radiante.", "Forgotten Realms: Heroes of Faerûn (2025)", null, "Energia, Radiante", null, null, null),
        s("supp-frhof-laeralssilverlance", "Lança Prateada de Laeral", 3, "Evocação", "1 ação", "Linha de 36 m", "V, S, M", "Instantânea", "Conforme a lista de classes da fonte oficial", "Uma lança de energia prateada atravessa uma linha, ferindo e deslocando criaturas.", "Forgotten Realms: Heroes of Faerûn (2025)", "Linha de 36 m", "Energia", "Força", null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-frhof-simbulssynostodweomer", "Sinostodweômero de Simbul", 7, "Transmutação", "1 ação", "Toque", "V, S", "Até 1 hora", "Conforme a lista de classes da fonte oficial", "Você imbui uma criatura com energia curativa que converte espaços de magia gastos em recuperação.", "Forgotten Realms: Heroes of Faerûn (2025)", null, null, null, null, null),
        s("supp-frhof-songalselementalsuffusion", "Infusão Elemental de Songal", 5, "Transmutação", "1 ação", "Pessoal", "V, S, M", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Você se reveste de poder elemental e recebe proteção e ataques associados ao elemento escolhido.", "Forgotten Realms: Heroes of Faerûn (2025)", null, "Ácido, Frio, Fogo, Elétrico, Trovejante", "Destreza", null, null),
        s("supp-frhof-spellfireflare", "Clarão de Fogo Mágico", 1, "Evocação", "1 ação", "18 m", "V, S", "Instantânea", "Conforme a lista de classes da fonte oficial", "Você dispara um clarão de fogo mágico que atinge um alvo com energia radiante.", "Forgotten Realms: Heroes of Faerûn (2025)", null, "Radiante", null, null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-frhof-spellfirestorm", "Tempestade de Fogo Mágico", 4, "Evocação", "1 ação", "18 m", "V, S", "Concentração, até 1 minuto", "Conforme a lista de classes da fonte oficial", "Uma coluna de fogo mágico irrompe numa área, queimando criaturas com energia radiante.", "Forgotten Realms: Heroes of Faerûn (2025)", null, "Radiante", "Constituição", null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-frhof-sylunesviper", "Víbora de Syluné", 3, "Conjuração", "1 ação bônus", "Pessoal", "V, S, M", "Até 1 hora", "Conforme a lista de classes da fonte oficial", "Uma víbora espectral envolve você e concede proteção e um ataque venenoso.", "Forgotten Realms: Heroes of Faerûn (2025)", null, "Energia", null, null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-frhof-wardaway", "Afastamento", 1, "Abjuração", "1 ação", "18 m", "V, S, M", "Instantânea", "Conforme a lista de classes da fonte oficial", "Uma força mágica desorienta uma criatura, causando dano e interferindo em sua concentração.", "Forgotten Realms: Heroes of Faerûn (2025)", null, "Energia", "Constituição", null, "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte."),
        s("supp-efa-homunculusservant", "Servo Homúnculo", 2, "Conjuração", "1 hora", "3 m", "V, S, M", "Instantânea", "Conforme a lista de classes da fonte oficial", "Você cria ou invoca um homúnculo auxiliar que obedece a comandos simples.", "Eberron: Forge of the Artificer (2025)", null, null, null, "Pode ser conjurada como ritual.", "O efeito pode ser ampliado com espaços de círculo superior; consulte a regra da fonte.")
    )
}


private fun LibrarySpell.withEberronHomunculusStatBlock(): LibrarySpell = when (id) {
    "supp-efa-homunculusservant" -> copy(
        castingTime = "1 hora ou ritual",
        range = "3 m",
        components = "V, S, M (gema ou cristal de pelo menos 100 PO, consumido)",
        duration = "Instantânea",
        description = "Você invoca um homúnculo especial em um espaço desocupado no alcance. Ele usa o bloco de estatísticas Servo Homúnculo. Se você já tiver um homúnculo criado por esta magia, o novo substitui o anterior. Você escolhe sua aparência, como uma ave mecânica, frascos alados ou pequenos caldeirões animados.",
        damageOrHealing = "Golpe de Força: 1d6 + nível do espaço usado em dano de força.",
        attack = "Ataque corpo a corpo ou à distância; bônus igual ao seu modificador de ataque mágico; alcance 1,5 m ou 9 m.",
        mechanics = "Em combate, o homúnculo é aliado seu e de seus aliados. Ele compartilha sua iniciativa, mas age imediatamente depois de você. Obedece aos seus comandos sem exigir ação; sem ordens, usa Esquivar e seu deslocamento para evitar perigo. Canalizar Magia: quando você conjura uma magia de alcance Toque e o homúnculo está a até 36 m, ele pode entregar a magia por meio do toque.",
        higherLevels = "Use o nível do espaço utilizado como nível da magia ao determinar os valores escaláveis no bloco de estatísticas.",
        statBlock = """
            Bloco de Estatísticas — Servo Homúnculo
            Constructo Minúsculo; neutro; CA 13; PV 5 + 5 por nível do espaço usado (Dados de Vida: d4 em quantidade igual ao nível do espaço); deslocamento 6 m, voo 9 m.
            FOR 4 (−3) | DES 15 (+2) | CON 12 (+1) | INT 10 (+0) | SAB 10 (+0) | CAR 7 (−2).
            Imunidade a dano: veneno. Imunidade a condições: Exaustão, Envenenado. Sentidos: Visão no Escuro 18 m; Percepção passiva 10. Idiomas: telepatia 1,6 km, somente com você. Desafio: nenhum (0 XP); bônus de proficiência igual ao seu.
            CARACTERÍSTICAS
            Evasão: se for submetido a um efeito que permita teste de resistência de Destreza para sofrer apenas metade do dano, não sofre dano em sucesso e sofre apenas metade em falha. Não pode usar esta característica se estiver Incapacitado.
            Vínculo Mágico: adiciona o nível do espaço usado a qualquer teste de atributo ou salvaguarda que realizar.
            AÇÕES
            Golpe de Força: ataque corpo a corpo ou à distância; bônus igual ao seu modificador de ataque mágico; alcance 1,5 m ou 9 m; um alvo. Acerto: 1d6 + nível do espaço usado de dano de força.
            REAÇÕES
            Canalizar Magia: quando você conjura uma magia de alcance Toque enquanto o homúnculo está a até 36 m, ele entrega a magia por meio do toque.
        """.trimIndent()
    )
    else -> this
}


private fun LibrarySpell.withDraconicSpiritStatBlock(): LibrarySpell = when (id) {
    "supp-ftd-summondraconicspirit" -> copy(
        components = "V, S, M (objeto com imagem de dragão gravada, avaliado em pelo menos 500 PO)",
        description = "Você convoca um espírito dracônico, que surge em um espaço desocupado que você possa ver no alcance. Escolha uma família de dragão: cromática, de gema ou metálica. A família define a aparência e certas características do espírito. Ele desaparece quando chega a 0 PV ou quando a magia termina.",
        areaOfEffect = "Cone de 9 m (Arma de Sopro)",
        damageOrHealing = "Rasgar: 1d6 + 4 + nível do espaço de dano perfurante; Sopro: 2d6 de um tipo de dano ao qual o espírito tenha Resistência.",
        savingThrow = "Destreza contra sua CD de magia; sucesso reduz o dano do Sopro à metade.",
        attack = "Rasgar: ataque corpo a corpo com arma; bônus igual ao seu modificador de ataque mágico; alcance 3 m.",
        mechanics = "O espírito é aliado seu e de seus companheiros, compartilha sua iniciativa e age imediatamente depois de você. Obedece aos seus comandos verbais sem exigir ação; sem ordens, usa Esquivar e seu deslocamento para evitar perigo. Resistências Compartilhadas: ao invocá-lo, escolha um dos tipos de dano aos quais ele tem Resistência; você também recebe Resistência a esse tipo até a magia terminar. O Sopro usa um tipo de dano escolhido entre os tipos aos quais o espírito tem Resistência.",
        higherLevels = "Com espaço de 6º círculo ou superior, use o nível do espaço em todos os lugares em que o nível da magia aparecer no bloco de estatísticas.",
        statBlock = """
            Bloco de Estatísticas — Espírito Dracônico
            Dragão Grande; neutro; CA 14 + nível do espaço (armadura natural); PV 50 + 10 por nível do espaço acima do 5º (Dados de Vida: d10 em quantidade igual ao nível do espaço); deslocamento 9 m, voo 18 m, natação 9 m.
            FOR 19 (+4) | DES 14 (+2) | CON 17 (+3) | INT 10 (+0) | SAB 14 (+2) | CAR 14 (+2).
            Resistências a dano — Cromático/Metálico: ácido, frio, fogo, elétrico, veneno. Gema: força, necrótico, psíquico, radiante, trovejante.
            Imunidade a condições: Enfeitiçado, Amedrontado, Envenenado. Sentidos: visão às cegas 9 m; Visão no Escuro 18 m; Percepção passiva 12. Idiomas: Dracônico; compreende os idiomas que você fala. Desafio: —. Bônus de Proficiência: igual ao seu.
            CARACTERÍSTICAS
            Resistências Compartilhadas: ao invocar o dragão, escolha uma de suas Resistências a dano; você também recebe Resistência ao tipo escolhido enquanto a magia durar.
            AÇÕES
            Multiataque: realiza um número de ataques Rasgar igual à metade do nível do espaço, arredondada para baixo, e usa Arma de Sopro.
            Rasgar: ataque corpo a corpo com arma; bônus igual ao seu modificador de ataque mágico; alcance 3 m, um alvo. Acerto: 1d6 + 4 + nível do espaço usado de dano perfurante.
            Arma de Sopro: exala energia em um cone de 9 m. Cada criatura na área faz um teste de resistência de Destreza contra sua CD de magia; falha sofre 2d6 de dano de um tipo ao qual o espírito tenha Resistência (à sua escolha), sucesso sofre metade.
        """.trimIndent()
    )
    else -> this
}

@Composable
fun SpellLibraryScreen(edition: String, onBack: () -> Unit) {
    val context = LocalContext.current
    val prefs = remember(context) { context.getSharedPreferences("escudo_spell_libraries", Context.MODE_PRIVATE) }
    val gson = remember { Gson() }
    val customKey = if (edition == "5.5e") "custom_spells_55e" else "custom_spells_5e"
    val listType = remember { object : TypeToken<List<LibrarySpell>>() {}.type }
    val customSpells = remember(edition) { mutableStateListOf<LibrarySpell>() }
    var search by remember(edition) { mutableStateOf("") }
    var selectedLevel by remember(edition) { mutableStateOf<Int?>(null) }
    var expandedId by remember(edition) { mutableStateOf<String?>(null) }
    var showAddDialog by remember(edition) { mutableStateOf(false) }
    var deleteTarget by remember(edition) { mutableStateOf<LibrarySpell?>(null) }

    LaunchedEffect(edition) {
        val stored = runCatching {
            gson.fromJson<List<LibrarySpell>>(prefs.getString(customKey, "[]"), listType)
        }.getOrNull().orEmpty().filter { it.custom }
        val loaded = deduplicateSpellEntries(stored)
        customSpells.clear()
        customSpells.addAll(loaded)
        if (loaded.size != stored.size) {
            prefs.edit().putString(customKey, gson.toJson(loaded)).apply()
        }
    }

    fun persistCustom() {
        val uniqueCustom = deduplicateSpellEntries(customSpells.toList())
        customSpells.clear()
        customSpells.addAll(uniqueCustom)
        prefs.edit().putString(customKey, gson.toJson(uniqueCustom)).apply()
    }

    val allSpells = remember(edition, customSpells.toList()) {
        deduplicateSpellEntries(baseSpellCatalog(edition) + customSpells)
            .sortedWith(compareBy<LibrarySpell> { it.level }.thenBy { it.name.lowercase() })
    }
    val filteredSpells = remember(allSpells, selectedLevel, search) {
        allSpells.filter { spell ->
            (selectedLevel == null || spell.level == selectedLevel) &&
                (search.isBlank() || spell.name.contains(search, true) ||
                    spell.englishName?.contains(search, true) == true ||
                    spell.school.contains(search, true) || spell.classes.contains(search, true) ||
                    spell.castingTime.contains(search, true) || spell.range.contains(search, true) ||
                    spell.components.contains(search, true) || spell.duration.contains(search, true) ||
                    spell.source.contains(search, true) ||
                    (spell.ritual && "ritual".contains(search, true)) ||
                    spell.description.contains(search, true) ||
                    listOfNotNull(spell.areaOfEffect, spell.damageOrHealing, spell.savingThrow,
                        spell.attack, spell.mechanics, spell.higherLevels, spell.statBlock).any { it.contains(search, true) })
        }
    }

    BackHandler { onBack() }

    Column(Modifier.fillMaxSize().background(SpellBg).padding(horizontal = 16.dp)) {
        Row(
            Modifier.fillMaxWidth().padding(top = 12.dp, bottom = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.Outlined.ArrowBack, contentDescription = "Voltar", tint = SpellInk)
            }
            Column(Modifier.weight(1f)) {
                Text("Biblioteca de Magias", color = SpellInk, fontSize = 19.sp, fontWeight = FontWeight.Bold)
                Text("D&D $edition • ${allSpells.size} magias cadastradas", color = SpellMuted, fontSize = 11.sp)
            }
            IconButton(onClick = { showAddDialog = true }) {
                Icon(Icons.Outlined.Add, contentDescription = "Adicionar magia", tint = SpellGold)
            }
        }

        OutlinedTextField(
            value = search,
            onValueChange = { search = it },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            leadingIcon = { Icon(Icons.Outlined.Search, contentDescription = null, tint = SpellMuted) },
            placeholder = { Text("Buscar por nome, escola ou classe...", fontSize = 12.sp) },
            shape = RoundedCornerShape(16.dp)
        )
        Spacer(Modifier.height(10.dp))
        Row(
            Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(7.dp)
        ) {
            CircleChip("Todos", selectedLevel == null) { selectedLevel = null }
            (0..9).forEach { level ->
                CircleChip(if (level == 0) "Truques" else "${level}º círculo", selectedLevel == level) {
                    selectedLevel = if (selectedLevel == level) null else level
                }
            }
        }
        Spacer(Modifier.height(12.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Outlined.MenuBook, contentDescription = null, tint = SpellGold, modifier = Modifier.size(17.dp))
            Spacer(Modifier.width(7.dp))
            Text("${filteredSpells.size} resultado(s)", color = SpellMuted, fontSize = 11.sp)
            Spacer(Modifier.weight(1f))
            Text("Toque em uma magia para expandir", color = SpellMuted, fontSize = 10.sp)
        }
        Spacer(Modifier.height(8.dp))

        if (filteredSpells.isEmpty()) {
            Box(Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Nenhuma magia encontrada", color = SpellInk, fontWeight = FontWeight.SemiBold)
                    Text("Ajuste a busca ou cadastre uma magia.", color = SpellMuted, fontSize = 11.sp)
                    Spacer(Modifier.height(12.dp))
                    Button(
                        onClick = { showAddDialog = true },
                        colors = ButtonDefaults.buttonColors(containerColor = SpellGold, contentColor = SpellBg)
                    ) { Text("Adicionar magia") }
                }
            }
        } else {
            LazyColumn(
                Modifier.weight(1f).fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(9.dp)
            ) {
                items(filteredSpells, key = { it.id }) { spell ->
                    SpellEntryCard(
                        spell = spell,
                        expanded = expandedId == spell.id,
                        onClick = { expandedId = if (expandedId == spell.id) null else spell.id },
                        onDelete = if (spell.custom) ({ deleteTarget = spell }) else null
                    )
                }
                item(key = "spell-library-footer") {
                    Column {
                        Spacer(Modifier.height(12.dp))
                        Text(
                            "Catálogo inicial de referência. Use + para cadastrar magias adicionais; os registros personalizados ficam separados por edição e disponíveis offline.",
                            color = SpellMuted, fontSize = 10.sp, lineHeight = 14.sp,
                            modifier = Modifier.padding(horizontal = 3.dp, vertical = 6.dp)
                        )
                        Text(
                            "Referências: SRD 5.1 (5e) e SRD 5.2.1 (base 5.5e), Creative Commons BY 4.0. Textos apresentados como resumos em português.",
                            color = SpellMuted, fontSize = 9.sp, lineHeight = 13.sp,
                            modifier = Modifier.padding(horizontal = 3.dp, vertical = 4.dp)
                        )
                        Spacer(Modifier.height(16.dp))
                    }
                }
            }
        }
    }

    if (showAddDialog) {
        AddSpellDialog(
            edition = edition,
            onDismiss = { showAddDialog = false },
            onSave = { spell ->
                customSpells.add(spell)
                persistCustom()
                showAddDialog = false
                search = ""
                selectedLevel = null
                expandedId = customSpells.firstOrNull { spellIdentityKey(it) == spellIdentityKey(spell) }?.id
            }
        )
    }

    deleteTarget?.let { target ->
        AlertDialog(
            onDismissRequest = { deleteTarget = null },
            title = { Text("Excluir magia personalizada?", color = SpellInk) },
            text = { Text("${target.name} será removida desta biblioteca.", color = SpellMuted) },
            confirmButton = {
                TextButton(onClick = {
                    customSpells.removeAll { it.id == target.id }
                    persistCustom()
                    deleteTarget = null
                    if (expandedId == target.id) expandedId = null
                }) { Text("Excluir", color = SpellRed) }
            },
            dismissButton = { TextButton(onClick = { deleteTarget = null }) { Text("Cancelar", color = SpellMuted) } },
            containerColor = SpellPanel
        )
    }
}

@Composable
private fun CircleChip(label: String, selected: Boolean, onClick: () -> Unit) {
    Surface(
        modifier = Modifier.clip(RoundedCornerShape(50)).clickable(onClick = onClick),
        color = if (selected) SpellGold else SpellRaised,
        contentColor = if (selected) SpellBg else SpellInk,
        shape = RoundedCornerShape(50)
    ) {
        Text(label, modifier = Modifier.padding(horizontal = 11.dp, vertical = 7.dp), fontSize = 10.sp, fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium)
    }
}

@Composable
private fun SpellEntryCard(spell: LibrarySpell, expanded: Boolean, onClick: () -> Unit, onDelete: (() -> Unit)?) {
    Card(
        modifier = Modifier.fillMaxWidth().border(1.dp, SpellGold.copy(alpha = if (expanded) 0.42f else 0.12f), RoundedCornerShape(17.dp)),
        shape = RoundedCornerShape(17.dp),
        colors = CardDefaults.cardColors(containerColor = SpellCardColor)
    ) {
        Column(Modifier.fillMaxWidth().clickable(onClick = onClick).padding(13.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text(spell.name, color = SpellInk, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
                    spell.englishName?.let { Text(it, color = SpellMuted, fontSize = 9.sp) }
                    if (spell.id in independentSpellVariantIds) {
                        Text(spell.source, color = SpellMuted, fontSize = 9.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    }
                    Text(
                        (if (spell.level == 0) "Truque" else "${spell.level}º círculo") + " • ${spell.school} • ${spell.classes}",
                        color = SpellMuted, fontSize = 10.sp, maxLines = 2, overflow = TextOverflow.Ellipsis
                    )
                }
                if (onDelete != null) {
                    IconButton(onClick = onDelete, modifier = Modifier.size(34.dp)) {
                        Icon(Icons.Outlined.DeleteOutline, contentDescription = "Excluir magia personalizada", tint = SpellRed, modifier = Modifier.size(18.dp))
                    }
                }
                Text(if (expanded) "⌃" else "⌄", color = SpellGold, fontSize = 20.sp, modifier = Modifier.padding(horizontal = 5.dp))
            }
            if (expanded) {
                Spacer(Modifier.height(10.dp))
                Divider(color = SpellGold.copy(alpha = 0.18f))
                Spacer(Modifier.height(9.dp))
                SpellDetail("Tempo de conjuração", spell.castingTime)
                if (spell.ritual) SpellDetail("Ritual", "Sim, pode ser conjurada como ritual")
                SpellDetail("Alcance", spell.range)
                SpellDetail("Componentes", spell.components)
                SpellDetail("Duração", spell.duration)
                spell.areaOfEffect?.takeIf { it.isNotBlank() }?.let { SpellDetail("Área", it) }
                spell.damageOrHealing?.takeIf { it.isNotBlank() }?.let { SpellDetail("Dano / cura", it) }
                spell.attack?.takeIf { it.isNotBlank() }?.let { SpellDetail("Ataque", it) }
                spell.savingThrow?.takeIf { it.isNotBlank() }?.let { SpellDetail("Resistência", it) }
                spell.mechanics?.takeIf { it.isNotBlank() }?.let {
                    Spacer(Modifier.height(5.dp))
                    Text("Efeitos e regras", color = SpellGold, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    Text(it, color = SpellInk, fontSize = 12.sp, lineHeight = 18.sp)
                }
                spell.statBlock?.takeIf { it.isNotBlank() }?.let {
                    Spacer(Modifier.height(7.dp))
                    Text("Bloco de Estatísticas", color = SpellGold, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    Text(it, color = SpellInk, fontSize = 12.sp, lineHeight = 18.sp)
                }
                spell.higherLevels?.takeIf { it.isNotBlank() }?.let {
                    Spacer(Modifier.height(5.dp))
                    Text("Em níveis superiores", color = SpellGold, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    Text(it, color = SpellInk, fontSize = 12.sp, lineHeight = 18.sp)
                }
                Spacer(Modifier.height(7.dp))
                Text("Descrição", color = SpellGold, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                Text(spell.description, color = SpellInk, fontSize = 12.sp, lineHeight = 18.sp)
                Spacer(Modifier.height(6.dp))
                Text("Fonte: ${spell.source}", color = SpellMuted, fontSize = 9.sp)
            }
        }
    }
}

@Composable
private fun SpellDetail(label: String, value: String) {
    Row(Modifier.fillMaxWidth().padding(vertical = 2.dp), verticalAlignment = Alignment.Top) {
        Text("$label: ", color = SpellMuted, fontSize = 10.sp)
        Text(value, color = SpellInk, fontSize = 10.sp, fontWeight = FontWeight.Medium)
    }
}

@Composable
private fun AddSpellDialog(edition: String, onDismiss: () -> Unit, onSave: (LibrarySpell) -> Unit) {
    var name by remember { mutableStateOf("") }
    var level by remember { mutableStateOf("1") }
    var school by remember { mutableStateOf("") }
    var castingTime by remember { mutableStateOf("1 ação") }
    var spellRange by remember { mutableStateOf("") }
    var components by remember { mutableStateOf("V, S") }
    var duration by remember { mutableStateOf("Instantânea") }
    var classes by remember { mutableStateOf("") }
    var area by remember { mutableStateOf("") }
    var damage by remember { mutableStateOf("") }
    var attack by remember { mutableStateOf("") }
    var savingThrow by remember { mutableStateOf("") }
    var mechanics by remember { mutableStateOf("") }
    var higherLevels by remember { mutableStateOf("") }
    var ritual by remember { mutableStateOf(false) }
    var description by remember { mutableStateOf("") }
    val validLevel = level.toIntOrNull()?.takeIf { it in 0..9 }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Nova magia • D&D $edition", color = SpellInk) },
        text = {
            Column(
                Modifier.fillMaxWidth().heightIn(max = 560.dp).verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(7.dp)
            ) {
                SpellInput("Nome da magia", name, { name = it })
                SpellInput("Círculo (0 a 9)", level, { level = it.filter(Char::isDigit).take(1) })
                SpellInput("Escola", school, { school = it })
                SpellInput("Tempo de conjuração", castingTime, { castingTime = it })
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = ritual, onCheckedChange = { ritual = it })
                    Text("Pode ser conjurada como ritual", color = SpellInk, fontSize = 12.sp)
                }
                SpellInput("Alcance", spellRange, { spellRange = it })
                SpellInput("Componentes", components, { components = it })
                SpellInput("Duração", duration, { duration = it })
                SpellInput("Classes", classes, { classes = it })
                SpellInput("Área de efeito", area, { area = it })
                SpellInput("Dano ou cura", damage, { damage = it })
                SpellInput("Tipo de ataque", attack, { attack = it })
                SpellInput("Teste de resistência", savingThrow, { savingThrow = it })
                SpellInput("Efeitos e regras", mechanics, { mechanics = it }, singleLine = false)
                SpellInput("Em níveis superiores", higherLevels, { higherLevels = it }, singleLine = false)
                SpellInput("Descrição", description, { description = it }, singleLine = false)
                Text("Esta magia será salva somente na biblioteca D&D $edition.", color = SpellMuted, fontSize = 9.sp)
            }
        },
        confirmButton = {
            TextButton(
                enabled = name.isNotBlank() && validLevel != null && school.isNotBlank() && description.isNotBlank(),
                onClick = {
                    onSave(
                        LibrarySpell(
                            id = "custom-${System.currentTimeMillis()}",
                            name = name.trim(),
                            level = validLevel ?: 1,
                            school = school.trim(),
                            castingTime = castingTime.trim(),
                            range = spellRange.trim(),
                            components = components.trim(),
                            duration = duration.trim(),
                            classes = classes.trim().ifBlank { "Não especificadas" },
                            description = description.trim(),
                            source = "Personalizada pelo usuário",
                            custom = true,
                            areaOfEffect = area.trim().ifBlank { null },
                            damageOrHealing = damage.trim().ifBlank { null },
                            savingThrow = savingThrow.trim().ifBlank { null },
                            attack = attack.trim().ifBlank { null },
                            mechanics = mechanics.trim().ifBlank { null },
                            higherLevels = higherLevels.trim().ifBlank { null },
                            ritual = ritual
                        )
                    )
                }
            ) { Text("Salvar", color = SpellGold) }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancelar", color = SpellMuted) } },
        containerColor = SpellPanel
    )
}

@Composable
private fun SpellInput(label: String, value: String, onValueChange: (String) -> Unit, singleLine: Boolean = true) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = Modifier.fillMaxWidth(),
        label = { Text(label, fontSize = 11.sp) },
        singleLine = singleLine,
        minLines = if (singleLine) 1 else 3
    )
}


/** Official 2024 Basic Rules 7th-level spell omitted from the previous catalogue batches. */
private fun level7Rules2024SpellBatch(edition: String): List<LibrarySpell> {
    if (edition != "5.5e") return emptyList()
    return listOf(
        LibrarySpell(
            id = "55-inverter-gravidade",
            name = "Inverter a Gravidade",
            englishName = "Reverse Gravity",
            level = 7,
            school = "Transmutação",
            castingTime = "1 ação",
            range = "30 m",
            components = "V, S, M (uma pedra-ímã e limalha de ferro)",
            duration = "Concentração, até 1 minuto",
            classes = "Druida, Feiticeiro, Mago",
            description = "Você inverte a gravidade em um cilindro, fazendo criaturas e objetos não ancorados caírem para cima.",
            source = "Basic Rules 2024 / SRD 5.2.1",
            areaOfEffect = "Cilindro de 15 m de raio e 30 m de altura, centrado em um ponto no alcance.",
            savingThrow = "Destreza; a criatura pode agarrar um objeto fixo que alcance para evitar a queda para cima.",
            mechanics = "Criaturas e objetos na área que não estejam ancorados ao chão caem para cima até o topo do cilindro. Uma criatura pode fazer um teste de Destreza para agarrar um objeto fixo ao seu alcance e evitar a queda. Se encontrar um teto ou objeto ancorado durante a subida, colide com ele como em uma queda normal. Quem alcançar o topo sem colidir fica pairando ali pela duração. Quando a magia termina, criaturas e objetos afetados caem para baixo."
        )
    )
}
