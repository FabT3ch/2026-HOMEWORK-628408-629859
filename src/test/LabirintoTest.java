package test;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import it.uniroma3.diadia.ambienti.Labirinto;
import it.uniroma3.diadia.ambienti.Stanza;

public class LabirintoTest {
	private Labirinto labirinto;
	
	@Before
	public void setUp() {
		labirinto = new Labirinto();
	}

	@Test
	public void StanzaIniziale_RiconosciutaDalLabirinto() {
		assertEquals("la stanza iniziale deve essere l'atrio", "Atrio", 
					 labirinto.getStanzaIniziale().getNome());
	}
	
	@Test
	public void StanzaFinale_RiconosciutaDalLabirinto() {
		assertEquals("la stanza finale deve essere la Biblioetca", "Biblioteca",
					 labirinto.getStanzaVincente().getNome());
	}
	
	@Test
	public void StanzeCollegateCorrettamente() {
		Stanza iniziale = labirinto.getStanzaIniziale();
		Stanza vincente = iniziale.getStanzaAdiacente("Nord");
		assertEquals("dobbiamo essere arrivati in biblioteca andando a nord", vincente, labirinto.getStanzaVincente());
	}

}
