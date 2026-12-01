.class public final Lc/d/b/a/e/a/ib;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/hn;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/hn<",
        "Lc/d/b/a/e/a/ha;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lc/d/b/a/e/a/hb;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/hb;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/ib;->a:Lc/d/b/a/e/a/hb;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)V
    .locals 1

    check-cast p1, Lc/d/b/a/e/a/ha;

    const-string v0, "Getting a new session for JS Engine."

    invoke-static {v0}, Lb/v/c;->w0(Ljava/lang/String;)V

    iget-object v0, p0, Lc/d/b/a/e/a/ib;->a:Lc/d/b/a/e/a/hb;

    invoke-interface {p1}, Lc/d/b/a/e/a/ha;->j()Lc/d/b/a/e/a/pb;

    move-result-object p1

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/kn;->a:Lc/d/b/a/e/a/dn;

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/dn;->a(Ljava/lang/Object;)Z

    return-void
.end method
