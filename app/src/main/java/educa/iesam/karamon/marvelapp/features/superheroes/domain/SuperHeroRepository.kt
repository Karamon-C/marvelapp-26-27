package educa.iesam.karamon.marvelapp.features.superheroes.domain

interface SuperHeroRepository {
    fun getAll(): List<SuperHero>
    fun update(superHero: SuperHero)
}