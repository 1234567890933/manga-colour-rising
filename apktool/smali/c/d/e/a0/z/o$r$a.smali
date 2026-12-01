.class public Lc/d/e/a0/z/o$r$a;
.super Lc/d/e/x;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lc/d/e/a0/z/o$r;->a(Lc/d/e/i;Lc/d/e/b0/a;)Lc/d/e/x;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/e/x<",
        "Ljava/sql/Timestamp;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lc/d/e/x;


# direct methods
.method public constructor <init>(Lc/d/e/a0/z/o$r;Lc/d/e/x;)V
    .locals 0

    iput-object p2, p0, Lc/d/e/a0/z/o$r$a;->a:Lc/d/e/x;

    invoke-direct {p0}, Lc/d/e/x;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lc/d/e/c0/a;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lc/d/e/a0/z/o$r$a;->a:Lc/d/e/x;

    invoke-virtual {v0, p1}, Lc/d/e/x;->a(Lc/d/e/c0/a;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Date;

    if-eqz p1, :cond_0

    new-instance v0, Ljava/sql/Timestamp;

    invoke-virtual {p1}, Ljava/util/Date;->getTime()J

    move-result-wide v1

    invoke-direct {v0, v1, v2}, Ljava/sql/Timestamp;-><init>(J)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public b(Lc/d/e/c0/c;Ljava/lang/Object;)V
    .locals 1

    check-cast p2, Ljava/sql/Timestamp;

    .line 1
    iget-object v0, p0, Lc/d/e/a0/z/o$r$a;->a:Lc/d/e/x;

    invoke-virtual {v0, p1, p2}, Lc/d/e/x;->b(Lc/d/e/c0/c;Ljava/lang/Object;)V

    return-void
.end method
