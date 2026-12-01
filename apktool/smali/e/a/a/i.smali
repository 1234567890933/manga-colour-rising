.class public Le/a/a/i;
.super Lc/d/b/a/a/c;
.source ""


# instance fields
.field public final synthetic a:Le/a/a/j;


# direct methods
.method public constructor <init>(Le/a/a/j;)V
    .locals 0

    iput-object p1, p0, Le/a/a/i;->a:Le/a/a/j;

    invoke-direct {p0}, Lc/d/b/a/a/c;-><init>()V

    return-void
.end method


# virtual methods
.method public c(Lc/d/b/a/a/l;)V
    .locals 3

    const/4 v0, 0x3

    new-array v0, v0, [Ljava/lang/Object;

    .line 1
    iget-object v1, p1, Lc/d/b/a/a/a;->c:Ljava/lang/String;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    const/4 v1, 0x1

    .line 2
    iget v2, p1, Lc/d/b/a/a/a;->a:I

    .line 3
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    aput-object v2, v0, v1

    const/4 v1, 0x2

    .line 4
    iget-object p1, p1, Lc/d/b/a/a/a;->b:Ljava/lang/String;

    aput-object p1, v0, v1

    const-string p1, "domain: %s, code: %d, message: %s"

    .line 5
    invoke-static {p1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    iget-object p1, p0, Le/a/a/i;->a:Le/a/a/j;

    iget-object p1, p1, Le/a/a/j;->i0:Landroid/widget/FrameLayout;

    const/16 v0, 0x8

    invoke-virtual {p1, v0}, Landroid/widget/FrameLayout;->setVisibility(I)V

    return-void
.end method
