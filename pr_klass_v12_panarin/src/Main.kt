fun main(){
    try{
        val cars = arrayOfNulls<Car>(3)
        for (i in 0 until 3){
            val car = Car()
            println("Автомобиль: ${i + 1}:")
            print("Марка: ")
            car.brand = readln()
            print("Модель: ")
            car.model = readln()
            print("Год: ")
            car.year = readln().toInt()
            print("Цена: ")
            car.price = readln().toDouble()
            print("Пробег: ")
            car.mileage = readln().toInt()

            cars[i] = car
            println()

            println("Сводная об автомобилях: ")
            for (i in 0 until 3){
                val car = cars[i]
                if (car != null){
                    println("Автомобиль ${i + 1}")
                    car.Prt()
                    println("Возраст: " + car.GetAge())
                    if (car.IsVintage()){
                        println("Винтажный автомобиль")
                    }
                    else{
                        println("Не винтажный автомобиль")
                    }
                    println()

                }
            }


        }
    }catch (e: NumberFormatException){
        println("Ошибка: ${e.message}")
    }

}