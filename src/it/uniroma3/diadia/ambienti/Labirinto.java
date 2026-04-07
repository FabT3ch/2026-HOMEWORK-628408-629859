package it.uniroma3.diadia.ambienti;

import it.uniroma3.diadia.attrezzi.Attrezzo;

public class Labirinto {
	private Stanza stanzaIniziale;
	private Stanza stanzaVincente;
	
	public Labirinto() {
		creaStanze();
	}
	
	private void creaStanze() {
		Stanza atrio = new Stanza("Atrio");
		Stanza biblioteca = new Stanza("Biblioteca");
		atrio.impostaStanzaAdiacente("Nord", biblioteca);
		atrio.addAttrezzo(new Attrezzo("osso",1));
		this.stanzaIniziale = atrio;
		this.stanzaVincente = biblioteca;
	}
	
	public Stanza getStanzaIniziale() {
		return stanzaIniziale;
	}
	
	public Stanza getStanzaVincente() {
		return stanzaVincente;
	}
}
