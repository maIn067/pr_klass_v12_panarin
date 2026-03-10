class Car {
    var brand: String = ""
    var model: String = ""
    var year: Int = 0
    var price: Double = 0.0
    var mileage: Int = 0

    constructor()

    constructor(brand: String, model: String, year: Int, price: Double, mileage: Int) {
        this.brand = brand
        this.model = model
        this.year = year
        this.price = price
        this.mileage = mileage
    }

        fun Prt(){
            println("$brand $model, $year г., ${price}руб, пробег $mileage км")
        }

        fun GetAge(): Int{
            return  2026 - year
        }

        fun IsVintage(): Boolean{
            return GetAge() > 30
        }
    }
