// =====================================================================
// Ejercicio 6: Integración del sistema completo
// =====================================================================

object Main {
  def main(args: Array[String]): Unit = {
    var path = "data/json.json"

    val dictionary: List[NamedEntity] = Dictionary.loadAll()
    println(s"Diccionario cargado: ${dictionary.size} entidades.\n")

    println(s"Descargando Posts de:\n ${path}")
    val json = FileIO.readLines(path).mkString("\n")
    val titles = FileIO.extractPostTitles(json)
    val allPosts: List[(String, List[String])] = List((path, titles))
  

    //val subscriptions = FileIO.readSubscriptions()

    //val allPosts: List[(String, List[String])] = subscriptions.map { url =>
    //  println(s"Descargando posts de: $url")
    //  val json   = FileIO.downloadFeed(url)
    //  val titles = FileIO.extractPostTitles(json)
    //  (url, titles)
    //}
    val entities = allPosts.flatMap{ case (source, titles) => 
                                titles.flatMap { title =>
                                val detectedEntities = Analyzer.detectEntities(title, dictionary)
                                val formattedResult = Formatters.formatNERResult(title, detectedEntities)
                                println(formattedResult)
                                detectedEntities}
                                }
    val stats = Analyzer.countByType(entities)
    val result = Formatters.formatEntityStats(stats)
    println(result)
  }
}
