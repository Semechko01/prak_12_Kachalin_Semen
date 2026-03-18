import kotlinx.coroutines.*


suspend fun main()
{
    try
    {
        var stepen = stepeni();
        var N = stepen.Input();
        GlobalScope.launch {
            for(i in 1..N)
            {
                println("${i} раз")
                stepen.Step()
            }
        }
        runBlocking { delay(9999999) }
    }
    catch (E:Exception)
    {
        println("Некоректно введены данные")
    }

}