.class public Ltech/maryandrew/mangacolorizer/ViewPagerActivity$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Ltech/maryandrew/mangacolorizer/ViewPagerActivity;


# direct methods
.method public constructor <init>(Ltech/maryandrew/mangacolorizer/ViewPagerActivity;)V
    .locals 0

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$a;->b:Ltech/maryandrew/mangacolorizer/ViewPagerActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 4

    new-instance p1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-direct {p1, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$a$a;

    invoke-direct {v0, p0}, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$a$a;-><init>(Ltech/maryandrew/mangacolorizer/ViewPagerActivity$a;)V

    const-wide/16 v1, 0x5

    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$a;->b:Ltech/maryandrew/mangacolorizer/ViewPagerActivity;

    .line 1
    iget-boolean v0, p1, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->y:Z

    const-string v1, " | "

    const v2, 0x7f12003a

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p1, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->y:Z

    .line 3
    iget-object p1, p1, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->v:Landroid/widget/TextView;

    .line 4
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v3, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$a;->b:Ltech/maryandrew/mangacolorizer/ViewPagerActivity;

    invoke-virtual {v3, v2}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$a;->b:Ltech/maryandrew/mangacolorizer/ViewPagerActivity;

    const v2, 0x7f1200a7

    invoke-virtual {v1, v2}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$a;->b:Ltech/maryandrew/mangacolorizer/ViewPagerActivity;

    .line 5
    iget-object p1, p1, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->v:Landroid/widget/TextView;

    const v0, 0x7f0600ea

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p1, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->y:Z

    .line 7
    iget-object p1, p1, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->v:Landroid/widget/TextView;

    .line 8
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v3, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$a;->b:Ltech/maryandrew/mangacolorizer/ViewPagerActivity;

    invoke-virtual {v3, v2}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$a;->b:Ltech/maryandrew/mangacolorizer/ViewPagerActivity;

    const v2, 0x7f12009e

    invoke-virtual {v1, v2}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$a;->b:Ltech/maryandrew/mangacolorizer/ViewPagerActivity;

    .line 9
    iget-object p1, p1, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->v:Landroid/widget/TextView;

    const v0, 0x7f060065

    .line 10
    :goto_0
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setBackgroundResource(I)V

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/ViewPagerActivity$a;->b:Ltech/maryandrew/mangacolorizer/ViewPagerActivity;

    invoke-virtual {p1}, Ltech/maryandrew/mangacolorizer/ViewPagerActivity;->y()V

    return-void
.end method
