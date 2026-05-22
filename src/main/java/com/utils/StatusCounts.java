package com.utils;

public class StatusCounts {
private String name;
private Long pass;
private Long fail;
private Long skip;
private Long total;
public StatusCounts(String name, Long pass, Long fail, Long skip, Long total) {
	super();
	this.name = name;
	this.pass = pass;
	this.fail = fail;
	this.skip = skip;
	this.total = total;
}
public String getName() {
	return name;
}
public Long getPass() {
	return pass;
}
public Long getFail() {
	return fail;
}
public Long getSkip() {
	return skip;
}
public Long getTotal() {
	return total;
}
}
