package desenvolvimento_mobile.to_do.data.prioridade

import androidx.room.TypeConverter

class PrioridadeConverter {

    @TypeConverter
    fun fromPrioridade(prioridade: Prioridade): String = prioridade.name

    @TypeConverter
    fun toPrioridade(value: String): Prioridade = Prioridade.valueOf(value)
}
