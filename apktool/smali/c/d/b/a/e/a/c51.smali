.class public final Lc/d/b/a/e/a/c51;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/o81;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/o81<",
        "Lc/d/b/a/e/a/d51;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/dt1;

.field public final b:Landroid/content/Context;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/dt1;Landroid/content/Context;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/c51;->a:Lc/d/b/a/e/a/dt1;

    iput-object p2, p0, Lc/d/b/a/e/a/c51;->b:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public final zza()Lc/d/b/a/e/a/ct1;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lc/d/b/a/e/a/ct1<",
            "Lc/d/b/a/e/a/d51;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/c51;->a:Lc/d/b/a/e/a/dt1;

    new-instance v1, Lc/d/b/a/e/a/b51;

    invoke-direct {v1, p0}, Lc/d/b/a/e/a/b51;-><init>(Lc/d/b/a/e/a/c51;)V

    invoke-interface {v0, v1}, Lc/d/b/a/e/a/dt1;->d(Ljava/util/concurrent/Callable;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    return-object v0
.end method
