package com.scholarship.distriqueue.model;

import java.io.Serializable;

public record Task(String id, String payload, int priority) implements Serializable {}