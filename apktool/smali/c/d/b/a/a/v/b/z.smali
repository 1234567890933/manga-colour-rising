.class public abstract Lc/d/b/a/a/v/b/z;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Ljava/lang/Runnable;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lc/d/b/a/a/v/b/a;

    invoke-direct {v0, p0}, Lc/d/b/a/a/v/b/a;-><init>(Lc/d/b/a/a/v/b/z;)V

    iput-object v0, p0, Lc/d/b/a/a/v/b/z;->a:Ljava/lang/Runnable;

    return-void
.end method


# virtual methods
.method public abstract a()V
.end method

.method public final b()Lc/d/b/a/e/a/ct1;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lc/d/b/a/e/a/ct1<",
            "*>;"
        }
    .end annotation

    sget-object v0, Lc/d/b/a/e/a/zm;->a:Lc/d/b/a/e/a/dt1;

    iget-object v1, p0, Lc/d/b/a/a/v/b/z;->a:Ljava/lang/Runnable;

    invoke-interface {v0, v1}, Lc/d/b/a/e/a/dt1;->f(Ljava/lang/Runnable;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    return-object v0
.end method
