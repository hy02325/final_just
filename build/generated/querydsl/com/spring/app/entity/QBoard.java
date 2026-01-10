package com.spring.app.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QBoard is a Querydsl query type for Board
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QBoard extends EntityPathBase<Board> {

    private static final long serialVersionUID = -1478713348L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QBoard board = new QBoard("board");

    public final StringPath boardContent = createString("boardContent");

    public final NumberPath<Integer> boardDeleted = createNumber("boardDeleted", Integer.class);

    public final StringPath boardFileName = createString("boardFileName");

    public final StringPath boardFileOriginName = createString("boardFileOriginName");

    public final StringPath boardName = createString("boardName");

    public final NumberPath<Long> boardNo = createNumber("boardNo", Long.class);

    public final QCategory category;

    public final DateTimePath<java.time.LocalDateTime> createdAtBoard = createDateTime("createdAtBoard", java.time.LocalDateTime.class);

    public final StringPath fkId = createString("fkId");

    public final NumberPath<Integer> readCount = createNumber("readCount", Integer.class);

    public final DateTimePath<java.time.LocalDateTime> updatedAtBoard = createDateTime("updatedAtBoard", java.time.LocalDateTime.class);

    public final QUsers users;

    public QBoard(String variable) {
        this(Board.class, forVariable(variable), INITS);
    }

    public QBoard(Path<? extends Board> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QBoard(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QBoard(PathMetadata metadata, PathInits inits) {
        this(Board.class, metadata, inits);
    }

    public QBoard(Class<? extends Board> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.category = inits.isInitialized("category") ? new QCategory(forProperty("category")) : null;
        this.users = inits.isInitialized("users") ? new QUsers(forProperty("users"), inits.get("users")) : null;
    }

}

