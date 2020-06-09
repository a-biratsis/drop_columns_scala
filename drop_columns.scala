import org.apache.spark.sql.{Column, DataFrame}

object implicits {
  implicit class DataframeExt(val df: DataFrame) {
    def drop(cols: Seq[Column]) : DataFrame = {
      cols.foldLeft(df){
        (tdf, c) => tdf.drop(c)
      }
    }
  }

  implicit class SeqExt(val cols: Seq[String]) {
    def toCol(dfs: DataFrame*) : Seq[Column] = {
      if(dfs.nonEmpty) {
        dfs.foldLeft(Seq[Column]()) {
          (acc, df) => acc ++ cols.map {df(_)}
        }
      }
      else{
        cols.map {col(_)}
      }
    }
  }
}

// usage
import implicits._

val dropCols = Seq("c2", "c3")
val joinCols = Seq("c1")

val weatherDf = dfA.join(dfB, joinCols, "inner")
      .join(dfC, joinCols, "inner")
      .join(dfD, joinCols, "inner")
      .drop(dropCols.toCol(dfB, dfC, dfD))