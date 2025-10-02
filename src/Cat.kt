class Cat (val name: String, var age: Int, var weight: Int) {

    public fun walk() : Boolean
    {
        if(weight > 5) {
            weight--
            return true
        }
        return false
    }

    fun eat(amount: Int) {
        weight = weight + amount
        if (weight > 20) {
            weight = 20
        }
    }

    override fun toString() : String {
        return "Name: $name Age: $age"
    }
}
