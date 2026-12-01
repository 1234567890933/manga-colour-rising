.class public final Lc/d/b/a/e/a/l91;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/o81;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/o81<",
        "Lc/d/b/a/e/a/m91;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/dt1;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Lc/d/b/a/e/a/dt1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p3, p0, Lc/d/b/a/e/a/l91;->a:Lc/d/b/a/e/a/dt1;

    return-void
.end method


# virtual methods
.method public final zza()Lc/d/b/a/e/a/ct1;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lc/d/b/a/e/a/ct1<",
            "Lc/d/b/a/e/a/m91;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/l91;->a:Lc/d/b/a/e/a/dt1;

    new-instance v1, Lc/d/b/a/e/a/k91;

    invoke-direct {v1, p0}, Lc/d/b/a/e/a/k91;-><init>(Lc/d/b/a/e/a/l91;)V

    invoke-interface {v0, v1}, Lc/d/b/a/e/a/dt1;->d(Ljava/util/concurrent/Callable;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    return-object v0
.end method
