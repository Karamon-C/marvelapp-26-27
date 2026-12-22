package educa.iesam.karamon.marvelapp.features.superheroes.data

import educa.iesam.karamon.marvelapp.features.superheroes.data.local.xml.SuperHeroXmlLocalDataSource
import educa.iesam.karamon.marvelapp.features.superheroes.data.remote.mock.SuperHeroMockRemoteDataSource
import educa.iesam.karamon.marvelapp.features.superheroes.domain.SuperHero
import educa.iesam.karamon.marvelapp.features.superheroes.domain.SuperHeroRepository
/**
 * Clase encargada de gestionar la fuente de datos: xml, base de datos, API, etc.
 */
class SuperHeroDataRepository(private val xmlLocalDataSource: SuperHeroXmlLocalDataSource,
                              private val mockRemoteDataSource: SuperHeroMockRemoteDataSource): SuperHeroRepository {
    override fun getAll(): List<SuperHero> {
       return xmlLocalDataSource.findAll()
    }

    override fun update(superHero: SuperHero) {
       xmlLocalDataSource.save(mockRemoteDataSource.obtainAll())
        xmlLocalDataSource.update(superHero)
    }
}