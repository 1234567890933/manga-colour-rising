.class public final Lc/d/b/a/e/a/p31;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/o81;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/o81<",
        "Lc/d/b/a/e/a/q31;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/b/k/b;

.field public final b:Lc/d/b/a/e/a/mg1;


# direct methods
.method public constructor <init>(Lc/d/b/a/b/k/b;Lc/d/b/a/e/a/mg1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/p31;->a:Lc/d/b/a/b/k/b;

    iput-object p2, p0, Lc/d/b/a/e/a/p31;->b:Lc/d/b/a/e/a/mg1;

    return-void
.end method


# virtual methods
.method public final zza()Lc/d/b/a/e/a/ct1;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lc/d/b/a/e/a/ct1<",
            "Lc/d/b/a/e/a/q31;",
            ">;"
        }
    .end annotation

    new-instance v0, Lc/d/b/a/e/a/q31;

    iget-object v1, p0, Lc/d/b/a/e/a/p31;->b:Lc/d/b/a/e/a/mg1;

    iget-object v2, p0, Lc/d/b/a/e/a/p31;->a:Lc/d/b/a/b/k/b;

    invoke-interface {v2}, Lc/d/b/a/b/k/b;->a()J

    move-result-wide v2

    invoke-direct {v0, v1, v2, v3}, Lc/d/b/a/e/a/q31;-><init>(Lc/d/b/a/e/a/mg1;J)V

    invoke-static {v0}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    return-object v0
.end method
