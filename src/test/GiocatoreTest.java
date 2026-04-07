package test;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import it.uniroma3.diadia.giocatore.Giocatore;

public class GiocatoreTest {
	private Giocatore giocatore;

	@Before
	public void setUp() {
		giocatore = new Giocatore();
	}

	@Test
	public void CfuIniziali_Corretti() {
		assertEquals("devono essere 20 inizialmente", 20, giocatore.getCfu());
	}
	
	@Test
	public void modificaCfu_Funzioni() {
		giocatore.setCfu(5);
		assertEquals("i CFU devono essere diventati 5", 5, giocatore.getCfu());
	}
	
	@Test
	public void BorsaInizializzataCorrettamente() {
		assertNotNull("il giocatore deve avere la borsa", giocatore.getBorsa());
	}

}
