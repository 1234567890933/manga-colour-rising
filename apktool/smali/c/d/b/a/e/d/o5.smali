.class public abstract Lc/d/b/a/e/d/o5;
.super Ljava/lang/Object;
.source ""


# static fields
.field public static final a:Lc/d/b/a/e/d/o5;

.field public static final b:Lc/d/b/a/e/d/o5;


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    new-instance v0, Lc/d/b/a/e/d/q5;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lc/d/b/a/e/d/q5;-><init>(Lc/d/b/a/e/d/n5;)V

    sput-object v0, Lc/d/b/a/e/d/o5;->a:Lc/d/b/a/e/d/o5;

    new-instance v0, Lc/d/b/a/e/d/p5;

    invoke-direct {v0, v1}, Lc/d/b/a/e/d/p5;-><init>(Lc/d/b/a/e/d/n5;)V

    sput-object v0, Lc/d/b/a/e/d/o5;->b:Lc/d/b/a/e/d/o5;

    return-void
.end method

.method public constructor <init>(Lc/d/b/a/e/d/n5;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public abstract a(Ljava/lang/Object;Ljava/lang/Object;J)V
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

.method public abstract b(Ljava/lang/Object;J)V
.end method
