package com.spring.app.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QOptions is a Querydsl query type for Options
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QOptions extends EntityPathBase<Options> {

    private static final long serialVersionUID = -710784460L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QOptions options = new QOptions("options");

    public final QCategory category;

    public final NumberPath<Long> optionNo = createNumber("optionNo", Long.class);

    public final StringPath optionText = createString("optionText");

    public final QQuestion question;

    public QOptions(String variable) {
        this(Options.class, forVariable(variable), INITS);
    }

    public QOptions(Path<? extends Options> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QOptions(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QOptions(PathMetadata metadata, PathInits inits) {
        this(Options.class, metadata, inits);
    }

    public QOptions(Class<? extends Options> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.category = inits.isInitialized("category") ? new QCategory(forProperty("category")) : null;
        this.question = inits.isInitialized("question") ? new QQuestion(forProperty("question")) : null;
    }

}

