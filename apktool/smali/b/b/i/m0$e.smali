.class public Lb/b/i/m0$e;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb/b/i/m0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "e"
.end annotation


# instance fields
.field public final synthetic b:Lb/b/i/m0;


# direct methods
.method public constructor <init>(Lb/b/i/m0;)V
    .locals 0

    iput-object p1, p0, Lb/b/i/m0$e;->b:Lb/b/i/m0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    iget-object v0, p0, Lb/b/i/m0$e;->b:Lb/b/i/m0;

    iget-object v0, v0, Lb/b/i/m0;->d:Lb/b/i/h0;

    if-eqz v0, :cond_0

    .line 1
    sget-object v1, Lb/i/j/p;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lb/b/i/m0$e;->b:Lb/b/i/m0;

    iget-object v0, v0, Lb/b/i/m0;->d:Lb/b/i/h0;

    invoke-virtual {v0}, Landroid/widget/ListView;->getCount()I

    move-result v0

    iget-object v1, p0, Lb/b/i/m0$e;->b:Lb/b/i/m0;

    iget-object v1, v1, Lb/b/i/m0;->d:Lb/b/i/h0;

    invoke-virtual {v1}, Landroid/widget/ListView;->getChildCount()I

    move-result v1

    if-le v0, v1, :cond_0

    iget-object v0, p0, Lb/b/i/m0$e;->b:Lb/b/i/m0;

    iget-object v0, v0, Lb/b/i/m0;->d:Lb/b/i/h0;

    invoke-virtual {v0}, Landroid/widget/ListView;->getChildCount()I

    move-result v0

    iget-object v1, p0, Lb/b/i/m0$e;->b:Lb/b/i/m0;

    iget v2, v1, Lb/b/i/m0;->n:I

    if-gt v0, v2, :cond_0

    iget-object v0, v1, Lb/b/i/m0;->A:Landroid/widget/PopupWindow;

    const/4 v1, 0x2

    invoke-virtual {v0, v1}, Landroid/widget/PopupWindow;->setInputMethodMode(I)V

    iget-object v0, p0, Lb/b/i/m0$e;->b:Lb/b/i/m0;

    invoke-virtual {v0}, Lb/b/i/m0;->a()V

    :cond_0
    return-void
.end method
