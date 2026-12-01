.class public final Lc/d/b/a/e/a/q30;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/us1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/us1<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lc/d/b/a/e/a/r30;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/r30;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/q30;->a:Lc/d/b/a/e/a/r30;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 0

    return-void
.end method

.method public final synthetic b(Ljava/lang/Object;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation runtime Lorg/checkerframework/checker/nullness/compatqual/NullableDecl;
        .end annotation
    .end param

    check-cast p1, Ljava/lang/Boolean;

    iget-object p1, p0, Lc/d/b/a/e/a/q30;->a:Lc/d/b/a/e/a/r30;

    .line 1
    iget-object p1, p1, Lc/d/b/a/e/a/r30;->b:Lc/d/b/a/e/a/i50;

    .line 2
    invoke-virtual {p1}, Lc/d/b/a/e/a/i50;->zza()V

    return-void
.end method
