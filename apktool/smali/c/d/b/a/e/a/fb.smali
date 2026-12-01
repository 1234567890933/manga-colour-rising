.class public final Lc/d/b/a/e/a/fb;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/hn;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/hn<",
        "Lc/d/b/a/e/a/ob;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lc/d/b/a/e/a/hb;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/hb;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/fb;->a:Lc/d/b/a/e/a/hb;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final synthetic a(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Lc/d/b/a/e/a/ob;

    const-string p1, "Releasing engine reference."

    invoke-static {p1}, Lb/v/c;->w0(Ljava/lang/String;)V

    iget-object p1, p0, Lc/d/b/a/e/a/fb;->a:Lc/d/b/a/e/a/hb;

    .line 1
    iget-object p1, p1, Lc/d/b/a/e/a/hb;->d:Lc/d/b/a/e/a/mb;

    .line 2
    invoke-virtual {p1}, Lc/d/b/a/e/a/mb;->e()V

    return-void
.end method
