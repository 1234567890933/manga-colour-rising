.class public Ltech/maryandrew/mangacolorizer/AddFileActivity$p$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ltech/maryandrew/mangacolorizer/AddFileActivity$p;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Ltech/maryandrew/mangacolorizer/AddFileActivity$p;


# direct methods
.method public constructor <init>(Ltech/maryandrew/mangacolorizer/AddFileActivity$p;)V
    .locals 0

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity$p$a;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity$p;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 5

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity$p$a;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity$p;

    iget-object v0, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity$p;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    iget-object v0, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->s:Landroid/widget/TextView;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity$p$a;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity$p;

    iget-object v2, v2, Ltech/maryandrew/mangacolorizer/AddFileActivity$p;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    const v3, 0x7f1200b7

    invoke-virtual {v2, v3}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "..."

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity$p$a;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity$p;

    iget-object v2, v2, Ltech/maryandrew/mangacolorizer/AddFileActivity$p;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    iget v2, v2, Ltech/maryandrew/mangacolorizer/AddFileActivity;->S:I

    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "/"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity$p$a;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity$p;

    iget-object v2, v2, Ltech/maryandrew/mangacolorizer/AddFileActivity$p;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    iget v2, v2, Ltech/maryandrew/mangacolorizer/AddFileActivity;->U:I

    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity$p$a;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity$p;

    iget-object v0, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity$p;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    iget-object v1, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->u:Landroid/widget/ProgressBar;

    iget v0, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->T:I

    invoke-virtual {v1, v0}, Landroid/widget/ProgressBar;->setProgress(I)V

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity$p$a;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity$p;

    iget-object v0, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity$p;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    iget-object v1, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->O:Le/a/a/q;

    iget v0, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->S:I

    const/4 v2, 0x1

    sub-int/2addr v0, v2

    .line 1
    iget-object v1, v1, Landroidx/recyclerview/widget/RecyclerView$e;->a:Landroidx/recyclerview/widget/RecyclerView$f;

    invoke-virtual {v1, v0, v2}, Landroidx/recyclerview/widget/RecyclerView$f;->c(II)V

    .line 2
    sget v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->g0:I

    iget-object v1, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity$p$a;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity$p;

    iget-object v1, v1, Ltech/maryandrew/mangacolorizer/AddFileActivity$p;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    iget v3, v1, Ltech/maryandrew/mangacolorizer/AddFileActivity;->S:I

    add-int/lit8 v4, v3, -0x1

    if-ne v0, v4, :cond_0

    sub-int/2addr v3, v2

    invoke-static {v1, v3}, Ltech/maryandrew/mangacolorizer/AddFileActivity;->D(Landroid/content/Context;I)V

    :cond_0
    return-void
.end method
