class Cat (val name: String, var age: Int, var weight: Int) {

    public fun walk() : Boolean
    {
        if(weight > 5) {
            weight--
            return true
        }
        return false
    }

    fun eat() {
        if (weight < 20) {
            weight++
        }
        else weight = 20
    }

    override fun toString() : String {
        return "Name: $name Age: $age"
    }
}
