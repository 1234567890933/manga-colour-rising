.class public final Lc/d/b/a/e/a/jd1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/tp1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/tp1<",
        "Lc/d/b/a/e/a/xh;",
        "Lc/d/b/a/e/a/kd1;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lc/d/b/a/e/a/ld1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ld1;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/jd1;->a:Lc/d/b/a/e/a/ld1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4
    .param p1    # Ljava/lang/Object;
        .annotation runtime Lorg/checkerframework/checker/nullness/compatqual/NullableDecl;
        .end annotation
    .end param
    .annotation runtime Lorg/checkerframework/checker/nullness/compatqual/NullableDecl;
    .end annotation

    check-cast p1, Lc/d/b/a/e/a/xh;

    .line 1
    iget-object v0, p0, Lc/d/b/a/e/a/jd1;->a:Lc/d/b/a/e/a/ld1;

    new-instance v1, Lc/d/b/a/e/a/kd1;

    new-instance v2, Lc/d/b/a/e/a/ci1;

    iget-object v3, p1, Lc/d/b/a/e/a/xh;->k:Ljava/lang/String;

    invoke-direct {v2, v3}, Lc/d/b/a/e/a/ci1;-><init>(Ljava/lang/String;)V

    invoke-direct {v1, p1, v2}, Lc/d/b/a/e/a/kd1;-><init>(Lc/d/b/a/e/a/xh;Lc/d/b/a/e/a/ai1;)V

    .line 2
    iput-object v1, v0, Lc/d/b/a/e/a/ld1;->e:Lc/d/b/a/e/a/kd1;

    return-object v1
.end method
