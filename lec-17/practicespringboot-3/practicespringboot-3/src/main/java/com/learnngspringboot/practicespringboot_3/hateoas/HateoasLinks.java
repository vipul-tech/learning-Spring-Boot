package com.learnngspringboot.practicespringboot_3.hateoas;

import java.util.ArrayList;
import java.util.List;

import org.springframework.hateoas.Link;

public class HateoasLinks {
	private List<Link> links = new ArrayList<>();

    public void addLink(Link link) {
        links.add(link);
    }

    public List<Link> getLinks() {
        return links;
    }
}
