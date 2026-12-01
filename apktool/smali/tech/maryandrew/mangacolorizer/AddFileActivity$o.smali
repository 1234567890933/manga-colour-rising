.class public Ltech/maryandrew/mangacolorizer/AddFileActivity$o;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ltech/maryandrew/mangacolorizer/AddFileActivity;->z()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Ltech/maryandrew/mangacolorizer/AddFileActivity;


# direct methods
.method public constructor <init>(Ltech/maryandrew/mangacolorizer/AddFileActivity;)V
    .locals 0

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity$o;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/content/DialogInterface;I)V
    .locals 3

    :try_start_0
    invoke-static {}, Ltech/maryandrew/mangacolorizer/Utils;->f()Ltech/maryandrew/mangacolorizer/Utils;

    .line 1
    sget-object p1, Ltech/maryandrew/mangacolorizer/Utils;->i:Le/a/a/c;

    .line 2
    iget-object p1, p1, Le/a/a/c;->a:Ljava/lang/String;

    .line 3
    sget-object p2, Ltech/maryandrew/mangacolorizer/AddFileActivity;->i0:Ljava/io/File;

    .line 4
    invoke-virtual {p2}, Ljava/io/File;->list()[Ljava/lang/String;

    move-result-object p2

    array-length p2, p2

    .line 5
    sget-object v0, Ltech/maryandrew/mangacolorizer/Utils;->f:Ljava/util/HashMap;

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-virtual {v0, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    :catch_0
    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity$o;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    const/4 p2, 0x1

    iput-boolean p2, p1, Ltech/maryandrew/mangacolorizer/AddFileActivity;->R:Z

    const/4 p1, 0x0

    .line 7
    sput-boolean p1, Ltech/maryandrew/mangacolorizer/Utils;->j:Z

    .line 8
    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    sput-object p2, Ltech/maryandrew/mangacolorizer/AddFileActivity;->j0:Ljava/util/ArrayList;

    iget-object p2, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity$o;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    iget-object p2, p2, Ltech/maryandrew/mangacolorizer/AddFileActivity;->M:Landroid/widget/RelativeLayout;

    invoke-virtual {p2, p1}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    iget-object p2, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity$o;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    const v0, 0x7f12009a

    invoke-virtual {p2, v0}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 9
    invoke-virtual {p2, v0}, Ltech/maryandrew/mangacolorizer/AddFileActivity;->C(Ljava/lang/String;)V

    .line 10
    iget-object p2, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity$o;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    iget-object p2, p2, Ltech/maryandrew/mangacolorizer/AddFileActivity;->W:Landroid/widget/TextView;

    const-string v0, ""

    invoke-virtual {p2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    sget-object p2, Ltech/maryandrew/mangacolorizer/AddFileActivity;->Z:Landroid/widget/FrameLayout;

    const/16 v0, 0x8

    invoke-virtual {p2, v0}, Landroid/widget/FrameLayout;->setVisibility(I)V

    .line 11
    invoke-static {}, Ltech/maryandrew/mangacolorizer/AddFileActivity;->A()V

    .line 12
    iget-object p2, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity$o;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    new-instance v0, Le/a/a/q;

    invoke-direct {v0, p2}, Le/a/a/q;-><init>(Landroid/content/Context;)V

    iput-object v0, p2, Ltech/maryandrew/mangacolorizer/AddFileActivity;->O:Le/a/a/q;

    iget-object p2, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity$o;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    iget-object v0, p2, Ltech/maryandrew/mangacolorizer/AddFileActivity;->x:Landroidx/recyclerview/widget/RecyclerView;

    iget-object p2, p2, Ltech/maryandrew/mangacolorizer/AddFileActivity;->O:Le/a/a/q;

    invoke-virtual {v0, p2}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$e;)V

    iget-object p2, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity$o;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity$o;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    const v2, 0x7f1200b8

    invoke-virtual {v1, v2}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity$o;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    iget v1, v1, Ltech/maryandrew/mangacolorizer/AddFileActivity;->S:I

    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " / "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity$o;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    iget v1, v1, Ltech/maryandrew/mangacolorizer/AddFileActivity;->U:I

    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {p2, v0, p1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    return-void
.end method
