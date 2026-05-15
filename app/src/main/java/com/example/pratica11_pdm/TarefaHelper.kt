import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.example.pratica11_pdm.Tarefa

class TarefaHelper(context: Context):
    SQLiteOpenHelper(context, "lista_de_tarefas.db", null, 1) {

    companion object {
        const val TABLE_NAME = "tarefas"
        const val COL_ID = "id"
        const val COL_DESCRICAO = "descricao"
        const val COL_RESPONSAVEL = "responsavel"
        const val COL_STATUS = "status"
    }

    override fun onCreate(db: SQLiteDatabase) {
        // Criando a tabela conforme o Passo 3 [2]
        val createTable = """
            CREATE TABLE $TABLE_NAME (
                $COL_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_DESCRICAO TEXT,
                $COL_RESPONSAVEL TEXT,
                $COL_STATUS INTEGER
            )
        """.trimIndent()
        db.execSQL(createTable)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVer: Int, newVer: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_NAME")
        onCreate(db)
    }

    fun adicionarTarefa(tarefa: Tarefa): Long {
        val db = this.writableDatabase
        val contentValues = ContentValues()

        contentValues.put(COL_DESCRICAO, tarefa.descricao)
        contentValues.put(COL_RESPONSAVEL, tarefa.responsavel)
        contentValues.put(COL_STATUS, tarefa.status)

        val result = db.insert(TABLE_NAME, null, contentValues)
        db.close()
        return result
    }

    fun listarTarefas(): ArrayList<Tarefa> {
        val lista = ArrayList<Tarefa>()
        val db = this.readableDatabase
        val cursor = db.rawQuery("SELECT * FROM $TABLE_NAME", null)

        if (cursor.moveToFirst()) {
            do {
                val id = cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID))
                val descricao = cursor.getString(cursor.getColumnIndexOrThrow(COL_DESCRICAO))
                val responsavel = cursor.getString(cursor.getColumnIndexOrThrow(COL_RESPONSAVEL))
                val status = cursor.getInt(cursor.getColumnIndexOrThrow(COL_STATUS))

                lista.add(Tarefa(id, descricao, responsavel, status))
            } while (cursor.moveToNext())
        }
        cursor.close()
        db.close()
        return lista
    }

    // Passo 6: Atualizar (Update) [5]
    fun atualizarTarefa(tarefa: Tarefa): Int {
        val db = this.writableDatabase
        val contentValues = ContentValues()

        contentValues.put(COL_DESCRICAO, tarefa.descricao)
        contentValues.put(COL_RESPONSAVEL, tarefa.responsavel)
        contentValues.put(COL_STATUS, tarefa.status)

        val result = db.update(TABLE_NAME, contentValues, "$COL_ID = ?", arrayOf(tarefa.id.toString()))
        db.close()
        return result
    }

    fun deletarTarefa(id: Int): Int {
        val db = this.writableDatabase
        val result = db.delete(TABLE_NAME, "$COL_ID = ?", arrayOf(id.toString()))
        db.close()
        return result
    }
}