package test;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import it.uniroma3.diadia.attrezzi.Attrezzo;
import it.uniroma3.diadia.giocatore.Borsa;

public class BorsaTest {
	private Borsa borsa;
	private Attrezzo attrezzo1;
	private Attrezzo attrezzo2;
	
	@Before
	public void setUp() {
		borsa = new Borsa();
		attrezzo1 = new Attrezzo("katana", 2);
		attrezzo2 = new Attrezzo("mazza", 9);
	}

	@Test
	public void aggiungereAttrezzo_funziona() {
		assertTrue("deve aggiungere l'attrezzo", borsa.addAttrezzo(attrezzo1));
	}
	
	@Test
	public void attrezzoTroppoPesante_NonAggiunge() {
		borsa.addAttrezzo(attrezzo1);
		assertFalse("troppo pesante, non deve aggiungere l'altro", borsa.addAttrezzo(attrezzo2));
	}
	
	@Test
	public void hasAttrezzo_AtrrezzoInesistente() {
		assertNull("l'attrezzo non c'è, non deve risultare", borsa.getAttrezzo("finto"));
	}

}
