.class public abstract Lc/d/b/a/e/a/q52;
.super Ljava/lang/Object;
.source ""


# static fields
.field public static final a:Lc/d/b/a/e/a/q52;

.field public static final b:Lc/d/b/a/e/a/q52;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/b/a/e/a/o52;

    invoke-direct {v0}, Lc/d/b/a/e/a/o52;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/q52;->a:Lc/d/b/a/e/a/q52;

    new-instance v0, Lc/d/b/a/e/a/p52;

    invoke-direct {v0}, Lc/d/b/a/e/a/p52;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/q52;->b:Lc/d/b/a/e/a/q52;

    return-void
.end method

.method public synthetic constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public abstract a(Ljava/lang/Object;J)Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<",
            "L:Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Object;",
            "J)",
            "Ljava/util/List<",
            "T",
            "L;",
            ">;"
        }
    .end annotation
.end method

.method public abstract b(Ljava/lang/Object;J)V
.end method

.method public abstract c(Ljava/lang/Object;Ljava/lang/Object;J)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<",
            "L:Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "J)V"
        }
    .end annotation
.end method
