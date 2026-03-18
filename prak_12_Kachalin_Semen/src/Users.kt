import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking

class Users {

    fun UserName():String
    {
        while(true) {
            println("Введите имя пользователя: ")
            var name = readln()
            var flag = true;
            if (name != "") {
                for (i in name) {
                    if (!i.isLetter() && !i.isDigit()) {
                        println("нельзя писать такое имя");
                        flag = false;
                        break;
                    }
                }
                if(flag)
                {
                    return name;
                }
            }
            else {
                println("Такого имени не может быть")
            }
        }
    }
    fun UserPassword():String
    {
        while(true) {
            println("Введите пароль пользователя: ")
            var name = readln()
            if (name != "") {
                return name
            }
            else {
                println("Такого имени не может быть")
            }
        }
    }
    fun UserCount(): Int
    {
        while(true) {
            try {
                print("Введите сколько: ")
                var number = readln()!!.toInt();
                if(number > 0) return number;
                else
                {
                    println("Число должно быть больше нуля")
                }
            }
            catch(E:Exception)
            {
                println("Неверный тип данных")
            }

        }
    }
    fun Organization() : MutableList<User>
    {
        var list = mutableListOf<User>()
        print("Название вашей организации: ")
        var name_prganization = readln()
        print("Количество пользователей - ")
        var count_users = UserCount();
        for(i in 1..count_users)
        {
            print("$i. user: ")
            var name = UserName();
            var password = UserPassword()
            print("Количество репозиториев - ")
            var count_repository = UserCount();
            var ss12 = User()
            ss12.name = name
            ss12.repository = count_repository;
            ss12.password = password
            list.add(ss12)
        }
        return list;
    }
    open fun Render()
    {
        var inp = Organization();
        print("1 - БЛОКИРОВКА\n2 - Корутины\nВведите: ")
        var gg = readln()!!.toInt()
        if(gg == 1)
        {
            println("БЛОКИРОВКА...")
            var new_users = inp.sortByDescending {it.repository }
            println("Список: ")
            for(de in 0..inp.count()-1)
            {
                println("${de+1}. name: ${inp[de].name} | password: ${inp[de].password}| repositories: ${inp[de].repository}")
            }
            print("Какого пользователя заблокировать: ")
            var gg = readln()!!.toInt();
            if(gg > 0 && gg <= inp.count())
            {
                inp.removeAt(gg-1)
            }
            else
            {
                println("Такого пользователя нету!")
            }
            println("Новый список: ");
            for(de in 0..inp.count()-1)
            {
                println("${de+1}. name: ${inp[de].name} | password: ${inp[de].password}| repositories: ${inp[de].repository}")
            }
        }
        else if(gg == 2)
        {
            runBlocking {
                println("Корутины...")
                var new_users = inp.sortByDescending {it.repository }
                println("Список: ")
                for(de in 0..inp.count()-1)
                {
                    println("${de+1}. name: ${inp[de].name} | password: ${inp[de].password} | repositories: ${inp[de].repository}")
                }
            }
        }
        else
        {
            println("Такого нету")
        }
    }
}