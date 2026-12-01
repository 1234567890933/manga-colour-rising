.class public final synthetic Lc/d/b/a/e/a/sa;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/hn;


# instance fields
.field public final a:Lc/d/b/a/e/a/nb;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/nb;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/sa;->a:Lc/d/b/a/e/a/nb;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/sa;->a:Lc/d/b/a/e/a/nb;

    check-cast p1, Lc/d/b/a/e/a/ha;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-interface {p1}, Lc/d/b/a/e/a/ha;->h()Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    iput p1, v0, Lc/d/b/a/e/a/nb;->g:I

    :cond_0
    return-void
.end method
