package educa.iesam.karamon.marvelapp.features.superheroes.data.remote.mock

import educa.iesam.karamon.marvelapp.features.superheroes.domain.SuperHero

class SuperHeroMockRemoteDataSource {
    fun obtainAll(): List<SuperHero>{
        return listOf(
            SuperHero("1","Name 1","Slug 1","https://1"),
            SuperHero("2","Name 2","Slug 2","https://2"),
            SuperHero("3","Name 3","Slug 3","https://3"),
            SuperHero("4","Name 4","Slug 4","https://4")
        )
    }
}