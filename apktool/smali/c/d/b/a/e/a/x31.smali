.class public final Lc/d/b/a/e/a/x31;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/o81;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/o81<",
        "Lc/d/b/a/e/a/y31;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/o81;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/o81<",
            "Lc/d/b/a/e/a/t81;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Lc/d/b/a/e/a/mg1;

.field public final c:Landroid/content/Context;

.field public final d:Lc/d/b/a/e/a/am;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/j51;Lc/d/b/a/e/a/mg1;Landroid/content/Context;Lc/d/b/a/e/a/am;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/j51<",
            "Lc/d/b/a/e/a/t81;",
            ">;",
            "Lc/d/b/a/e/a/mg1;",
            "Landroid/content/Context;",
            "Lc/d/b/a/e/a/am;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/x31;->a:Lc/d/b/a/e/a/o81;

    iput-object p2, p0, Lc/d/b/a/e/a/x31;->b:Lc/d/b/a/e/a/mg1;

    iput-object p3, p0, Lc/d/b/a/e/a/x31;->c:Landroid/content/Context;

    iput-object p4, p0, Lc/d/b/a/e/a/x31;->d:Lc/d/b/a/e/a/am;

    return-void
.end method


# virtual methods
.method public final zza()Lc/d/b/a/e/a/ct1;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lc/d/b/a/e/a/ct1<",
            "Lc/d/b/a/e/a/y31;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/x31;->a:Lc/d/b/a/e/a/o81;

    invoke-interface {v0}, Lc/d/b/a/e/a/o81;->zza()Lc/d/b/a/e/a/ct1;

    move-result-object v0

    new-instance v1, Lc/d/b/a/e/a/w31;

    invoke-direct {v1, p0}, Lc/d/b/a/e/a/w31;-><init>(Lc/d/b/a/e/a/x31;)V

    sget-object v2, Lc/d/b/a/e/a/zm;->f:Lc/d/b/a/e/a/dt1;

    invoke-static {v0, v1, v2}, Lc/d/b/a/e/a/hu0;->t(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/tp1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    return-object v0
.end method
