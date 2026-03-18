import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.coroutineScope
class stepeni {
    fun Input():Int{
        print("Сколько раз хотите возвезти число в степень: ");
        var n = readln()!!.toInt();
        if(n >0)
        {
            return n;
        }
        else
        {
            println("Количество действий должно быть больше нуля");
            return 1;
        }
    }
    fun Step()
    {
        try {
            print("Введите какое число вы хотите возвести в степень");
            var num1 = readln()!!.toDouble()
            print("Введите степень в которую будем возводить")
            var num2 = readln()!!.toDouble()
            if(num1 >= 0 && num2 >= 0)
            {
                println("$num1 в $num2 степени == ${Math.pow(num1,num2)}");
            }
            else
            {
                print("Нельзя писать минусовое число или равное нулю")
            }
        }
        catch(E:Exception)
        {
            Step();
        }
    }
}
