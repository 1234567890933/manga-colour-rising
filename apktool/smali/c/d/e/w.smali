.class public Lc/d/e/w;
.super Lc/d/e/x;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/e/x<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lc/d/e/x;


# direct methods
.method public constructor <init>(Lc/d/e/x;)V
    .locals 0

    iput-object p1, p0, Lc/d/e/w;->a:Lc/d/e/x;

    invoke-direct {p0}, Lc/d/e/x;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lc/d/e/c0/a;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/e/c0/a;",
            ")TT;"
        }
    .end annotation

    invoke-virtual {p1}, Lc/d/e/c0/a;->x()Lc/d/e/c0/b;

    move-result-object v0

    sget-object v1, Lc/d/e/c0/b;->j:Lc/d/e/c0/b;

    if-ne v0, v1, :cond_0

    invoke-virtual {p1}, Lc/d/e/c0/a;->t()V

    const/4 p1, 0x0

    return-object p1

    :cond_0
    iget-object v0, p0, Lc/d/e/w;->a:Lc/d/e/x;

    invoke-virtual {v0, p1}, Lc/d/e/x;->a(Lc/d/e/c0/a;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public b(Lc/d/e/c0/c;Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/e/c0/c;",
            "TT;)V"
        }
    .end annotation

    if-nez p2, :cond_0

    invoke-virtual {p1}, Lc/d/e/c0/c;->k()Lc/d/e/c0/c;

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lc/d/e/w;->a:Lc/d/e/x;

    invoke-virtual {v0, p1, p2}, Lc/d/e/x;->b(Lc/d/e/c0/c;Ljava/lang/Object;)V

    :goto_0
    return-void
.end method
